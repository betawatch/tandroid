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
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class af7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ af7(v4b v4bVar, TLObject tLObject, qh7 qh7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = v4bVar;
        this.c = tLObject;
        this.d = qh7Var;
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
        tcc tccVar = (tcc) this.d;
        ncc nccVar = (ncc) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (tccVar) {
            arrayList = nccVar.b;
            arrayList2 = nccVar.d;
            arrayList3 = nccVar.c;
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
                qcc qccVar = (qcc) pair.first;
                qcc qccVar2 = (qcc) pair.second;
                qcc qccVar3 = new qcc();
                if (qccVar2 != null && (tL_textWithEntities5 = qccVar2.a) != null) {
                    qccVar3.a = tL_textWithEntities5;
                } else if (qccVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    qccVar3.a = jbc.H0(qccVar.a, tL_textWithEntities);
                }
                if (qccVar.b.size() != (qccVar2 == null ? 0 : qccVar2.b.size())) {
                    ArrayList arrayList6 = qccVar.b;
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
                        qccVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (qccVar2 != null) {
                        qccVar3.b = qccVar2.b;
                    }
                }
                if (qccVar2 != null && (tL_textWithEntities3 = qccVar2.c) != null) {
                    qccVar3.c = tL_textWithEntities3;
                } else if (qccVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    qccVar3.c = jbc.H0(qccVar.c, tL_textWithEntities2);
                }
                arrayList5.add(qccVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((hkc) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (qcc) arrayList5.get(i13), nccVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    tccVar.L(j, false);
                    yt7.e().k(yt7.U4, 1, fg6.M0(2131743543, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    yt7.e().k(yt7.U4, 1, fg6.M0(2131743544, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((hkc) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, nccVar.e);
                    }
                    synchronized (tccVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            tccVar.y.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (tccVar) {
            }
        }
        i = 0;
        synchronized (tccVar) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:193|(6:194|195|196|197|(1:(2:283|284)(3:199|(3:280|281|282)(5:201|202|(1:204)|205|(4:210|211|212|(4:213|214|215|(4:217|218|219|221)(2:271|272)))(2:207|208))|209))|273)|(3:274|275|276)|233|234) */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03aa, code lost:
    
        if (r2.collection_id.contains(java.lang.Integer.valueOf(r10.collection_id)) != false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0585, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0586, code lost:
    
        if4.g(r0, r5);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x09f5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z;
        byte b;
        o4b o4bVar;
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
                qh7 qh7Var = (qh7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                mkc mkcVar = (mkc) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.f;
                long j = this.b;
                qh7Var.k4(updates.users, false);
                qh7Var.d4(updates.chats, false);
                if (mkcVar != null) {
                    mkcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    xj.f(qh7Var.currentAccount, qh7Var.M0(Long.valueOf(j)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                ou0 ou0Var = (ou0) this.d;
                wd wdVar = (wd) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                mkc mkcVar2 = (mkc) this.c;
                wdVar.dismiss();
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    qh7.s1(ou0Var.a).k4(connectedstarrefbots.users, false);
                    for (int i4 = 0; i4 < connectedstarrefbots.connected_bots.size(); i4++) {
                        if (connectedstarrefbots.connected_bots.get(i4).bot_id == j2 && !connectedstarrefbots.connected_bots.get(i4).revoked) {
                            mkcVar2.a(connectedstarrefbots.connected_bots.get(i4));
                            return;
                        }
                    }
                }
                mkcVar2.a(null);
                return;
            case 2:
                wh2 wh2Var = (wh2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                lf2 lf2Var = new lf2(j3, wh2Var.N, null, wh2Var.E, tL_chatBannedRights, str4, 1, true, false, null);
                lf2Var.Y0 = new hh2(wh2Var, tLObject2);
                wh2Var.presentFragment(lf2Var);
                return;
            case 3:
                wh2 wh2Var2 = (wh2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                lf2 lf2Var2 = new lf2(j4, wh2Var2.N, tL_chatAdminRights, null, null, str5, 0, true, false, null);
                lf2Var2.Y0 = new ih2(wh2Var2, tLObject3);
                wh2Var2.presentFragment(lf2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                om3 om3Var = (om3) this.d;
                gk7 gk7Var = (gk7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = gk7Var.b;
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
                                if4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                ul.e3(new nm3(om3Var, b));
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
                ul.e3(new nm3(om3Var, b));
                return;
            case 6:
                om3 om3Var2 = (om3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                nm3 nm3Var = (nm3) this.f;
                qh7.s1(om3Var2.a).k4(arrayList5, true);
                om3Var2.h.addAll(arrayList5);
                om3Var2.f = j6;
                om3Var2.g = str7;
                om3Var2.e = TextUtils.isEmpty(str7);
                om3Var2.d = true;
                nm3Var.run();
                return;
            case 7:
                w15 w15Var = (w15) this.d;
                o4b o4bVar2 = (o4b) this.e;
                long j7 = this.b;
                mkc mkcVar3 = (mkc) this.c;
                Context context = (Context) this.f;
                f31 f31Var = w15Var.a2;
                int i6 = 0;
                while (i6 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ul.U2(i6 == 1 ? fg6.M0(2131749902, str3) : fg6.a0(str3, str3, 2131749898, w15Var.U1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i7 = 0;
                    while (i7 < o4bVar2.l.size() && hashSet.size() < i3) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) o4bVar2.l.get(i7);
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
                        spannableStringBuilder2.append((CharSequence) fg6.a0(null, null, 2131749896, ai3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new um(document2, f31Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            o4bVar2 = o4bVar2;
                        }
                        o4bVar = o4bVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) ul.F2(ul.k2(spannableStringBuilder2, new pg2(w15Var, mkcVar3, j7, (byte) 23)), true));
                    } else {
                        o4bVar = o4bVar2;
                        spannableStringBuilder.append((CharSequence) ul.F2(ul.k2(fg6.M0(2131749897, null), new eh1(context, (byte) 2)), true));
                    }
                    f31 f31Var2 = i6 == 0 ? f31Var : w15Var.b2;
                    f31Var2.setText(spannableStringBuilder);
                    f31Var2.setMaxWidth(uk5.a(f31Var2.getText(), f31Var2.getPaint()));
                    i6++;
                    o4bVar2 = o4bVar;
                    i3 = 3;
                    str3 = null;
                }
                return;
            case 8:
                wd wdVar2 = (wd) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                xj7 xj7Var = (xj7) this.f;
                try {
                    wdVar2.dismiss();
                } catch (Exception e3) {
                    if4.g(e3, true);
                }
                if (tLObject4 != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject4;
                    n06.y1 = joinaspeers.peers;
                    n06.A1 = j8;
                    n06.z1 = SystemClock.elapsedRealtime();
                    int i8 = k5Var.a;
                    n06.B1 = i8;
                    qh7.s1(i8).d4(joinaspeers.chats, false);
                    qh7.s1(k5Var.a).k4(joinaspeers.users, false);
                    xj7Var.i(joinaspeers.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                qh7 qh7Var2 = (qh7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                nh7 nh7Var = (nh7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    qh7Var2.v1.l(j9);
                    return;
                }
                qh7Var2.getClass();
                nh7Var.c = SystemClock.elapsedRealtime();
                nh7Var.d = false;
                nh7Var.a = arrayList6;
                nh7Var.b = num;
                qh7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                qh7 qh7Var3 = (qh7) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                long j10 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                TLRPC.TL_messages_getSavedReactionTags tL_messages_getSavedReactionTags = (TLRPC.TL_messages_getSavedReactionTags) this.f;
                if (tLObject5 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject5;
                    qh7Var3.U4.k(j10, tL_messages_savedReactionsTags);
                    qh7Var3.getNotificationCenter().k(yt7.k3, Long.valueOf(j10));
                    qh7Var3.I4(j10, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject5 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && tL_messages_getSavedReactionTags.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    qh7Var3.U4.k(j10, tL_messages_savedReactionsTags2);
                    qh7Var3.getNotificationCenter().k(yt7.k3, Long.valueOf(j10));
                    qh7Var3.I4(j10, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 11:
                qh7 qh7Var4 = (qh7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject6 = (TLObject) this.c;
                long j11 = this.b;
                xm1 xm1Var = (xm1) this.f;
                boolean z3 = tL_error == null && (tLObject6 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = qh7Var4.Z3.edit();
                    qh7Var4.e4(edit, j11, false);
                    edit.putBoolean("dialog_bar_archived" + j11, false);
                    edit.apply();
                    qh7Var4.getNotificationCenter().k(3, new Object[0]);
                    qh7Var4.getNotificationCenter().k(82, Long.valueOf(j11));
                    qh7Var4.i3(qh7Var4.X1(Long.valueOf(j11)), null, true);
                }
                xm1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                ct6 ct6Var = (ct6) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (ct6Var.g != null) {
                    try {
                        new File(ct6Var.g).delete();
                    } catch (Exception e4) {
                        if4.g(e4, true);
                    }
                }
                ct6Var.d = j12;
                ct6Var.g = str8;
                ct6Var.e = null;
                ct6Var.f = null;
                photoViewer.p5.b.setLoading(false);
                wj8 wj8Var = photoViewer.d;
                if (wj8Var != null) {
                    wj8Var.X(photoViewer.O4);
                }
                di8 di8Var = photoViewer.h1;
                if (di8Var != null) {
                    di8Var.setImage(bitmap);
                }
                photoViewer.o2(0);
                CheckBox checkBox = photoViewer.O0;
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
                RectF rectF = ProfileActivity.s7;
                zArr[0] = true;
                ul.r(profileActivity.D5);
                for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                    ((TL_stories.StoryItem) arrayList7.get(i9)).pinned = zArr2[i9];
                }
                profileActivity.getMessagesController().O1().q0(j13, arrayList7, false);
                return;
            case 14:
                vea veaVar = (vea) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final q56 q56Var = (q56) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                mea meaVar = new mea(veaVar);
                meaVar.b = arrayList8;
                meaVar.j = j14;
                meaVar.g = veaVar.getMessagesController().j1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i10 = 0;
                String str9 = "zip";
                while (i10 < size + 1) {
                    Uri uri2 = i10 == 0 ? uri : (Uri) arrayList8.get(i10 - 1);
                    if (uri2 == null || ul.I1(uri2, b3)) {
                        arrayList = arrayList8;
                        i2 = i10;
                        str = str9;
                        if (i2 == 0) {
                            final byte b4 = 0;
                            ul.e3(new Runnable() { // from class: aea
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    q56 q56Var2 = q56Var;
                                    switch (b5) {
                                        case 0:
                                            q56Var2.run(0L);
                                            break;
                                        case 1:
                                            q56Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, fg6.M0(2131748997, null), 0).show();
                                            q56Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String r = df4.r(MediaController.y(uri));
                        String str10 = (r == null || !r.endsWith(".zip")) ? "txt" : str9;
                        String q = MediaController.q(-1L, uri2, str10);
                        if (str9.equals(str10)) {
                            File file = new File(q);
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
                                                    File r2 = MediaController.r(name);
                                                    q = r2.getAbsolutePath();
                                                    FileOutputStream fileOutputStream = new FileOutputStream(r2);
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
                                    if4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    if4.g(e, z2);
                                    file.delete();
                                    if (q != null) {
                                    }
                                    i10 = i2 + 1;
                                    str9 = str;
                                    arrayList8 = arrayList;
                                    b3 = 0;
                                }
                                file.delete();
                                if (q != null) {
                                }
                                i10 = i2 + 1;
                                str9 = str;
                                arrayList8 = arrayList;
                                b3 = 0;
                            } catch (Exception e9) {
                                e = e9;
                                z2 = true;
                                if4.g(e, z2);
                                file.delete();
                                if (q != null) {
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
                        if (q != null) {
                            str = str9;
                        } else {
                            File file2 = new File(q);
                            if (file2.exists()) {
                                long length = file2.length();
                                if (length != 0) {
                                    str = str9;
                                    meaVar.h += length;
                                    if (i2 != 0) {
                                        meaVar.f.add(q);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b5 = 2;
                                            ul.e3(new Runnable() { // from class: aea
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b52 = b5;
                                                    q56 q56Var2 = q56Var;
                                                    switch (b52) {
                                                        case 0:
                                                            q56Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            q56Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, fg6.M0(2131748997, null), 0).show();
                                                            q56Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        meaVar.a = q;
                                    }
                                    meaVar.c.add(q);
                                    hashMap.put(q, meaVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b6 = 1;
                                ul.e3(new Runnable() { // from class: aea
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        q56 q56Var2 = q56Var;
                                        switch (b52) {
                                            case 0:
                                                q56Var2.run(0L);
                                                break;
                                            case 1:
                                                q56Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, fg6.M0(2131748997, null), 0).show();
                                                q56Var2.run(0L);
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
                ul.e3(new af7((Object) veaVar, (Object) hashMap, j14, (Object) meaVar, (Object) q56Var, (byte) 15));
                return;
            case 15:
                vea veaVar2 = (vea) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                mea meaVar2 = (mea) this.c;
                q56 q56Var2 = (q56) this.f;
                veaVar2.y.putAll(hashMap2);
                veaVar2.E.k(j15, meaVar2);
                veaVar2.getFileLoader().i0(meaVar2.a, false, true, 0L, 67108864, true);
                veaVar2.getNotificationCenter().k(yt7.x1, Long.valueOf(j15));
                q56Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    if4.g(th9, true);
                    return;
                }
            case 16:
                m2b m2bVar = (m2b) this.d;
                p11 p11Var = (p11) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                p11Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        m2bVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        m2bVar.j().t(fg6.M0(2131743476, null), null).k(false);
                        return;
                    }
                }
                int i11 = m2bVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull Y1 = qh7.s1(i11).Y1(j16);
                    if (Y1 != null) {
                        int max = Math.max(0, Y1.stargifts_count - 1);
                        Y1.stargifts_count = max;
                        if (max <= 0) {
                            Y1.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull N0 = qh7.s1(i11).N0(-j16);
                    if (N0 != null) {
                        int max2 = Math.max(0, N0.stargifts_count - 1);
                        N0.stargifts_count = max2;
                        if (max2 <= 0) {
                            N0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = m2bVar.w2;
                int i12 = m2bVar.a;
                if (savedStarGift2 != null) {
                    x4b v = x4b.v(i12, false);
                    TL_stars.SavedStarGift savedStarGift3 = m2bVar.w2;
                    if (savedStarGift3 != null) {
                        o4b D = v.D(j16, false);
                        if (D != null) {
                            D.n(savedStarGift3);
                        }
                        n4b n4bVar = (n4b) v.K.get(j16);
                        if (n4bVar != null) {
                            ArrayList arrayList9 = n4bVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj = arrayList9.get(i13);
                                i13++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                o4b e10 = n4bVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e10 != null && e10.n(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    n4bVar.o(tL_starGiftCollection.collection_id);
                                }
                            }
                            o4b o4bVar3 = n4bVar.g;
                            if (o4bVar3 != null) {
                                o4bVar3.n(savedStarGift3);
                            }
                            if (z4) {
                                n4bVar.j();
                                yt7.f(n4bVar.a).k(yt7.K3, Long.valueOf(n4bVar.b), n4bVar);
                            }
                        }
                    }
                } else {
                    x4b.v(i12, false).M(j16);
                }
                m2bVar.dismiss();
                ul.e3(new eva((byte) 2));
                return;
            case 17:
                x4b x4bVar = (x4b) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                k97 k97Var = (k97) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i14 = x4bVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                qh7.s1(i14).k4(tL_messages_messages.users, false);
                qh7.s1(i14).d4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    k97Var.k = tL_messages_messages.messages.get(0);
                    x4bVar.k0(k97Var, j17, runnable, true);
                    return;
                }
            case 18:
                x4b x4bVar2 = (x4b) this.d;
                fkc fkcVar = (fkc) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (x4bVar2.e) {
                    x4bVar2.e(j18, tLObject9, tL_textWithEntities, fkcVar);
                    return;
                } else {
                    x4b.c("NO_BALANCE");
                    fkcVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                ul.f3(new ma6(profileActivity2, (byte) 29), 200L);
                h41 b0 = h41.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = fg6.M0(2131744708, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = ul.U2(fg6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                v4b v4bVar = (v4b) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                qh7 qh7Var5 = (qh7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                v4bVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.b(new yb7(qh7Var5, tLObject10, (byte) 7));
                    return;
                }
                if (tL_error3 != null) {
                    v4bVar.b.f((int) (-v4bVar.h), v4bVar.c(), v4bVar.g);
                    yt7.f(v4bVar.q.a).k(yt7.q1, Long.valueOf(k97.B0(v4bVar.b.k)), Integer.valueOf(v4bVar.b.f1()), v4bVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = v4bVar.a.a;
                        gw1 gw1Var = v4bVar.c;
                        if (j21 >= 0) {
                            str2 = ijc.l(gw1Var.getMessagesController().X1(Long.valueOf(v4bVar.a.a)));
                        } else {
                            TLRPC.Chat M02 = gw1Var.getMessagesController().M0(Long.valueOf(-v4bVar.a.a));
                            str2 = M02 == null ? "" : M02.title;
                        }
                        String str12 = str2;
                        Context parentActivity = v4bVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.H1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new q6b(parentActivity, v4bVar.c.getResourceProvider(), j20, 5, str12, new u4b(v4bVar, j20, b2), 0L).show();
                    }
                    v4bVar.q.Q(false);
                    v4bVar.q.L();
                    return;
                }
                return;
            case 21:
                t7b t7bVar = (t7b) this.d;
                long j22 = this.b;
                x4b x4bVar3 = (x4b) this.e;
                k97 k97Var2 = (k97) this.c;
                gw1 gw1Var2 = (gw1) this.f;
                nd6 nd6Var = t7bVar.H1;
                long j23 = t7bVar.u1;
                if (nd6Var == null) {
                    v4b c0 = x4bVar3.c0(k97Var2, gw1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        ul.e3(new yza((Object) t7bVar, (Object) c0, (byte) 14));
                        return;
                    }
                    return;
                }
                int intValue = nd6Var.a.f(Long.valueOf(j22)).intValue();
                t7bVar.G1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    t7bVar.dismiss();
                    return;
                } else {
                    ul.e3(new d7b(t7bVar, b3));
                    return;
                }
            case 22:
                tcc tccVar = (tcc) this.d;
                occ occVar = (occ) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (tccVar) {
                    arrayList2 = occVar.b;
                    arrayList3 = occVar.c;
                }
                if (tLObject11 instanceof TLRPC.TL_messages_translatedRichMessage) {
                    ArrayList<TL_iv.RichMessage> arrayList10 = ((TLRPC.TL_messages_translatedRichMessage) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i15 = 0; i15 < min; i15++) {
                        ((hkc) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), arrayList10.get(i15), occVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            tccVar.L(j24, false);
                            yt7.e().k(yt7.U4, 1, fg6.M0(2131743543, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            yt7.e().k(yt7.U4, 1, fg6.M0(2131743544, null));
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        ((hkc) arrayList3.get(i16)).a((Integer) arrayList2.get(i16), null, occVar.d);
                    }
                }
                synchronized (tccVar) {
                    for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                        tccVar.y.remove(arrayList2.get(i17));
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
                f9d f9dVar = (f9d) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                f9dVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ af7(ou0 ou0Var, wd wdVar, TLObject tLObject, long j, mkc mkcVar) {
        this.a = (byte) 1;
        this.d = ou0Var;
        this.e = wdVar;
        this.f = tLObject;
        this.b = j;
        this.c = mkcVar;
    }

    public /* synthetic */ af7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ af7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ af7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ af7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
