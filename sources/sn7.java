// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.Toast;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ImportingService;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_getSavedReactionTags;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sn7(wgb wgbVar, TLObject tLObject, pq7 pq7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = wgbVar;
        this.c = tLObject;
        this.d = pq7Var;
        this.f = tL_error;
        this.b = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0196 A[LOOP:4: B:85:0x0190->B:87:0x0196, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i;
        int i2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        int i3;
        int i4;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i5;
        TLRPC.TL_textWithEntities tL_textWithEntities4;
        TLRPC.TL_textWithEntities tL_textWithEntities5;
        hqc hqcVar = (hqc) this.d;
        bqc bqcVar = (bqc) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (hqcVar) {
            arrayList = bqcVar.b;
            arrayList2 = bqcVar.d;
            arrayList3 = bqcVar.c;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            ArrayList<TLRPC.TL_textWithEntities> arrayList4 = ((TLRPC.TL_messages_translateResult) tLObject).result;
            ArrayList arrayList5 = new ArrayList();
            int size = arrayList3.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList3.get(i7);
                int i8 = i7 + 1;
                Pair pair = (Pair) obj;
                eqc eqcVar = (eqc) pair.first;
                eqc eqcVar2 = (eqc) pair.second;
                eqc eqcVar3 = new eqc();
                if (eqcVar2 != null && (tL_textWithEntities5 = eqcVar2.a) != null) {
                    eqcVar3.a = tL_textWithEntities5;
                } else if (eqcVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    eqcVar3.a = voc.I0(eqcVar.a, tL_textWithEntities);
                }
                if (eqcVar.b.size() != (eqcVar2 == null ? 0 : eqcVar2.b.size())) {
                    ArrayList arrayList6 = eqcVar.b;
                    int size2 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj2 = arrayList6.get(i9);
                        i9++;
                        int i10 = size;
                        TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) obj2;
                        int i11 = i8;
                        if (i6 >= arrayList4.size()) {
                            tL_textWithEntities4 = new TLRPC.TL_textWithEntities();
                            i5 = i6;
                        } else {
                            i5 = i6 + 1;
                            tL_textWithEntities4 = arrayList4.get(i6);
                        }
                        TLRPC.TL_pollAnswer tL_pollAnswer = new TLRPC.TL_pollAnswer();
                        tL_pollAnswer.text = tL_textWithEntities4;
                        tL_pollAnswer.option = pollAnswer.option;
                        eqcVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (eqcVar2 != null) {
                        eqcVar3.b = eqcVar2.b;
                    }
                }
                if (eqcVar2 != null && (tL_textWithEntities3 = eqcVar2.c) != null) {
                    eqcVar3.c = tL_textWithEntities3;
                } else if (eqcVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    eqcVar3.c = voc.I0(eqcVar.c, tL_textWithEntities2);
                }
                arrayList5.add(eqcVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((fyc) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (eqc) arrayList5.get(i13), bqcVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    hqcVar.L(j, false);
                    j38.e().k(j38.Y4, 1, xo6.M0(2131743392, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    j38.e().k(j38.Y4, 1, xo6.M0(2131743393, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((fyc) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, bqcVar.e);
                    }
                    synchronized (hqcVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            hqcVar.y.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (hqcVar) {
            }
        }
        i = 0;
        synchronized (hqcVar) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:193|(6:194|195|196|197|(1:(2:283|284)(3:199|(3:280|281|282)(5:201|202|(1:204)|205|(4:210|211|212|(4:213|214|215|(4:217|218|219|221)(2:271|272)))(2:207|208))|209))|273)|(3:274|275|276)|233|234) */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03a9, code lost:
    
        if (r2.collection_id.contains(java.lang.Integer.valueOf(r10.collection_id)) != false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0584, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0585, code lost:
    
        tk4.g(r0, r5);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x09f4  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z;
        byte b;
        pgb pgbVar;
        int i;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        ArrayList arrayList;
        int i2;
        String str;
        boolean z2;
        ZipInputStream zipInputStream;
        String str2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i3 = 3;
        String str3 = null;
        byte b2 = 1;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                pq7 pq7Var = (pq7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                kyc kycVar = (kyc) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.f;
                long j = this.b;
                pq7Var.o4(updates.users, false);
                pq7Var.h4(updates.chats, false);
                if (kycVar != null) {
                    kycVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    el.f(pq7Var.currentAccount, pq7Var.N0(Long.valueOf(j)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                gw0 gw0Var = (gw0) this.d;
                ef efVar = (ef) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                kyc kycVar2 = (kyc) this.c;
                efVar.dismiss();
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    pq7.v1(gw0Var.a).o4(connectedstarrefbots.users, false);
                    for (int i4 = 0; i4 < connectedstarrefbots.connected_bots.size(); i4++) {
                        if (connectedstarrefbots.connected_bots.get(i4).bot_id == j2 && !connectedstarrefbots.connected_bots.get(i4).revoked) {
                            kycVar2.a(connectedstarrefbots.connected_bots.get(i4));
                            return;
                        }
                    }
                }
                kycVar2.a(null);
                return;
            case 2:
                qk2 qk2Var = (qk2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                di2 di2Var = new di2(j3, qk2Var.Q, null, qk2Var.H, tL_chatBannedRights, str4, 1, true, false, null);
                di2Var.b1 = new bk2(qk2Var, tLObject2);
                qk2Var.presentFragment(di2Var);
                return;
            case 3:
                qk2 qk2Var2 = (qk2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                di2 di2Var2 = new di2(j4, qk2Var2.Q, tL_chatAdminRights, null, null, str5, 0, true, false, null);
                di2Var2.b1 = new ck2(qk2Var2, tLObject3);
                qk2Var2.presentFragment(di2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                xq3 xq3Var = (xq3) this.d;
                et7 et7Var = (et7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = et7Var.b;
                try {
                    sQLiteDatabase.executeFast("DELETE FROM popular_bots").stepThis().dispose();
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO popular_bots VALUES(?, ?, ?, ?)");
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        try {
                            executeFast.requery();
                            executeFast.bindLong(1, ((Long) arrayList4.get(i5)).longValue());
                            executeFast.bindLong(2, j5);
                            executeFast.bindString(3, str6);
                            executeFast.bindInteger(4, i5);
                            executeFast.step();
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement = executeFast;
                            z = true;
                            try {
                                tk4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                cn.g3(new wq3(xq3Var, b));
                                return;
                            } catch (Throwable th) {
                                th = th;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLitePreparedStatement = executeFast;
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    }
                    if (executeFast != null) {
                        executeFast.dispose();
                    }
                    b = 1;
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                    sQLitePreparedStatement = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLitePreparedStatement = null;
                }
                cn.g3(new wq3(xq3Var, b));
                return;
            case 6:
                xq3 xq3Var2 = (xq3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                wq3 wq3Var = (wq3) this.f;
                pq7.v1(xq3Var2.a).o4(arrayList5, true);
                xq3Var2.h.addAll(arrayList5);
                xq3Var2.f = j6;
                xq3Var2.g = str7;
                xq3Var2.e = TextUtils.isEmpty(str7);
                xq3Var2.d = true;
                wq3Var.run();
                return;
            case 7:
                c95 c95Var = (c95) this.d;
                pgb pgbVar2 = (pgb) this.e;
                long j7 = this.b;
                kyc kycVar3 = (kyc) this.c;
                Context context = (Context) this.f;
                c51 c51Var = c95Var.d2;
                int i6 = 0;
                while (i6 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) cn.W2(i6 == 1 ? xo6.M0(2131749830, str3) : xo6.a0(str3, str3, 2131749826, c95Var.X1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i7 = 0;
                    while (i7 < pgbVar2.l.size() && hashSet.size() < i3) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) pgbVar2.l.get(i7);
                        if (savedStarGift == null || (starGift = savedStarGift.gift) == null || (document = starGift.getDocument()) == null) {
                            i = i7;
                        } else {
                            i = i7;
                            if (!hashSet.contains(Long.valueOf(document.id))) {
                                hashSet2.add(document);
                                hashSet.add(Long.valueOf(document.id));
                            }
                        }
                        i7 = i + 1;
                        i3 = 3;
                    }
                    if (hashSet2.size() > 0) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        spannableStringBuilder2.append((CharSequence) xo6.a0(null, null, 2131749824, km3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new co(document2, c51Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            pgbVar2 = pgbVar2;
                        }
                        pgbVar = pgbVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) cn.H2(cn.m2(spannableStringBuilder2, new ij2(c95Var, kycVar3, j7, (byte) 25)), true));
                    } else {
                        pgbVar = pgbVar2;
                        spannableStringBuilder.append((CharSequence) cn.H2(cn.m2(xo6.M0(2131749825, null), new bj1(context, (byte) 2)), true));
                    }
                    c51 c51Var2 = i6 == 0 ? c51Var : c95Var.e2;
                    c51Var2.setText(spannableStringBuilder);
                    c51Var2.setMaxWidth(ws5.a(c51Var2.getText(), c51Var2.getPaint()));
                    i6++;
                    pgbVar2 = pgbVar;
                    i3 = 3;
                    str3 = null;
                }
                return;
            case 8:
                ef efVar2 = (ef) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                vs7 vs7Var = (vs7) this.f;
                try {
                    efVar2.dismiss();
                } catch (Exception e3) {
                    tk4.g(e3, true);
                }
                if (tLObject4 != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject4;
                    d96.B1 = joinaspeers.peers;
                    d96.D1 = j8;
                    d96.C1 = SystemClock.elapsedRealtime();
                    int i8 = k5Var.a;
                    d96.E1 = i8;
                    pq7.v1(i8).h4(joinaspeers.chats, false);
                    pq7.v1(k5Var.a).o4(joinaspeers.users, false);
                    vs7Var.p(joinaspeers.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                pq7 pq7Var2 = (pq7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                mq7 mq7Var = (mq7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    pq7Var2.y1.l(j9);
                    return;
                }
                pq7Var2.getClass();
                mq7Var.c = SystemClock.elapsedRealtime();
                mq7Var.d = false;
                mq7Var.a = arrayList6;
                mq7Var.b = num;
                pq7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                pq7 pq7Var3 = (pq7) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                long j10 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                TLMethod_messages_getSavedReactionTags tLMethod_messages_getSavedReactionTags = (TLMethod_messages_getSavedReactionTags) this.f;
                if (tLObject5 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject5;
                    pq7Var3.Y4.k(j10, tL_messages_savedReactionsTags);
                    pq7Var3.getNotificationCenter().k(j38.n3, Long.valueOf(j10));
                    pq7Var3.M4(j10, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject5 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && tLMethod_messages_getSavedReactionTags.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    pq7Var3.Y4.k(j10, tL_messages_savedReactionsTags2);
                    pq7Var3.getNotificationCenter().k(j38.n3, Long.valueOf(j10));
                    pq7Var3.M4(j10, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 11:
                pq7 pq7Var4 = (pq7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject6 = (TLObject) this.c;
                long j11 = this.b;
                ro1 ro1Var = (ro1) this.f;
                boolean z3 = tL_error == null && (tLObject6 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = pq7Var4.c4.edit();
                    pq7Var4.i4(edit, j11, false);
                    edit.putBoolean("dialog_bar_archived" + j11, false);
                    edit.apply();
                    pq7Var4.getNotificationCenter().k(3, new Object[0]);
                    pq7Var4.getNotificationCenter().k(82, Long.valueOf(j11));
                    pq7Var4.m3(pq7Var4.a2(Long.valueOf(j11)), null, true);
                }
                ro1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                a27 a27Var = (a27) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (a27Var.g != null) {
                    try {
                        new File(a27Var.g).delete();
                    } catch (Exception e4) {
                        tk4.g(e4, true);
                    }
                }
                a27Var.d = j12;
                a27Var.g = str8;
                a27Var.e = null;
                a27Var.f = null;
                photoViewer.s5.b.setLoading(false);
                cu8 cu8Var = photoViewer.d;
                if (cu8Var != null) {
                    cu8Var.X(photoViewer.R4);
                }
                ks8 ks8Var = photoViewer.k1;
                if (ks8Var != null) {
                    ks8Var.setImage(bitmap);
                }
                photoViewer.p2(0);
                CheckBox checkBox = photoViewer.R0;
                if (checkBox.y) {
                    return;
                }
                checkBox.callOnClick();
                return;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) this.d;
                boolean[] zArr = (boolean[]) this.e;
                ArrayList arrayList7 = (ArrayList) this.c;
                boolean[] zArr2 = (boolean[]) this.f;
                long j13 = this.b;
                RectF rectF = ProfileActivity.o7;
                zArr[0] = true;
                cn.r(profileActivity.M5);
                for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                    ((TL_stories.StoryItem) arrayList7.get(i9)).pinned = zArr2[i9];
                }
                profileActivity.getMessagesController().R1().q0(j13, arrayList7, false);
                return;
            case 14:
                eqa eqaVar = (eqa) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final fe6 fe6Var = (fe6) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                vpa vpaVar = new vpa(eqaVar);
                vpaVar.b = arrayList8;
                vpaVar.j = j14;
                vpaVar.g = eqaVar.getMessagesController().m1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i10 = 0;
                String str9 = "zip";
                while (i10 < size + 1) {
                    Uri uri2 = i10 == 0 ? uri : (Uri) arrayList8.get(i10 - 1);
                    if (uri2 == null || cn.K1(uri2, b3)) {
                        arrayList = arrayList8;
                        i2 = i10;
                        str = str9;
                        if (i2 == 0) {
                            final byte b4 = 0;
                            cn.g3(new Runnable() { // from class: jpa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    fe6 fe6Var2 = fe6Var;
                                    switch (b5) {
                                        case 0:
                                            fe6Var2.run(0L);
                                            break;
                                        case 1:
                                            fe6Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, xo6.M0(2131748889, null), 0).show();
                                            fe6Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String s = ok4.s(MediaController.w(uri));
                        String str10 = (s == null || !s.endsWith(".zip")) ? "txt" : str9;
                        String o = MediaController.o(-1L, uri2, str10);
                        if (str9.equals(str10)) {
                            File file = new File(o);
                            try {
                                zipInputStream = new ZipInputStream(new FileInputStream(file));
                                try {
                                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                                    while (true) {
                                        if (nextEntry == null) {
                                            arrayList = arrayList8;
                                            i2 = i10;
                                        } else {
                                            String name = nextEntry.getName();
                                            if (name == null) {
                                                nextEntry = zipInputStream.getNextEntry();
                                            } else {
                                                int lastIndexOf = name.lastIndexOf("/");
                                                if (lastIndexOf >= 0) {
                                                    name = name.substring(lastIndexOf + 1);
                                                }
                                                if (name.endsWith(".txt")) {
                                                    File p = MediaController.p(name);
                                                    o = p.getAbsolutePath();
                                                    FileOutputStream fileOutputStream = new FileOutputStream(p);
                                                    byte[] bArr = new byte[1024];
                                                    arrayList = arrayList8;
                                                    while (true) {
                                                        try {
                                                            int read = zipInputStream.read(bArr);
                                                            i2 = i10;
                                                            if (read > 0) {
                                                                try {
                                                                    fileOutputStream.write(bArr, 0, read);
                                                                    i10 = i2;
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    Throwable th5 = th;
                                                                    try {
                                                                        zipInputStream.close();
                                                                    } catch (Throwable th6) {
                                                                        th5.addSuppressed(th6);
                                                                    }
                                                                    throw th5;
                                                                    break;
                                                                }
                                                            } else {
                                                                fileOutputStream.close();
                                                            }
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            i2 = i10;
                                                            Throwable th52 = th;
                                                            zipInputStream.close();
                                                            throw th52;
                                                        }
                                                    }
                                                } else {
                                                    nextEntry = zipInputStream.getNextEntry();
                                                    arrayList8 = arrayList8;
                                                    i10 = i10;
                                                }
                                            }
                                        }
                                    }
                                    zipInputStream.closeEntry();
                                } catch (Throwable th8) {
                                    th = th8;
                                    arrayList = arrayList8;
                                }
                            } catch (IOException e5) {
                                e = e5;
                                arrayList = arrayList8;
                                i2 = i10;
                            } catch (Exception e6) {
                                e = e6;
                                arrayList = arrayList8;
                                i2 = i10;
                            }
                            try {
                                zipInputStream.close();
                                z2 = true;
                            } catch (IOException e7) {
                                e = e7;
                                z2 = true;
                                try {
                                    tk4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    tk4.g(e, z2);
                                    file.delete();
                                    if (o != null) {
                                    }
                                    i10 = i2 + 1;
                                    str9 = str;
                                    arrayList8 = arrayList;
                                    b3 = 0;
                                }
                                file.delete();
                                if (o != null) {
                                }
                                i10 = i2 + 1;
                                str9 = str;
                                arrayList8 = arrayList;
                                b3 = 0;
                            } catch (Exception e9) {
                                e = e9;
                                z2 = true;
                                tk4.g(e, z2);
                                file.delete();
                                if (o != null) {
                                }
                                i10 = i2 + 1;
                                str9 = str;
                                arrayList8 = arrayList;
                                b3 = 0;
                            }
                            file.delete();
                        } else {
                            arrayList = arrayList8;
                            i2 = i10;
                        }
                        if (o != null) {
                            str = str9;
                        } else {
                            File file2 = new File(o);
                            if (file2.exists()) {
                                long length = file2.length();
                                if (length != 0) {
                                    str = str9;
                                    vpaVar.h += length;
                                    if (i2 != 0) {
                                        vpaVar.f.add(o);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b5 = 2;
                                            cn.g3(new Runnable() { // from class: jpa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b52 = b5;
                                                    fe6 fe6Var2 = fe6Var;
                                                    switch (b52) {
                                                        case 0:
                                                            fe6Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            fe6Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, xo6.M0(2131748889, null), 0).show();
                                                            fe6Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        vpaVar.a = o;
                                    }
                                    vpaVar.c.add(o);
                                    hashMap.put(o, vpaVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b6 = 1;
                                cn.g3(new Runnable() { // from class: jpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        fe6 fe6Var2 = fe6Var;
                                        switch (b52) {
                                            case 0:
                                                fe6Var2.run(0L);
                                                break;
                                            case 1:
                                                fe6Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, xo6.M0(2131748889, null), 0).show();
                                                fe6Var2.run(0L);
                                                break;
                                        }
                                    }
                                });
                                return;
                            }
                        }
                    }
                    i10 = i2 + 1;
                    str9 = str;
                    arrayList8 = arrayList;
                    b3 = 0;
                }
                cn.g3(new sn7((Object) eqaVar, (Object) hashMap, j14, (Object) vpaVar, (Object) fe6Var, (byte) 15));
                return;
            case 15:
                eqa eqaVar2 = (eqa) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                vpa vpaVar2 = (vpa) this.c;
                fe6 fe6Var2 = (fe6) this.f;
                eqaVar2.y.putAll(hashMap2);
                eqaVar2.H.k(j15, vpaVar2);
                eqaVar2.getFileLoader().j0(vpaVar2.a, false, true, 0L, 67108864, true);
                eqaVar2.getNotificationCenter().k(j38.x1, Long.valueOf(j15));
                fe6Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    tk4.g(th9, true);
                    return;
                }
            case 16:
                meb mebVar = (meb) this.d;
                l31 l31Var = (l31) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                l31Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        mebVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        mebVar.j().t(xo6.M0(2131743325, null), null).k(false);
                        return;
                    }
                }
                int i11 = mebVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull b22 = pq7.v1(i11).b2(j16);
                    if (b22 != null) {
                        int max = Math.max(0, b22.stargifts_count - 1);
                        b22.stargifts_count = max;
                        if (max <= 0) {
                            b22.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull O0 = pq7.v1(i11).O0(-j16);
                    if (O0 != null) {
                        int max2 = Math.max(0, O0.stargifts_count - 1);
                        O0.stargifts_count = max2;
                        if (max2 <= 0) {
                            O0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = mebVar.C2;
                int i12 = mebVar.a;
                if (savedStarGift2 != null) {
                    ygb v = ygb.v(i12, false);
                    TL_stars.SavedStarGift savedStarGift3 = mebVar.C2;
                    if (savedStarGift3 != null) {
                        pgb D = v.D(j16, false);
                        if (D != null) {
                            D.n(savedStarGift3);
                        }
                        ogb ogbVar = (ogb) v.K.get(j16);
                        if (ogbVar != null) {
                            ArrayList arrayList9 = ogbVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj = arrayList9.get(i13);
                                i13++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                pgb e10 = ogbVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e10 != null && e10.n(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    ogbVar.o(tL_starGiftCollection.collection_id);
                                }
                            }
                            pgb pgbVar3 = ogbVar.g;
                            if (pgbVar3 != null) {
                                pgbVar3.n(savedStarGift3);
                            }
                            if (z4) {
                                ogbVar.j();
                                j38.f(ogbVar.a).k(j38.N3, Long.valueOf(ogbVar.b), ogbVar);
                            }
                        }
                    }
                } else {
                    ygb.v(i12, false).M(j16);
                }
                mebVar.dismiss();
                cn.g3(new ccb((byte) 0));
                return;
            case 17:
                ygb ygbVar = (ygb) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                fi7 fi7Var = (fi7) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i14 = ygbVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                pq7.v1(i14).o4(tL_messages_messages.users, false);
                pq7.v1(i14).h4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    fi7Var.k = tL_messages_messages.messages.get(0);
                    ygbVar.k0(fi7Var, j17, runnable, true);
                    return;
                }
            case 18:
                ygb ygbVar2 = (ygb) this.d;
                dyc dycVar = (dyc) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (ygbVar2.e) {
                    ygbVar2.e(j18, tLObject9, tL_textWithEntities, dycVar);
                    return;
                } else {
                    ygb.c("NO_BALANCE");
                    dycVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                cn.h3(new bgb(profileActivity2, b3), 200L);
                d61 b0 = d61.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = xo6.M0(2131744559, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = cn.W2(xo6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                wgb wgbVar = (wgb) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                pq7 pq7Var5 = (pq7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                wgbVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.b(new bl7(pq7Var5, tLObject10, (byte) 8));
                    return;
                }
                if (tL_error3 != null) {
                    wgbVar.b.f((int) (-wgbVar.h), wgbVar.c(), wgbVar.g);
                    j38.f(wgbVar.q.a).k(j38.q1, Long.valueOf(fi7.E0(wgbVar.b.k)), Integer.valueOf(wgbVar.b.i1()), wgbVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = wgbVar.a.a;
                        yx1 yx1Var = wgbVar.c;
                        if (j21 >= 0) {
                            str2 = uwc.l(yx1Var.getMessagesController().a2(Long.valueOf(wgbVar.a.a)));
                        } else {
                            TLRPC.Chat N0 = yx1Var.getMessagesController().N0(Long.valueOf(-wgbVar.a.a));
                            str2 = N0 == null ? "" : N0.title;
                        }
                        String str12 = str2;
                        Context parentActivity = wgbVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.O1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new sib(parentActivity, wgbVar.c.getResourceProvider(), j20, 5, str12, new vgb(wgbVar, j20, b2), 0L).show();
                    }
                    wgbVar.q.Q(false);
                    wgbVar.q.L();
                    return;
                }
                return;
            case 21:
                ujb ujbVar = (ujb) this.d;
                long j22 = this.b;
                ygb ygbVar3 = (ygb) this.e;
                fi7 fi7Var2 = (fi7) this.c;
                yx1 yx1Var2 = (yx1) this.f;
                gm6 gm6Var = ujbVar.K1;
                long j23 = ujbVar.x1;
                if (gm6Var == null) {
                    wgb c0 = ygbVar3.c0(fi7Var2, yx1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        cn.g3(new abb((Object) ujbVar, (Object) c0, (byte) 19));
                        return;
                    }
                    return;
                }
                int intValue = gm6Var.a.f(Long.valueOf(j22)).intValue();
                ujbVar.J1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    ujbVar.dismiss();
                    return;
                } else {
                    cn.g3(new ejb(ujbVar, b3));
                    return;
                }
            case 22:
                hqc hqcVar = (hqc) this.d;
                cqc cqcVar = (cqc) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (hqcVar) {
                    arrayList2 = cqcVar.b;
                    arrayList3 = cqcVar.c;
                }
                if (tLObject11 instanceof TLRPC.TL_messages_translatedRichMessage) {
                    ArrayList<TL_iv.RichMessage> arrayList10 = ((TLRPC.TL_messages_translatedRichMessage) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i15 = 0; i15 < min; i15++) {
                        ((fyc) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), arrayList10.get(i15), cqcVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            hqcVar.L(j24, false);
                            j38.e().k(j38.Y4, 1, xo6.M0(2131743392, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            j38.e().k(j38.Y4, 1, xo6.M0(2131743393, null));
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        ((fyc) arrayList3.get(i16)).a((Integer) arrayList2.get(i16), null, cqcVar.d);
                    }
                }
                synchronized (hqcVar) {
                    for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                        hqcVar.y.remove(arrayList2.get(i17));
                    }
                }
                return;
            case 23:
                a();
                return;
            default:
                boolean[] zArr3 = (boolean[]) this.d;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.e;
                int[] iArr = (int[]) this.c;
                wod wodVar = (wod) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                wodVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ sn7(gw0 gw0Var, ef efVar, TLObject tLObject, long j, kyc kycVar) {
        this.a = (byte) 1;
        this.d = gw0Var;
        this.e = efVar;
        this.f = tLObject;
        this.b = j;
        this.c = kycVar;
    }

    public /* synthetic */ sn7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ sn7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ sn7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ sn7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
