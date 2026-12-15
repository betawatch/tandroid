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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class qg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qg7(y6b y6bVar, TLObject tLObject, ij7 ij7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = y6bVar;
        this.c = tLObject;
        this.d = ij7Var;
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
        afc afcVar = (afc) this.d;
        uec uecVar = (uec) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (afcVar) {
            arrayList = uecVar.b;
            arrayList2 = uecVar.d;
            arrayList3 = uecVar.c;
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
                xec xecVar = (xec) pair.first;
                xec xecVar2 = (xec) pair.second;
                xec xecVar3 = new xec();
                if (xecVar2 != null && (tL_textWithEntities5 = xecVar2.a) != null) {
                    xecVar3.a = tL_textWithEntities5;
                } else if (xecVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    xecVar3.a = qdc.H0(xecVar.a, tL_textWithEntities);
                }
                if (xecVar.b.size() != (xecVar2 == null ? 0 : xecVar2.b.size())) {
                    ArrayList arrayList6 = xecVar.b;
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
                        xecVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (xecVar2 != null) {
                        xecVar3.b = xecVar2.b;
                    }
                }
                if (xecVar2 != null && (tL_textWithEntities3 = xecVar2.c) != null) {
                    xecVar3.c = tL_textWithEntities3;
                } else if (xecVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    xecVar3.c = qdc.H0(xecVar.c, tL_textWithEntities2);
                }
                arrayList5.add(xecVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((lmc) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (xec) arrayList5.get(i13), uecVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    afcVar.L(j, false);
                    ov7.e().k(ov7.U4, 1, fi6.M0(2131743504, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    ov7.e().k(ov7.U4, 1, fi6.M0(2131743505, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((lmc) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, uecVar.e);
                    }
                    synchronized (afcVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            afcVar.y.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (afcVar) {
            }
        }
        i = 0;
        synchronized (afcVar) {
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
        r6b r6bVar;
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
                ij7 ij7Var = (ij7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                qmc qmcVar = (qmc) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.f;
                long j = this.b;
                ij7Var.k4(updates.users, false);
                ij7Var.d4(updates.chats, false);
                if (qmcVar != null) {
                    qmcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    dk.f(ij7Var.currentAccount, ij7Var.M0(Long.valueOf(j)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                tu0 tu0Var = (tu0) this.d;
                de deVar = (de) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                qmc qmcVar2 = (qmc) this.c;
                deVar.dismiss();
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    ij7.s1(tu0Var.a).k4(connectedstarrefbots.users, false);
                    for (int i3 = 0; i3 < connectedstarrefbots.connected_bots.size(); i3++) {
                        if (connectedstarrefbots.connected_bots.get(i3).bot_id == j2 && !connectedstarrefbots.connected_bots.get(i3).revoked) {
                            qmcVar2.a(connectedstarrefbots.connected_bots.get(i3));
                            return;
                        }
                    }
                }
                qmcVar2.a(null);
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
                wl7 wl7Var = (wl7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str8 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = wl7Var.b;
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
                                zf4.g(e, z);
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
                ij7.s1(en3Var2.a).k4(arrayList5, true);
                en3Var2.h.addAll(arrayList5);
                en3Var2.f = j6;
                en3Var2.g = str9;
                en3Var2.e = TextUtils.isEmpty(str9);
                en3Var2.d = true;
                dn3Var.run();
                return;
            case 7:
                n35 n35Var = (n35) this.d;
                r6b r6bVar2 = (r6b) this.e;
                long j7 = this.b;
                qmc qmcVar3 = (qmc) this.c;
                Context context = (Context) this.f;
                k31 k31Var = n35Var.a2;
                int i5 = 0;
                while (i5 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) bm.V2(i5 == 1 ? fi6.M0(2131749900, str5) : fi6.a0(str5, str5, 2131749896, n35Var.U1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i6 = 0;
                    while (i6 < r6bVar2.l.size() && hashSet.size() < i2) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) r6bVar2.l.get(i6);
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
                        spannableStringBuilder2.append((CharSequence) fi6.a0(null, null, 2131749894, ri3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new bn(document2, k31Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            r6bVar2 = r6bVar2;
                        }
                        r6bVar = r6bVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) bm.G2(bm.l2(spannableStringBuilder2, new bh2(n35Var, qmcVar3, j7, (byte) 23)), true));
                    } else {
                        r6bVar = r6bVar2;
                        spannableStringBuilder.append((CharSequence) bm.G2(bm.l2(fi6.M0(2131749895, null), new jh1(context, (byte) 2)), true));
                    }
                    k31 k31Var2 = i5 == 0 ? k31Var : n35Var.b2;
                    k31Var2.setText(spannableStringBuilder);
                    k31Var2.setMaxWidth(sm5.a(k31Var2.getText(), k31Var2.getPaint()));
                    i5++;
                    r6bVar2 = r6bVar;
                    i2 = 3;
                    str5 = null;
                }
                return;
            case 8:
                de deVar2 = (de) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                nl7 nl7Var = (nl7) this.f;
                try {
                    deVar2.dismiss();
                } catch (Exception e3) {
                    zf4.g(e3, true);
                }
                if (tLObject4 != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject4;
                    l26.y1 = joinaspeers.peers;
                    l26.A1 = j8;
                    l26.z1 = SystemClock.elapsedRealtime();
                    int i7 = k5Var.a;
                    l26.B1 = i7;
                    ij7.s1(i7).d4(joinaspeers.chats, false);
                    ij7.s1(k5Var.a).k4(joinaspeers.users, false);
                    nl7Var.n(joinaspeers.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                ij7 ij7Var2 = (ij7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                fj7 fj7Var = (fj7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    ij7Var2.v1.l(j9);
                    return;
                }
                ij7Var2.getClass();
                fj7Var.c = SystemClock.elapsedRealtime();
                fj7Var.d = false;
                fj7Var.a = arrayList6;
                fj7Var.b = num;
                ij7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                ij7 ij7Var3 = (ij7) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                long j10 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                TLRPC.TL_messages_getSavedReactionTags tL_messages_getSavedReactionTags = (TLRPC.TL_messages_getSavedReactionTags) this.f;
                if (tLObject5 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject5;
                    ij7Var3.U4.k(j10, tL_messages_savedReactionsTags);
                    ij7Var3.getNotificationCenter().k(ov7.k3, Long.valueOf(j10));
                    ij7Var3.I4(j10, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject5 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && tL_messages_getSavedReactionTags.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    ij7Var3.U4.k(j10, tL_messages_savedReactionsTags2);
                    ij7Var3.getNotificationCenter().k(ov7.k3, Long.valueOf(j10));
                    ij7Var3.I4(j10, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 11:
                ij7 ij7Var4 = (ij7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject6 = (TLObject) this.c;
                long j11 = this.b;
                ym1 ym1Var = (ym1) this.f;
                boolean z3 = tL_error == null && (tLObject6 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = ij7Var4.Z3.edit();
                    ij7Var4.e4(edit, j11, false);
                    edit.putBoolean("dialog_bar_archived" + j11, false);
                    edit.apply();
                    ij7Var4.getNotificationCenter().k(3, new Object[0]);
                    ij7Var4.getNotificationCenter().k(82, Long.valueOf(j11));
                    ij7Var4.i3(ij7Var4.X1(Long.valueOf(j11)), null, true);
                }
                ym1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                qu6 qu6Var = (qu6) this.e;
                long j12 = this.b;
                String str10 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (qu6Var.g != null) {
                    try {
                        new File(qu6Var.g).delete();
                    } catch (Exception e4) {
                        zf4.g(e4, true);
                    }
                }
                qu6Var.d = j12;
                qu6Var.g = str10;
                qu6Var.e = null;
                qu6Var.f = null;
                photoViewer.p5.b.setLoading(false);
                ul8 ul8Var = photoViewer.d;
                if (ul8Var != null) {
                    ul8Var.X(photoViewer.O4);
                }
                ak8 ak8Var = photoViewer.h1;
                if (ak8Var != null) {
                    ak8Var.setImage(bitmap);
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
                nga ngaVar = (nga) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final o76 o76Var = (o76) this.f;
                String str11 = "zip";
                String str12 = "txt";
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                ega egaVar = new ega(ngaVar);
                egaVar.b = arrayList8;
                egaVar.j = j14;
                egaVar.g = ngaVar.getMessagesController().j1(j14);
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
                            bm.f3(new Runnable() { // from class: sfa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    o76 o76Var2 = o76Var;
                                    switch (b5) {
                                        case 0:
                                            o76Var2.run(0L);
                                            break;
                                        case 1:
                                            o76Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, fi6.M0(2131748971, null), 0).show();
                                            o76Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String r = uf4.r(MediaController.x(uri));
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
                                            zf4.g(e, true);
                                        } catch (Exception e6) {
                                            e = e6;
                                            zf4.g(e, z2);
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
                                        zf4.g(e, z2);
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
                                zf4.g(e10, z2);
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
                                    egaVar.h += length;
                                    if (i9 != 0) {
                                        egaVar.f.add(p);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b5 = 2;
                                            bm.f3(new Runnable() { // from class: sfa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b52 = b5;
                                                    o76 o76Var2 = o76Var;
                                                    switch (b52) {
                                                        case 0:
                                                            o76Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            o76Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, fi6.M0(2131748971, null), 0).show();
                                                            o76Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        egaVar.a = p;
                                    }
                                    egaVar.c.add(p);
                                    hashMap.put(p, egaVar);
                                }
                            }
                            str = str11;
                            if (i9 == 0) {
                                final byte b6 = 1;
                                bm.f3(new Runnable() { // from class: sfa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        o76 o76Var2 = o76Var;
                                        switch (b52) {
                                            case 0:
                                                o76Var2.run(0L);
                                                break;
                                            case 1:
                                                o76Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, fi6.M0(2131748971, null), 0).show();
                                                o76Var2.run(0L);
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
                bm.f3(new qg7((Object) ngaVar, (Object) hashMap, j14, (Object) egaVar, (Object) o76Var, (byte) 15));
                return;
            case 15:
                nga ngaVar2 = (nga) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                ega egaVar2 = (ega) this.c;
                o76 o76Var2 = (o76) this.f;
                ngaVar2.y.putAll(hashMap2);
                ngaVar2.E.k(j15, egaVar2);
                ngaVar2.getFileLoader().i0(egaVar2.a, false, true, 0L, 67108864, true);
                ngaVar2.getNotificationCenter().k(ov7.x1, Long.valueOf(j15));
                o76Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th8) {
                    zf4.g(th8, true);
                    return;
                }
            case 16:
                p4b p4bVar = (p4b) this.d;
                u11 u11Var = (u11) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                u11Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        p4bVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        p4bVar.j().t(fi6.M0(2131743437, null), null).k(false);
                        return;
                    }
                }
                int i10 = p4bVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull Y1 = ij7.s1(i10).Y1(j16);
                    if (Y1 != null) {
                        int max = Math.max(0, Y1.stargifts_count - 1);
                        Y1.stargifts_count = max;
                        if (max <= 0) {
                            Y1.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull N0 = ij7.s1(i10).N0(-j16);
                    if (N0 != null) {
                        int max2 = Math.max(0, N0.stargifts_count - 1);
                        N0.stargifts_count = max2;
                        if (max2 <= 0) {
                            N0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = p4bVar.z2;
                int i11 = p4bVar.a;
                if (savedStarGift2 != null) {
                    a7b v = a7b.v(i11, false);
                    TL_stars.SavedStarGift savedStarGift3 = p4bVar.z2;
                    if (savedStarGift3 != null) {
                        r6b D = v.D(j16, false);
                        if (D != null) {
                            D.n(savedStarGift3);
                        }
                        q6b q6bVar = (q6b) v.K.get(j16);
                        if (q6bVar != null) {
                            ArrayList arrayList9 = q6bVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i12 = 0;
                            while (i12 < size2) {
                                Object obj = arrayList9.get(i12);
                                i12++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                r6b e11 = q6bVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e11 != null && e11.n(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    q6bVar.o(tL_starGiftCollection.collection_id);
                                }
                            }
                            r6b r6bVar3 = q6bVar.g;
                            if (r6bVar3 != null) {
                                r6bVar3.n(savedStarGift3);
                            }
                            if (z4) {
                                q6bVar.j();
                                ov7.f(q6bVar.a).k(ov7.K3, Long.valueOf(q6bVar.b), q6bVar);
                            }
                        }
                    }
                } else {
                    a7b.v(i11, false).M(j16);
                }
                p4bVar.dismiss();
                bm.f3(new dxa((byte) 1));
                return;
            case 17:
                a7b a7bVar = (a7b) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                xa7 xa7Var = (xa7) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i13 = a7bVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                ij7.s1(i13).k4(tL_messages_messages.users, false);
                ij7.s1(i13).d4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    xa7Var.k = tL_messages_messages.messages.get(0);
                    a7bVar.k0(xa7Var, j17, runnable, true);
                    return;
                }
            case 18:
                a7b a7bVar2 = (a7b) this.d;
                jmc jmcVar = (jmc) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (a7bVar2.e) {
                    a7bVar2.e(j18, tLObject9, tL_textWithEntities, jmcVar);
                    return;
                } else {
                    a7b.c("NO_BALANCE");
                    jmcVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str13 = (String) this.f;
                bm.g3(new nc6(profileActivity2, (byte) 29), 200L);
                m41 b0 = m41.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = fi6.M0(2131744669, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = bm.V2(fi6.G((int) j19, "StarsGiftCompletedChannelText", str13));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                y6b y6bVar = (y6b) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                ij7 ij7Var5 = (ij7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                y6bVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.b(new od7(ij7Var5, tLObject10, (byte) 7));
                    return;
                }
                if (tL_error3 != null) {
                    y6bVar.b.f((int) (-y6bVar.h), y6bVar.c(), y6bVar.g);
                    ov7.f(y6bVar.q.a).k(ov7.q1, Long.valueOf(xa7.B0(y6bVar.b.k)), Integer.valueOf(y6bVar.b.f1()), y6bVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = y6bVar.a.a;
                        gw1 gw1Var = y6bVar.c;
                        if (j21 >= 0) {
                            str4 = klc.l(gw1Var.getMessagesController().X1(Long.valueOf(y6bVar.a.a)));
                        } else {
                            TLRPC.Chat M02 = gw1Var.getMessagesController().M0(Long.valueOf(-y6bVar.a.a));
                            str4 = M02 == null ? "" : M02.title;
                        }
                        String str14 = str4;
                        Context parentActivity = y6bVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.I1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new v8b(parentActivity, y6bVar.c.getResourceProvider(), j20, 5, str14, new x6b(y6bVar, j20, b3), 0L).show();
                    }
                    y6bVar.q.Q(false);
                    y6bVar.q.L();
                    return;
                }
                return;
            case 21:
                x9b x9bVar = (x9b) this.d;
                long j22 = this.b;
                a7b a7bVar3 = (a7b) this.e;
                xa7 xa7Var2 = (xa7) this.c;
                gw1 gw1Var2 = (gw1) this.f;
                nf6 nf6Var = x9bVar.H1;
                long j23 = x9bVar.u1;
                if (nf6Var == null) {
                    y6b c0 = a7bVar3.c0(xa7Var2, gw1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        bm.f3(new hra((Object) x9bVar, (Object) c0, (byte) 24));
                        return;
                    }
                    return;
                }
                int intValue = nf6Var.a.f(Long.valueOf(j22)).intValue();
                x9bVar.G1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    x9bVar.dismiss();
                    return;
                } else {
                    bm.f3(new h9b(x9bVar, b2));
                    return;
                }
            case 22:
                afc afcVar = (afc) this.d;
                vec vecVar = (vec) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (afcVar) {
                    arrayList2 = vecVar.b;
                    arrayList3 = vecVar.c;
                }
                if (tLObject11 instanceof TLRPC.TL_messages_translatedRichMessage) {
                    ArrayList<TL_iv.RichMessage> arrayList10 = ((TLRPC.TL_messages_translatedRichMessage) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i14 = 0; i14 < min; i14++) {
                        ((lmc) arrayList3.get(i14)).a((Integer) arrayList2.get(i14), arrayList10.get(i14), vecVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            afcVar.L(j24, false);
                            ov7.e().k(ov7.U4, 1, fi6.M0(2131743504, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            ov7.e().k(ov7.U4, 1, fi6.M0(2131743505, null));
                        }
                    }
                    for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                        ((lmc) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), null, vecVar.d);
                    }
                }
                synchronized (afcVar) {
                    for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                        afcVar.y.remove(arrayList2.get(i16));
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
                kbd kbdVar = (kbd) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                kbdVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ qg7(tu0 tu0Var, de deVar, TLObject tLObject, long j, qmc qmcVar) {
        this.a = (byte) 1;
        this.d = tu0Var;
        this.e = deVar;
        this.f = tLObject;
        this.b = j;
        this.c = qmcVar;
    }

    public /* synthetic */ qg7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ qg7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ qg7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ qg7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
