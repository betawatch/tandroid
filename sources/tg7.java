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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class tg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tg7(b7b b7bVar, TLObject tLObject, lj7 lj7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = b7bVar;
        this.c = tLObject;
        this.d = lj7Var;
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
        hfc hfcVar = (hfc) this.d;
        bfc bfcVar = (bfc) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (hfcVar) {
            arrayList = bfcVar.b;
            arrayList2 = bfcVar.d;
            arrayList3 = bfcVar.c;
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
                efc efcVar = (efc) pair.first;
                efc efcVar2 = (efc) pair.second;
                efc efcVar3 = new efc();
                if (efcVar2 != null && (tL_textWithEntities5 = efcVar2.a) != null) {
                    efcVar3.a = tL_textWithEntities5;
                } else if (efcVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    efcVar3.a = xdc.H0(efcVar.a, tL_textWithEntities);
                }
                if (efcVar.b.size() != (efcVar2 == null ? 0 : efcVar2.b.size())) {
                    ArrayList arrayList6 = efcVar.b;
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
                        efcVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (efcVar2 != null) {
                        efcVar3.b = efcVar2.b;
                    }
                }
                if (efcVar2 != null && (tL_textWithEntities3 = efcVar2.c) != null) {
                    efcVar3.c = tL_textWithEntities3;
                } else if (efcVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    efcVar3.c = xdc.H0(efcVar.c, tL_textWithEntities2);
                }
                arrayList5.add(efcVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((smc) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (efc) arrayList5.get(i13), bfcVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    hfcVar.L(j, false);
                    rv7.e().k(rv7.U4, 1, hi6.M0(2131743504, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    rv7.e().k(rv7.U4, 1, hi6.M0(2131743505, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((smc) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, bfcVar.e);
                    }
                    synchronized (hfcVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            hfcVar.y.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (hfcVar) {
            }
        }
        i = 0;
        synchronized (hfcVar) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x03aa, code lost:
    
        if (r2.collection_id.contains(java.lang.Integer.valueOf(r10.collection_id)) != false) goto L132;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x09eb  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z;
        byte b;
        u6b u6bVar;
        int i;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        ArrayList arrayList;
        String str;
        String str2;
        String str3;
        boolean z2;
        String str4;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2 = 3;
        String str5 = null;
        byte b2 = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                lj7 lj7Var = (lj7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                xmc xmcVar = (xmc) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.f;
                long j = this.b;
                lj7Var.k4(updates.users, false);
                lj7Var.d4(updates.chats, false);
                if (xmcVar != null) {
                    xmcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    dk.f(lj7Var.currentAccount, lj7Var.M0(Long.valueOf(j)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                tu0 tu0Var = (tu0) this.d;
                de deVar = (de) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                xmc xmcVar2 = (xmc) this.c;
                deVar.dismiss();
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    lj7.s1(tu0Var.a).k4(connectedstarrefbots.users, false);
                    for (int i3 = 0; i3 < connectedstarrefbots.connected_bots.size(); i3++) {
                        if (connectedstarrefbots.connected_bots.get(i3).bot_id == j2 && !connectedstarrefbots.connected_bots.get(i3).revoked) {
                            xmcVar2.a(connectedstarrefbots.connected_bots.get(i3));
                            return;
                        }
                    }
                }
                xmcVar2.a(null);
                return;
            case 2:
                ji2 ji2Var = (ji2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str6 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                xf2 xf2Var = new xf2(j3, ji2Var.N, null, ji2Var.E, tL_chatBannedRights, str6, 1, true, false, null);
                xf2Var.Y0 = new uh2(ji2Var, tLObject2);
                ji2Var.presentFragment(xf2Var);
                return;
            case 3:
                ji2 ji2Var2 = (ji2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str7 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                xf2 xf2Var2 = new xf2(j4, ji2Var2.N, tL_chatAdminRights, null, null, str7, 0, true, false, null);
                xf2Var2.Y0 = new vh2(ji2Var2, tLObject3);
                ji2Var2.presentFragment(xf2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                en3 en3Var = (en3) this.d;
                zl7 zl7Var = (zl7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str8 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = zl7Var.b;
                try {
                    sQLiteDatabase.executeFast("DELETE FROM popular_bots").stepThis().dispose();
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO popular_bots VALUES(?, ?, ?, ?)");
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        try {
                            executeFast.requery();
                            executeFast.bindLong(1, ((Long) arrayList4.get(i4)).longValue());
                            executeFast.bindLong(2, j5);
                            executeFast.bindString(3, str8);
                            executeFast.bindInteger(4, i4);
                            executeFast.step();
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement = executeFast;
                            z = true;
                            try {
                                bg4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                bm.f3(new dn3(en3Var, b));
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
                bm.f3(new dn3(en3Var, b));
                return;
            case 6:
                en3 en3Var2 = (en3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str9 = (String) this.c;
                dn3 dn3Var = (dn3) this.f;
                lj7.s1(en3Var2.a).k4(arrayList5, true);
                en3Var2.h.addAll(arrayList5);
                en3Var2.f = j6;
                en3Var2.g = str9;
                en3Var2.e = TextUtils.isEmpty(str9);
                en3Var2.d = true;
                dn3Var.run();
                return;
            case 7:
                p35 p35Var = (p35) this.d;
                u6b u6bVar2 = (u6b) this.e;
                long j7 = this.b;
                xmc xmcVar3 = (xmc) this.c;
                Context context = (Context) this.f;
                k31 k31Var = p35Var.a2;
                int i5 = 0;
                while (i5 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) bm.V2(i5 == 1 ? hi6.M0(2131749900, str5) : hi6.a0(str5, str5, 2131749896, p35Var.U1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i6 = 0;
                    while (i6 < u6bVar2.l.size() && hashSet.size() < i2) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) u6bVar2.l.get(i6);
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
                        spannableStringBuilder2.append((CharSequence) hi6.a0(null, null, 2131749894, si3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new bn(document2, k31Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            u6bVar2 = u6bVar2;
                        }
                        u6bVar = u6bVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) bm.G2(bm.l2(spannableStringBuilder2, new bh2(p35Var, xmcVar3, j7, (byte) 23)), true));
                    } else {
                        u6bVar = u6bVar2;
                        spannableStringBuilder.append((CharSequence) bm.G2(bm.l2(hi6.M0(2131749895, null), new jh1(context, (byte) 2)), true));
                    }
                    k31 k31Var2 = i5 == 0 ? k31Var : p35Var.b2;
                    k31Var2.setText(spannableStringBuilder);
                    k31Var2.setMaxWidth(um5.a(k31Var2.getText(), k31Var2.getPaint()));
                    i5++;
                    u6bVar2 = u6bVar;
                    i2 = 3;
                    str5 = null;
                }
                return;
            case 8:
                de deVar2 = (de) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                ql7 ql7Var = (ql7) this.f;
                try {
                    deVar2.dismiss();
                } catch (Exception e3) {
                    bg4.g(e3, true);
                }
                if (tLObject4 != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject4;
                    n26.y1 = joinaspeers.peers;
                    n26.A1 = j8;
                    n26.z1 = SystemClock.elapsedRealtime();
                    int i7 = k5Var.a;
                    n26.B1 = i7;
                    lj7.s1(i7).d4(joinaspeers.chats, false);
                    lj7.s1(k5Var.a).k4(joinaspeers.users, false);
                    ql7Var.n(joinaspeers.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                lj7 lj7Var2 = (lj7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                ij7 ij7Var = (ij7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    lj7Var2.v1.l(j9);
                    return;
                }
                lj7Var2.getClass();
                ij7Var.c = SystemClock.elapsedRealtime();
                ij7Var.d = false;
                ij7Var.a = arrayList6;
                ij7Var.b = num;
                lj7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                lj7 lj7Var3 = (lj7) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                long j10 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                TLRPC.TL_messages_getSavedReactionTags tL_messages_getSavedReactionTags = (TLRPC.TL_messages_getSavedReactionTags) this.f;
                if (tLObject5 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject5;
                    lj7Var3.U4.k(j10, tL_messages_savedReactionsTags);
                    lj7Var3.getNotificationCenter().k(rv7.k3, Long.valueOf(j10));
                    lj7Var3.I4(j10, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject5 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && tL_messages_getSavedReactionTags.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    lj7Var3.U4.k(j10, tL_messages_savedReactionsTags2);
                    lj7Var3.getNotificationCenter().k(rv7.k3, Long.valueOf(j10));
                    lj7Var3.I4(j10, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 11:
                lj7 lj7Var4 = (lj7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject6 = (TLObject) this.c;
                long j11 = this.b;
                ym1 ym1Var = (ym1) this.f;
                boolean z3 = tL_error == null && (tLObject6 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = lj7Var4.Z3.edit();
                    lj7Var4.e4(edit, j11, false);
                    edit.putBoolean("dialog_bar_archived" + j11, false);
                    edit.apply();
                    lj7Var4.getNotificationCenter().k(3, new Object[0]);
                    lj7Var4.getNotificationCenter().k(82, Long.valueOf(j11));
                    lj7Var4.i3(lj7Var4.X1(Long.valueOf(j11)), null, true);
                }
                ym1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                tu6 tu6Var = (tu6) this.e;
                long j12 = this.b;
                String str10 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (tu6Var.g != null) {
                    try {
                        new File(tu6Var.g).delete();
                    } catch (Exception e4) {
                        bg4.g(e4, true);
                    }
                }
                tu6Var.d = j12;
                tu6Var.g = str10;
                tu6Var.e = null;
                tu6Var.f = null;
                photoViewer.p5.b.setLoading(false);
                xl8 xl8Var = photoViewer.d;
                if (xl8Var != null) {
                    xl8Var.X(photoViewer.O4);
                }
                dk8 dk8Var = photoViewer.h1;
                if (dk8Var != null) {
                    dk8Var.setImage(bitmap);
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
                bm.r(profileActivity.D5);
                for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                    ((TL_stories.StoryItem) arrayList7.get(i8)).pinned = zArr2[i8];
                }
                profileActivity.getMessagesController().O1().q0(j13, arrayList7, false);
                return;
            case 14:
                qga qgaVar = (qga) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final q76 q76Var = (q76) this.f;
                String str11 = "zip";
                String str12 = "txt";
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                hga hgaVar = new hga(qgaVar);
                hgaVar.b = arrayList8;
                hgaVar.j = j14;
                hgaVar.g = qgaVar.getMessagesController().j1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i9 = 0;
                while (i9 < size + 1) {
                    Uri uri2 = i9 == 0 ? uri : (Uri) arrayList8.get(i9 - 1);
                    if (uri2 == null || bm.J1(uri2, b2)) {
                        arrayList = arrayList8;
                        str = str11;
                        str2 = str12;
                        if (i9 == 0) {
                            final byte b4 = 0;
                            bm.f3(new Runnable() { // from class: vfa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    q76 q76Var2 = q76Var;
                                    switch (b5) {
                                        case 0:
                                            q76Var2.run(0L);
                                            break;
                                        case 1:
                                            q76Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, hi6.M0(2131748971, null), 0).show();
                                            q76Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String r = wf4.r(MediaController.x(uri));
                        if (r == null || !r.endsWith(".zip")) {
                            str2 = str12;
                            str3 = str2;
                        } else {
                            str3 = str11;
                            str2 = str12;
                        }
                        String p = MediaController.p(-1L, uri2, str3);
                        if (str11.equals(str3)) {
                            File file = new File(p);
                            try {
                                ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(file));
                                try {
                                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                                    while (true) {
                                        if (nextEntry == null) {
                                            arrayList = arrayList8;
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
                                                    File q = MediaController.q(name);
                                                    p = q.getAbsolutePath();
                                                    FileOutputStream fileOutputStream = new FileOutputStream(q);
                                                    byte[] bArr = new byte[1024];
                                                    while (true) {
                                                        int read = zipInputStream.read(bArr);
                                                        arrayList = arrayList8;
                                                        if (read > 0) {
                                                            try {
                                                                fileOutputStream.write(bArr, 0, read);
                                                                arrayList8 = arrayList;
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
                                                    }
                                                } else {
                                                    nextEntry = zipInputStream.getNextEntry();
                                                    arrayList8 = arrayList8;
                                                }
                                            }
                                        }
                                    }
                                    zipInputStream.closeEntry();
                                    try {
                                        zipInputStream.close();
                                        z2 = true;
                                    } catch (IOException e5) {
                                        e = e5;
                                        z2 = true;
                                        try {
                                            bg4.g(e, true);
                                        } catch (Exception e6) {
                                            e = e6;
                                            bg4.g(e, z2);
                                            file.delete();
                                            if (p != null) {
                                            }
                                            i9++;
                                            str12 = str2;
                                            str11 = str;
                                            arrayList8 = arrayList;
                                            b2 = 0;
                                        }
                                        file.delete();
                                        if (p != null) {
                                        }
                                        i9++;
                                        str12 = str2;
                                        str11 = str;
                                        arrayList8 = arrayList;
                                        b2 = 0;
                                    } catch (Exception e7) {
                                        e = e7;
                                        z2 = true;
                                        bg4.g(e, z2);
                                        file.delete();
                                        if (p != null) {
                                        }
                                        i9++;
                                        str12 = str2;
                                        str11 = str;
                                        arrayList8 = arrayList;
                                        b2 = 0;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    arrayList = arrayList8;
                                }
                            } catch (IOException e8) {
                                e = e8;
                                arrayList = arrayList8;
                            } catch (Exception e9) {
                                e = e9;
                                arrayList = arrayList8;
                            }
                            try {
                                file.delete();
                            } catch (Exception e10) {
                                bg4.g(e10, z2);
                            }
                        } else {
                            arrayList = arrayList8;
                        }
                        if (p != null) {
                            str = str11;
                        } else {
                            File file2 = new File(p);
                            if (file2.exists()) {
                                long length = file2.length();
                                if (length != 0) {
                                    str = str11;
                                    hgaVar.h += length;
                                    if (i9 != 0) {
                                        hgaVar.f.add(p);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b5 = 2;
                                            bm.f3(new Runnable() { // from class: vfa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b52 = b5;
                                                    q76 q76Var2 = q76Var;
                                                    switch (b52) {
                                                        case 0:
                                                            q76Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            q76Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, hi6.M0(2131748971, null), 0).show();
                                                            q76Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        hgaVar.a = p;
                                    }
                                    hgaVar.c.add(p);
                                    hashMap.put(p, hgaVar);
                                }
                            }
                            str = str11;
                            if (i9 == 0) {
                                final byte b6 = 1;
                                bm.f3(new Runnable() { // from class: vfa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        q76 q76Var2 = q76Var;
                                        switch (b52) {
                                            case 0:
                                                q76Var2.run(0L);
                                                break;
                                            case 1:
                                                q76Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, hi6.M0(2131748971, null), 0).show();
                                                q76Var2.run(0L);
                                                break;
                                        }
                                    }
                                });
                                return;
                            }
                        }
                    }
                    i9++;
                    str12 = str2;
                    str11 = str;
                    arrayList8 = arrayList;
                    b2 = 0;
                }
                bm.f3(new tg7((Object) qgaVar, (Object) hashMap, j14, (Object) hgaVar, (Object) q76Var, (byte) 15));
                return;
            case 15:
                qga qgaVar2 = (qga) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                hga hgaVar2 = (hga) this.c;
                q76 q76Var2 = (q76) this.f;
                qgaVar2.y.putAll(hashMap2);
                qgaVar2.E.k(j15, hgaVar2);
                qgaVar2.getFileLoader().i0(hgaVar2.a, false, true, 0L, 67108864, true);
                qgaVar2.getNotificationCenter().k(rv7.x1, Long.valueOf(j15));
                q76Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th8) {
                    bg4.g(th8, true);
                    return;
                }
            case 16:
                s4b s4bVar = (s4b) this.d;
                u11 u11Var = (u11) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                u11Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        s4bVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        s4bVar.j().t(hi6.M0(2131743437, null), null).k(false);
                        return;
                    }
                }
                int i10 = s4bVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull Y1 = lj7.s1(i10).Y1(j16);
                    if (Y1 != null) {
                        int max = Math.max(0, Y1.stargifts_count - 1);
                        Y1.stargifts_count = max;
                        if (max <= 0) {
                            Y1.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull N0 = lj7.s1(i10).N0(-j16);
                    if (N0 != null) {
                        int max2 = Math.max(0, N0.stargifts_count - 1);
                        N0.stargifts_count = max2;
                        if (max2 <= 0) {
                            N0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = s4bVar.z2;
                int i11 = s4bVar.a;
                if (savedStarGift2 != null) {
                    d7b v = d7b.v(i11, false);
                    TL_stars.SavedStarGift savedStarGift3 = s4bVar.z2;
                    if (savedStarGift3 != null) {
                        u6b D = v.D(j16, false);
                        if (D != null) {
                            D.n(savedStarGift3);
                        }
                        t6b t6bVar = (t6b) v.K.get(j16);
                        if (t6bVar != null) {
                            ArrayList arrayList9 = t6bVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i12 = 0;
                            while (i12 < size2) {
                                Object obj = arrayList9.get(i12);
                                i12++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                u6b e11 = t6bVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e11 != null && e11.n(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    t6bVar.o(tL_starGiftCollection.collection_id);
                                }
                            }
                            u6b u6bVar3 = t6bVar.g;
                            if (u6bVar3 != null) {
                                u6bVar3.n(savedStarGift3);
                            }
                            if (z4) {
                                t6bVar.j();
                                rv7.f(t6bVar.a).k(rv7.K3, Long.valueOf(t6bVar.b), t6bVar);
                            }
                        }
                    }
                } else {
                    d7b.v(i11, false).M(j16);
                }
                s4bVar.dismiss();
                bm.f3(new gxa((byte) 1));
                return;
            case 17:
                d7b d7bVar = (d7b) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                ab7 ab7Var = (ab7) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i13 = d7bVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                lj7.s1(i13).k4(tL_messages_messages.users, false);
                lj7.s1(i13).d4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    ab7Var.k = tL_messages_messages.messages.get(0);
                    d7bVar.k0(ab7Var, j17, runnable, true);
                    return;
                }
            case 18:
                d7b d7bVar2 = (d7b) this.d;
                qmc qmcVar = (qmc) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (d7bVar2.e) {
                    d7bVar2.e(j18, tLObject9, tL_textWithEntities, qmcVar);
                    return;
                } else {
                    d7b.c("NO_BALANCE");
                    qmcVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str13 = (String) this.f;
                bm.g3(new pc6(profileActivity2, (byte) 29), 200L);
                m41 b0 = m41.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = hi6.M0(2131744669, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = bm.V2(hi6.G((int) j19, "StarsGiftCompletedChannelText", str13));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                b7b b7bVar = (b7b) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                lj7 lj7Var5 = (lj7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                b7bVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.b(new rd7(lj7Var5, tLObject10, (byte) 7));
                    return;
                }
                if (tL_error3 != null) {
                    b7bVar.b.f((int) (-b7bVar.h), b7bVar.c(), b7bVar.g);
                    rv7.f(b7bVar.q.a).k(rv7.q1, Long.valueOf(ab7.B0(b7bVar.b.k)), Integer.valueOf(b7bVar.b.f1()), b7bVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = b7bVar.a.a;
                        gw1 gw1Var = b7bVar.c;
                        if (j21 >= 0) {
                            str4 = rlc.l(gw1Var.getMessagesController().X1(Long.valueOf(b7bVar.a.a)));
                        } else {
                            TLRPC.Chat M02 = gw1Var.getMessagesController().M0(Long.valueOf(-b7bVar.a.a));
                            str4 = M02 == null ? "" : M02.title;
                        }
                        String str14 = str4;
                        Context parentActivity = b7bVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.I1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new y8b(parentActivity, b7bVar.c.getResourceProvider(), j20, 5, str14, new a7b(b7bVar, j20, b3), 0L).show();
                    }
                    b7bVar.q.Q(false);
                    b7bVar.q.L();
                    return;
                }
                return;
            case 21:
                aab aabVar = (aab) this.d;
                long j22 = this.b;
                d7b d7bVar3 = (d7b) this.e;
                ab7 ab7Var2 = (ab7) this.c;
                gw1 gw1Var2 = (gw1) this.f;
                pf6 pf6Var = aabVar.H1;
                long j23 = aabVar.u1;
                if (pf6Var == null) {
                    b7b c0 = d7bVar3.c0(ab7Var2, gw1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        bm.f3(new ara((Object) aabVar, (Object) c0, (byte) 25));
                        return;
                    }
                    return;
                }
                int intValue = pf6Var.a.f(Long.valueOf(j22)).intValue();
                aabVar.G1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    aabVar.dismiss();
                    return;
                } else {
                    bm.f3(new k9b(aabVar, b2));
                    return;
                }
            case 22:
                hfc hfcVar = (hfc) this.d;
                cfc cfcVar = (cfc) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (hfcVar) {
                    arrayList2 = cfcVar.b;
                    arrayList3 = cfcVar.c;
                }
                if (tLObject11 instanceof TLRPC.TL_messages_translatedRichMessage) {
                    ArrayList<TL_iv.RichMessage> arrayList10 = ((TLRPC.TL_messages_translatedRichMessage) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i14 = 0; i14 < min; i14++) {
                        ((smc) arrayList3.get(i14)).a((Integer) arrayList2.get(i14), arrayList10.get(i14), cfcVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            hfcVar.L(j24, false);
                            rv7.e().k(rv7.U4, 1, hi6.M0(2131743504, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            rv7.e().k(rv7.U4, 1, hi6.M0(2131743505, null));
                        }
                    }
                    for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                        ((smc) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), null, cfcVar.d);
                    }
                }
                synchronized (hfcVar) {
                    for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                        hfcVar.y.remove(arrayList2.get(i16));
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
                tbd tbdVar = (tbd) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                tbdVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ tg7(tu0 tu0Var, de deVar, TLObject tLObject, long j, xmc xmcVar) {
        this.a = (byte) 1;
        this.d = tu0Var;
        this.e = deVar;
        this.f = tLObject;
        this.b = j;
        this.c = xmcVar;
    }

    public /* synthetic */ tg7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ tg7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ tg7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ tg7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
