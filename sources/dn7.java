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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ dn7(xfb xfbVar, TLObject tLObject, cq7 cq7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = xfbVar;
        this.c = tLObject;
        this.d = cq7Var;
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
        yoc yocVar = (yoc) this.d;
        soc socVar = (soc) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (yocVar) {
            arrayList = socVar.b;
            arrayList2 = socVar.d;
            arrayList3 = socVar.c;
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
                voc vocVar = (voc) pair.first;
                voc vocVar2 = (voc) pair.second;
                voc vocVar3 = new voc();
                if (vocVar2 != null && (tL_textWithEntities5 = vocVar2.a) != null) {
                    vocVar3.a = tL_textWithEntities5;
                } else if (vocVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    vocVar3.a = onc.I0(vocVar.a, tL_textWithEntities);
                }
                if (vocVar.b.size() != (vocVar2 == null ? 0 : vocVar2.b.size())) {
                    ArrayList arrayList6 = vocVar.b;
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
                        vocVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (vocVar2 != null) {
                        vocVar3.b = vocVar2.b;
                    }
                }
                if (vocVar2 != null && (tL_textWithEntities3 = vocVar2.c) != null) {
                    vocVar3.c = tL_textWithEntities3;
                } else if (vocVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    vocVar3.c = onc.I0(vocVar.c, tL_textWithEntities2);
                }
                arrayList5.add(vocVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((xwc) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (voc) arrayList5.get(i13), socVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    yocVar.L(j, false);
                    v28.e().k(v28.Y4, 1, uo6.M0(2131743395, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    v28.e().k(v28.Y4, 1, uo6.M0(2131743396, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((xwc) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, socVar.e);
                    }
                    synchronized (yocVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            yocVar.y.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (yocVar) {
            }
        }
        i = 0;
        synchronized (yocVar) {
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
    
        rk4.g(r0, r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x09f2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z;
        byte b;
        qfb qfbVar;
        int i;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        ArrayList arrayList;
        Uri uri;
        String str;
        boolean z2;
        ZipInputStream zipInputStream;
        String str2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        byte b2 = 15;
        int i2 = 3;
        String str3 = null;
        byte b3 = 1;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                cq7 cq7Var = (cq7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                cxc cxcVar = (cxc) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.f;
                long j = this.b;
                cq7Var.p4(updates.users, false);
                cq7Var.i4(updates.chats, false);
                if (cxcVar != null) {
                    cxcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    el.f(cq7Var.currentAccount, cq7Var.O0(Long.valueOf(j)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                fw0 fw0Var = (fw0) this.d;
                ef efVar = (ef) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                cxc cxcVar2 = (cxc) this.c;
                efVar.dismiss();
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    cq7.w1(fw0Var.a).p4(connectedstarrefbots.users, false);
                    for (int i3 = 0; i3 < connectedstarrefbots.connected_bots.size(); i3++) {
                        if (connectedstarrefbots.connected_bots.get(i3).bot_id == j2 && !connectedstarrefbots.connected_bots.get(i3).revoked) {
                            cxcVar2.a(connectedstarrefbots.connected_bots.get(i3));
                            return;
                        }
                    }
                }
                cxcVar2.a(null);
                return;
            case 2:
                ok2 ok2Var = (ok2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                bi2 bi2Var = new bi2(j3, ok2Var.Q, null, ok2Var.H, tL_chatBannedRights, str4, 1, true, false, null);
                bi2Var.b1 = new zj2(ok2Var, tLObject2);
                ok2Var.presentFragment(bi2Var);
                return;
            case 3:
                ok2 ok2Var2 = (ok2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                bi2 bi2Var2 = new bi2(j4, ok2Var2.Q, tL_chatAdminRights, null, null, str5, 0, true, false, null);
                bi2Var2.b1 = new ak2(ok2Var2, tLObject3);
                ok2Var2.presentFragment(bi2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                vq3 vq3Var = (vq3) this.d;
                qs7 qs7Var = (qs7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = qs7Var.b;
                try {
                    sQLiteDatabase.executeFast("DELETE FROM popular_bots").stepThis().dispose();
                    sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO popular_bots VALUES(?, ?, ?, ?)");
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        try {
                            try {
                                sQLitePreparedStatement.requery();
                                sQLitePreparedStatement.bindLong(1, ((Long) arrayList4.get(i4)).longValue());
                                sQLitePreparedStatement.bindLong(2, j5);
                                sQLitePreparedStatement.bindString(3, str6);
                                sQLitePreparedStatement.bindInteger(4, i4);
                                sQLitePreparedStatement.step();
                            } catch (Exception e) {
                                e = e;
                                z = true;
                                rk4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                cn.g3(new uq3(vq3Var, b));
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            throw th;
                        }
                    }
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    b = 1;
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                    sQLitePreparedStatement = null;
                } catch (Throwable th2) {
                    th = th2;
                    sQLitePreparedStatement = null;
                    if (sQLitePreparedStatement != null) {
                    }
                    throw th;
                }
                cn.g3(new uq3(vq3Var, b));
                return;
            case 6:
                vq3 vq3Var2 = (vq3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                uq3 uq3Var = (uq3) this.f;
                cq7.w1(vq3Var2.a).p4(arrayList5, true);
                vq3Var2.h.addAll(arrayList5);
                vq3Var2.f = j6;
                vq3Var2.g = str7;
                vq3Var2.e = TextUtils.isEmpty(str7);
                vq3Var2.d = true;
                uq3Var.run();
                return;
            case 7:
                b95 b95Var = (b95) this.d;
                qfb qfbVar2 = (qfb) this.e;
                long j7 = this.b;
                cxc cxcVar3 = (cxc) this.c;
                Context context = (Context) this.f;
                a51 a51Var = b95Var.d2;
                int i5 = 0;
                while (i5 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) cn.W2(i5 == 1 ? uo6.M0(2131749829, str3) : uo6.a0(str3, str3, 2131749825, b95Var.X1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i6 = 0;
                    while (i6 < qfbVar2.l.size() && hashSet.size() < i2) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) qfbVar2.l.get(i6);
                        if (savedStarGift == null || (starGift = savedStarGift.gift) == null || (document = starGift.getDocument()) == null) {
                            i = i6;
                        } else {
                            i = i6;
                            if (!hashSet.contains(Long.valueOf(document.id))) {
                                hashSet2.add(document);
                                hashSet.add(Long.valueOf(document.id));
                            }
                        }
                        i6 = i + 1;
                        i2 = 3;
                    }
                    if (hashSet2.size() > 0) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        spannableStringBuilder2.append((CharSequence) uo6.a0(null, null, 2131749823, im3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new co(document2, a51Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            qfbVar2 = qfbVar2;
                        }
                        qfbVar = qfbVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) cn.H2(cn.m2(spannableStringBuilder2, new gj2(b95Var, cxcVar3, j7, (byte) 25)), true));
                    } else {
                        qfbVar = qfbVar2;
                        spannableStringBuilder.append((CharSequence) cn.H2(cn.m2(uo6.M0(2131749824, null), new zi1(context, (byte) 2)), true));
                    }
                    a51 a51Var2 = i5 == 0 ? a51Var : b95Var.e2;
                    a51Var2.setText(spannableStringBuilder);
                    a51Var2.setMaxWidth(ss5.a(a51Var2.getText(), a51Var2.getPaint()));
                    i5++;
                    qfbVar2 = qfbVar;
                    i2 = 3;
                    str3 = null;
                }
                return;
            case 8:
                ef efVar2 = (ef) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                hs7 hs7Var = (hs7) this.f;
                try {
                    efVar2.dismiss();
                } catch (Exception e3) {
                    rk4.g(e3, true);
                }
                if (tLObject4 != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject4;
                    a96.B1 = joinaspeers.peers;
                    a96.D1 = j8;
                    a96.C1 = SystemClock.elapsedRealtime();
                    int i7 = k5Var.a;
                    a96.E1 = i7;
                    cq7.w1(i7).i4(joinaspeers.chats, false);
                    cq7.w1(k5Var.a).p4(joinaspeers.users, false);
                    hs7Var.p(joinaspeers.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                cq7 cq7Var2 = (cq7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                zp7 zp7Var = (zp7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    cq7Var2.y1.l(j9);
                    return;
                }
                cq7Var2.getClass();
                zp7Var.c = SystemClock.elapsedRealtime();
                zp7Var.d = false;
                zp7Var.a = arrayList6;
                zp7Var.b = num;
                cq7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                cq7 cq7Var3 = (cq7) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                long j10 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                TLMethod_messages_getSavedReactionTags tLMethod_messages_getSavedReactionTags = (TLMethod_messages_getSavedReactionTags) this.f;
                if (tLObject5 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject5;
                    cq7Var3.Y4.k(j10, tL_messages_savedReactionsTags);
                    cq7Var3.getNotificationCenter().k(v28.n3, Long.valueOf(j10));
                    cq7Var3.N4(j10, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject5 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && tLMethod_messages_getSavedReactionTags.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    cq7Var3.Y4.k(j10, tL_messages_savedReactionsTags2);
                    cq7Var3.getNotificationCenter().k(v28.n3, Long.valueOf(j10));
                    cq7Var3.N4(j10, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 11:
                cq7 cq7Var4 = (cq7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject6 = (TLObject) this.c;
                long j11 = this.b;
                po1 po1Var = (po1) this.f;
                boolean z3 = tL_error == null && (tLObject6 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = cq7Var4.c4.edit();
                    cq7Var4.j4(edit, j11, false);
                    edit.putBoolean("dialog_bar_archived" + j11, false);
                    edit.apply();
                    cq7Var4.getNotificationCenter().k(3, new Object[0]);
                    cq7Var4.getNotificationCenter().k(82, Long.valueOf(j11));
                    cq7Var4.n3(cq7Var4.b2(Long.valueOf(j11)), null, true);
                }
                po1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                l17 l17Var = (l17) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (l17Var.g != null) {
                    try {
                        new File(l17Var.g).delete();
                    } catch (Exception e4) {
                        rk4.g(e4, true);
                    }
                }
                l17Var.d = j12;
                l17Var.g = str8;
                l17Var.e = null;
                l17Var.f = null;
                photoViewer.s5.b.setLoading(false);
                ct8 ct8Var = photoViewer.d;
                if (ct8Var != null) {
                    ct8Var.X(photoViewer.R4);
                }
                kr8 kr8Var = photoViewer.k1;
                if (kr8Var != null) {
                    kr8Var.setImage(bitmap);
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
                for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                    ((TL_stories.StoryItem) arrayList7.get(i8)).pinned = zArr2[i8];
                }
                profileActivity.getMessagesController().S1().q0(j13, arrayList7, false);
                return;
            case 14:
                epa epaVar = (epa) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri2 = (Uri) this.c;
                final fe6 fe6Var = (fe6) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                voa voaVar = new voa(epaVar);
                voaVar.b = arrayList8;
                voaVar.j = j14;
                voaVar.g = epaVar.getMessagesController().n1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i9 = 0;
                String str9 = "zip";
                while (i9 < size + 1) {
                    Uri uri3 = i9 == 0 ? uri2 : (Uri) arrayList8.get(i9 - 1);
                    if (uri3 == null || cn.K1(uri3, b4)) {
                        arrayList = arrayList8;
                        uri = uri2;
                        str = str9;
                        if (i9 == 0) {
                            final byte b5 = 0;
                            cn.g3(new Runnable() { // from class: joa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    fe6 fe6Var2 = fe6Var;
                                    switch (b6) {
                                        case 0:
                                            fe6Var2.run(0L);
                                            break;
                                        case 1:
                                            fe6Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, uo6.M0(2131748892, null), 0).show();
                                            fe6Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String s = mk4.s(MediaController.w(uri2));
                        String str10 = (s == null || !s.endsWith(".zip")) ? "txt" : str9;
                        String o = MediaController.o(-1L, uri3, str10);
                        if (str9.equals(str10)) {
                            File file = new File(o);
                            try {
                                zipInputStream = new ZipInputStream(new FileInputStream(file));
                                try {
                                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                                    while (true) {
                                        if (nextEntry == null) {
                                            arrayList = arrayList8;
                                            uri = uri2;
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
                                                            uri = uri2;
                                                            if (read > 0) {
                                                                try {
                                                                    fileOutputStream.write(bArr, 0, read);
                                                                    uri2 = uri;
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    Throwable th4 = th;
                                                                    try {
                                                                        zipInputStream.close();
                                                                    } catch (Throwable th5) {
                                                                        th4.addSuppressed(th5);
                                                                    }
                                                                    throw th4;
                                                                    break;
                                                                }
                                                            } else {
                                                                fileOutputStream.close();
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            uri = uri2;
                                                            Throwable th42 = th;
                                                            zipInputStream.close();
                                                            throw th42;
                                                        }
                                                    }
                                                } else {
                                                    nextEntry = zipInputStream.getNextEntry();
                                                    arrayList8 = arrayList8;
                                                    uri2 = uri2;
                                                }
                                            }
                                        }
                                    }
                                    zipInputStream.closeEntry();
                                } catch (Throwable th7) {
                                    th = th7;
                                    arrayList = arrayList8;
                                }
                            } catch (IOException e5) {
                                e = e5;
                                arrayList = arrayList8;
                                uri = uri2;
                            } catch (Exception e6) {
                                e = e6;
                                arrayList = arrayList8;
                                uri = uri2;
                            }
                            try {
                                zipInputStream.close();
                                z2 = true;
                            } catch (IOException e7) {
                                e = e7;
                                z2 = true;
                                try {
                                    rk4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    rk4.g(e, z2);
                                    file.delete();
                                    if (o != null) {
                                    }
                                    i9++;
                                    str9 = str;
                                    arrayList8 = arrayList;
                                    uri2 = uri;
                                    b4 = 0;
                                }
                                file.delete();
                                if (o != null) {
                                }
                                i9++;
                                str9 = str;
                                arrayList8 = arrayList;
                                uri2 = uri;
                                b4 = 0;
                            } catch (Exception e9) {
                                e = e9;
                                z2 = true;
                                rk4.g(e, z2);
                                file.delete();
                                if (o != null) {
                                }
                                i9++;
                                str9 = str;
                                arrayList8 = arrayList;
                                uri2 = uri;
                                b4 = 0;
                            }
                            file.delete();
                        } else {
                            arrayList = arrayList8;
                            uri = uri2;
                        }
                        if (o != null) {
                            str = str9;
                        } else {
                            File file2 = new File(o);
                            if (file2.exists()) {
                                long length = file2.length();
                                if (length != 0) {
                                    str = str9;
                                    voaVar.h += length;
                                    if (i9 != 0) {
                                        voaVar.f.add(o);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b6 = 2;
                                            cn.g3(new Runnable() { // from class: joa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b62 = b6;
                                                    fe6 fe6Var2 = fe6Var;
                                                    switch (b62) {
                                                        case 0:
                                                            fe6Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            fe6Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, uo6.M0(2131748892, null), 0).show();
                                                            fe6Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        voaVar.a = o;
                                    }
                                    voaVar.c.add(o);
                                    hashMap.put(o, voaVar);
                                }
                            }
                            str = str9;
                            if (i9 == 0) {
                                final byte b7 = 1;
                                cn.g3(new Runnable() { // from class: joa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b7;
                                        fe6 fe6Var2 = fe6Var;
                                        switch (b62) {
                                            case 0:
                                                fe6Var2.run(0L);
                                                break;
                                            case 1:
                                                fe6Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, uo6.M0(2131748892, null), 0).show();
                                                fe6Var2.run(0L);
                                                break;
                                        }
                                    }
                                });
                                return;
                            }
                        }
                    }
                    i9++;
                    str9 = str;
                    arrayList8 = arrayList;
                    uri2 = uri;
                    b4 = 0;
                }
                cn.g3(new dn7((Object) epaVar, (Object) hashMap, j14, (Object) voaVar, (Object) fe6Var, (byte) 15));
                return;
            case 15:
                epa epaVar2 = (epa) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                voa voaVar2 = (voa) this.c;
                fe6 fe6Var2 = (fe6) this.f;
                epaVar2.y.putAll(hashMap2);
                epaVar2.H.k(j15, voaVar2);
                epaVar2.getFileLoader().j0(voaVar2.a, false, true, 0L, 67108864, true);
                epaVar2.getNotificationCenter().k(v28.x1, Long.valueOf(j15));
                fe6Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th8) {
                    rk4.g(th8, true);
                    return;
                }
            case 16:
                ndb ndbVar = (ndb) this.d;
                j31 j31Var = (j31) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                j31Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        ndbVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        ndbVar.j().t(uo6.M0(2131743328, null), null).k(false);
                        return;
                    }
                }
                int i10 = ndbVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull c2 = cq7.w1(i10).c2(j16);
                    if (c2 != null) {
                        int max = Math.max(0, c2.stargifts_count - 1);
                        c2.stargifts_count = max;
                        if (max <= 0) {
                            c2.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull P0 = cq7.w1(i10).P0(-j16);
                    if (P0 != null) {
                        int max2 = Math.max(0, P0.stargifts_count - 1);
                        P0.stargifts_count = max2;
                        if (max2 <= 0) {
                            P0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = ndbVar.C2;
                int i11 = ndbVar.a;
                if (savedStarGift2 != null) {
                    zfb v = zfb.v(i11, false);
                    TL_stars.SavedStarGift savedStarGift3 = ndbVar.C2;
                    if (savedStarGift3 != null) {
                        qfb D = v.D(j16, false);
                        if (D != null) {
                            D.n(savedStarGift3);
                        }
                        pfb pfbVar = (pfb) v.K.get(j16);
                        if (pfbVar != null) {
                            ArrayList arrayList9 = pfbVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i12 = 0;
                            while (i12 < size2) {
                                Object obj = arrayList9.get(i12);
                                i12++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                qfb e10 = pfbVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e10 != null && e10.n(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    pfbVar.o(tL_starGiftCollection.collection_id);
                                }
                            }
                            qfb qfbVar3 = pfbVar.g;
                            if (qfbVar3 != null) {
                                qfbVar3.n(savedStarGift3);
                            }
                            if (z4) {
                                pfbVar.j();
                                v28.f(pfbVar.a).k(v28.N3, Long.valueOf(pfbVar.b), pfbVar);
                            }
                        }
                    }
                } else {
                    zfb.v(i11, false).M(j16);
                }
                ndbVar.dismiss();
                cn.g3(new ebb((byte) 0));
                return;
            case 17:
                zfb zfbVar = (zfb) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                qh7 qh7Var = (qh7) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i13 = zfbVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                cq7.w1(i13).p4(tL_messages_messages.users, false);
                cq7.w1(i13).i4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    qh7Var.k = tL_messages_messages.messages.get(0);
                    zfbVar.k0(qh7Var, j17, runnable, true);
                    return;
                }
            case 18:
                zfb zfbVar2 = (zfb) this.d;
                vwc vwcVar = (vwc) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (zfbVar2.e) {
                    zfbVar2.e(j18, tLObject9, tL_textWithEntities, vwcVar);
                    return;
                } else {
                    zfb.c("NO_BALANCE");
                    vwcVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                cn.h3(new cfb(profileActivity2, b4), 200L);
                b61 b0 = b61.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = uo6.M0(2131744562, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = cn.W2(uo6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                xfb xfbVar = (xfb) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                cq7 cq7Var5 = (cq7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                xfbVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.b(new lk7(cq7Var5, tLObject10, (byte) 8));
                    return;
                }
                if (tL_error3 != null) {
                    xfbVar.b.f((int) (-xfbVar.h), xfbVar.c(), xfbVar.g);
                    v28.f(xfbVar.q.a).k(v28.q1, Long.valueOf(qh7.E0(xfbVar.b.k)), Integer.valueOf(xfbVar.b.i1()), xfbVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = xfbVar.a.a;
                        wx1 wx1Var = xfbVar.c;
                        if (j21 >= 0) {
                            str2 = lvc.l(wx1Var.getMessagesController().b2(Long.valueOf(xfbVar.a.a)));
                        } else {
                            TLRPC.Chat O0 = wx1Var.getMessagesController().O0(Long.valueOf(-xfbVar.a.a));
                            str2 = O0 == null ? "" : O0.title;
                        }
                        String str12 = str2;
                        Context parentActivity = xfbVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.N1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new thb(parentActivity, xfbVar.c.getResourceProvider(), j20, 5, str12, new wfb(xfbVar, j20, b3), 0L).show();
                    }
                    xfbVar.q.Q(false);
                    xfbVar.q.L();
                    return;
                }
                return;
            case 21:
                vib vibVar = (vib) this.d;
                long j22 = this.b;
                zfb zfbVar3 = (zfb) this.e;
                qh7 qh7Var2 = (qh7) this.c;
                wx1 wx1Var2 = (wx1) this.f;
                dm6 dm6Var = vibVar.K1;
                long j23 = vibVar.x1;
                if (dm6Var == null) {
                    xfb c0 = zfbVar3.c0(qh7Var2, wx1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        cn.g3(new xab(vibVar, c0, b2));
                        return;
                    }
                    return;
                }
                int intValue = dm6Var.a.f(Long.valueOf(j22)).intValue();
                vibVar.J1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    vibVar.dismiss();
                    return;
                } else {
                    cn.g3(new fib(vibVar, b4));
                    return;
                }
            case 22:
                yoc yocVar = (yoc) this.d;
                toc tocVar = (toc) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (yocVar) {
                    arrayList2 = tocVar.b;
                    arrayList3 = tocVar.c;
                }
                if (tLObject11 instanceof TLRPC.TL_messages_translatedRichMessage) {
                    ArrayList<TL_iv.RichMessage> arrayList10 = ((TLRPC.TL_messages_translatedRichMessage) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i14 = 0; i14 < min; i14++) {
                        ((xwc) arrayList3.get(i14)).a((Integer) arrayList2.get(i14), arrayList10.get(i14), tocVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            yocVar.L(j24, false);
                            v28.e().k(v28.Y4, 1, uo6.M0(2131743395, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            v28.e().k(v28.Y4, 1, uo6.M0(2131743396, null));
                        }
                    }
                    for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                        ((xwc) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), null, tocVar.d);
                    }
                }
                synchronized (yocVar) {
                    for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                        yocVar.y.remove(arrayList2.get(i16));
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
                mnd mndVar = (mnd) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                mndVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ dn7(fw0 fw0Var, ef efVar, TLObject tLObject, long j, cxc cxcVar) {
        this.a = (byte) 1;
        this.d = fw0Var;
        this.e = efVar;
        this.f = tLObject;
        this.b = j;
        this.c = cxcVar;
    }

    public /* synthetic */ dn7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ dn7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ dn7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ dn7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
