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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ug7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ug7(c7b c7bVar, TLObject tLObject, mj7 mj7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = c7bVar;
        this.c = tLObject;
        this.d = mj7Var;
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
        jfc jfcVar = (jfc) this.d;
        dfc dfcVar = (dfc) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (jfcVar) {
            arrayList = dfcVar.b;
            arrayList2 = dfcVar.d;
            arrayList3 = dfcVar.c;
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
                gfc gfcVar = (gfc) pair.first;
                gfc gfcVar2 = (gfc) pair.second;
                gfc gfcVar3 = new gfc();
                if (gfcVar2 != null && (tL_textWithEntities5 = gfcVar2.a) != null) {
                    gfcVar3.a = tL_textWithEntities5;
                } else if (gfcVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    gfcVar3.a = zdc.H0(gfcVar.a, tL_textWithEntities);
                }
                if (gfcVar.b.size() != (gfcVar2 == null ? 0 : gfcVar2.b.size())) {
                    ArrayList arrayList6 = gfcVar.b;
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
                        gfcVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (gfcVar2 != null) {
                        gfcVar3.b = gfcVar2.b;
                    }
                }
                if (gfcVar2 != null && (tL_textWithEntities3 = gfcVar2.c) != null) {
                    gfcVar3.c = tL_textWithEntities3;
                } else if (gfcVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    gfcVar3.c = zdc.H0(gfcVar.c, tL_textWithEntities2);
                }
                arrayList5.add(gfcVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((umc) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (gfc) arrayList5.get(i13), dfcVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    jfcVar.L(j, false);
                    sv7.e().k(sv7.U4, 1, ii6.M0(2131743504, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    sv7.e().k(sv7.U4, 1, ii6.M0(2131743505, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((umc) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, dfcVar.e);
                    }
                    synchronized (jfcVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            jfcVar.y.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (jfcVar) {
            }
        }
        i = 0;
        synchronized (jfcVar) {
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
        v6b v6bVar;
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
                mj7 mj7Var = (mj7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                zmc zmcVar = (zmc) this.c;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.f;
                long j = this.b;
                mj7Var.k4(updates.users, false);
                mj7Var.d4(updates.chats, false);
                if (zmcVar != null) {
                    zmcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    dk.f(mj7Var.currentAccount, mj7Var.M0(Long.valueOf(j)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                tu0 tu0Var = (tu0) this.d;
                de deVar = (de) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                zmc zmcVar2 = (zmc) this.c;
                deVar.dismiss();
                if (tLObject instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
                    mj7.s1(tu0Var.a).k4(connectedstarrefbots.users, false);
                    for (int i3 = 0; i3 < connectedstarrefbots.connected_bots.size(); i3++) {
                        if (connectedstarrefbots.connected_bots.get(i3).bot_id == j2 && !connectedstarrefbots.connected_bots.get(i3).revoked) {
                            zmcVar2.a(connectedstarrefbots.connected_bots.get(i3));
                            return;
                        }
                    }
                }
                zmcVar2.a(null);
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
                am7 am7Var = (am7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str8 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = am7Var.b;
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
                                cg4.g(e, z);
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
                mj7.s1(en3Var2.a).k4(arrayList5, true);
                en3Var2.h.addAll(arrayList5);
                en3Var2.f = j6;
                en3Var2.g = str9;
                en3Var2.e = TextUtils.isEmpty(str9);
                en3Var2.d = true;
                dn3Var.run();
                return;
            case 7:
                q35 q35Var = (q35) this.d;
                v6b v6bVar2 = (v6b) this.e;
                long j7 = this.b;
                zmc zmcVar3 = (zmc) this.c;
                Context context = (Context) this.f;
                k31 k31Var = q35Var.a2;
                int i5 = 0;
                while (i5 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) bm.V2(i5 == 1 ? ii6.M0(2131749900, str5) : ii6.a0(str5, str5, 2131749896, q35Var.U1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i6 = 0;
                    while (i6 < v6bVar2.l.size() && hashSet.size() < i2) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) v6bVar2.l.get(i6);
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
                        spannableStringBuilder2.append((CharSequence) ii6.a0(null, null, 2131749894, si3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new bn(document2, k31Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            v6bVar2 = v6bVar2;
                        }
                        v6bVar = v6bVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) bm.G2(bm.l2(spannableStringBuilder2, new bh2(q35Var, zmcVar3, j7, (byte) 23)), true));
                    } else {
                        v6bVar = v6bVar2;
                        spannableStringBuilder.append((CharSequence) bm.G2(bm.l2(ii6.M0(2131749895, null), new jh1(context, (byte) 2)), true));
                    }
                    k31 k31Var2 = i5 == 0 ? k31Var : q35Var.b2;
                    k31Var2.setText(spannableStringBuilder);
                    k31Var2.setMaxWidth(vm5.a(k31Var2.getText(), k31Var2.getPaint()));
                    i5++;
                    v6bVar2 = v6bVar;
                    i2 = 3;
                    str5 = null;
                }
                return;
            case 8:
                de deVar2 = (de) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                rl7 rl7Var = (rl7) this.f;
                try {
                    deVar2.dismiss();
                } catch (Exception e3) {
                    cg4.g(e3, true);
                }
                if (tLObject4 != null) {
                    TL_phone.joinAsPeers joinaspeers = (TL_phone.joinAsPeers) tLObject4;
                    o26.y1 = joinaspeers.peers;
                    o26.A1 = j8;
                    o26.z1 = SystemClock.elapsedRealtime();
                    int i7 = k5Var.a;
                    o26.B1 = i7;
                    mj7.s1(i7).d4(joinaspeers.chats, false);
                    mj7.s1(k5Var.a).k4(joinaspeers.users, false);
                    rl7Var.n(joinaspeers.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                mj7 mj7Var2 = (mj7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                jj7 jj7Var = (jj7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    mj7Var2.v1.l(j9);
                    return;
                }
                mj7Var2.getClass();
                jj7Var.c = SystemClock.elapsedRealtime();
                jj7Var.d = false;
                jj7Var.a = arrayList6;
                jj7Var.b = num;
                mj7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                mj7 mj7Var3 = (mj7) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                long j10 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                TLRPC.TL_messages_getSavedReactionTags tL_messages_getSavedReactionTags = (TLRPC.TL_messages_getSavedReactionTags) this.f;
                if (tLObject5 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject5;
                    mj7Var3.U4.k(j10, tL_messages_savedReactionsTags);
                    mj7Var3.getNotificationCenter().k(sv7.k3, Long.valueOf(j10));
                    mj7Var3.I4(j10, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject5 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && tL_messages_getSavedReactionTags.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    mj7Var3.U4.k(j10, tL_messages_savedReactionsTags2);
                    mj7Var3.getNotificationCenter().k(sv7.k3, Long.valueOf(j10));
                    mj7Var3.I4(j10, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 11:
                mj7 mj7Var4 = (mj7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject6 = (TLObject) this.c;
                long j11 = this.b;
                ym1 ym1Var = (ym1) this.f;
                boolean z3 = tL_error == null && (tLObject6 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = mj7Var4.Z3.edit();
                    mj7Var4.e4(edit, j11, false);
                    edit.putBoolean("dialog_bar_archived" + j11, false);
                    edit.apply();
                    mj7Var4.getNotificationCenter().k(3, new Object[0]);
                    mj7Var4.getNotificationCenter().k(82, Long.valueOf(j11));
                    mj7Var4.i3(mj7Var4.X1(Long.valueOf(j11)), null, true);
                }
                ym1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                uu6 uu6Var = (uu6) this.e;
                long j12 = this.b;
                String str10 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (uu6Var.g != null) {
                    try {
                        new File(uu6Var.g).delete();
                    } catch (Exception e4) {
                        cg4.g(e4, true);
                    }
                }
                uu6Var.d = j12;
                uu6Var.g = str10;
                uu6Var.e = null;
                uu6Var.f = null;
                photoViewer.p5.b.setLoading(false);
                yl8 yl8Var = photoViewer.d;
                if (yl8Var != null) {
                    yl8Var.X(photoViewer.O4);
                }
                ek8 ek8Var = photoViewer.h1;
                if (ek8Var != null) {
                    ek8Var.setImage(bitmap);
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
                rga rgaVar = (rga) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final r76 r76Var = (r76) this.f;
                String str11 = "zip";
                String str12 = "txt";
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                iga igaVar = new iga(rgaVar);
                igaVar.b = arrayList8;
                igaVar.j = j14;
                igaVar.g = rgaVar.getMessagesController().j1(j14);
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
                            bm.f3(new Runnable() { // from class: wfa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    r76 r76Var2 = r76Var;
                                    switch (b5) {
                                        case 0:
                                            r76Var2.run(0L);
                                            break;
                                        case 1:
                                            r76Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, ii6.M0(2131748971, null), 0).show();
                                            r76Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String r = xf4.r(MediaController.x(uri));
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
                                            cg4.g(e, true);
                                        } catch (Exception e6) {
                                            e = e6;
                                            cg4.g(e, z2);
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
                                        cg4.g(e, z2);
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
                                cg4.g(e10, z2);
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
                                    igaVar.h += length;
                                    if (i9 != 0) {
                                        igaVar.f.add(p);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b5 = 2;
                                            bm.f3(new Runnable() { // from class: wfa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b52 = b5;
                                                    r76 r76Var2 = r76Var;
                                                    switch (b52) {
                                                        case 0:
                                                            r76Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            r76Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, ii6.M0(2131748971, null), 0).show();
                                                            r76Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        igaVar.a = p;
                                    }
                                    igaVar.c.add(p);
                                    hashMap.put(p, igaVar);
                                }
                            }
                            str = str11;
                            if (i9 == 0) {
                                final byte b6 = 1;
                                bm.f3(new Runnable() { // from class: wfa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        r76 r76Var2 = r76Var;
                                        switch (b52) {
                                            case 0:
                                                r76Var2.run(0L);
                                                break;
                                            case 1:
                                                r76Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, ii6.M0(2131748971, null), 0).show();
                                                r76Var2.run(0L);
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
                bm.f3(new ug7((Object) rgaVar, (Object) hashMap, j14, (Object) igaVar, (Object) r76Var, (byte) 15));
                return;
            case 15:
                rga rgaVar2 = (rga) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                iga igaVar2 = (iga) this.c;
                r76 r76Var2 = (r76) this.f;
                rgaVar2.y.putAll(hashMap2);
                rgaVar2.E.k(j15, igaVar2);
                rgaVar2.getFileLoader().i0(igaVar2.a, false, true, 0L, 67108864, true);
                rgaVar2.getNotificationCenter().k(sv7.x1, Long.valueOf(j15));
                r76Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th8) {
                    cg4.g(th8, true);
                    return;
                }
            case 16:
                t4b t4bVar = (t4b) this.d;
                u11 u11Var = (u11) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                u11Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        t4bVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        t4bVar.j().t(ii6.M0(2131743437, null), null).k(false);
                        return;
                    }
                }
                int i10 = t4bVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull Y1 = mj7.s1(i10).Y1(j16);
                    if (Y1 != null) {
                        int max = Math.max(0, Y1.stargifts_count - 1);
                        Y1.stargifts_count = max;
                        if (max <= 0) {
                            Y1.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull N0 = mj7.s1(i10).N0(-j16);
                    if (N0 != null) {
                        int max2 = Math.max(0, N0.stargifts_count - 1);
                        N0.stargifts_count = max2;
                        if (max2 <= 0) {
                            N0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = t4bVar.z2;
                int i11 = t4bVar.a;
                if (savedStarGift2 != null) {
                    e7b v = e7b.v(i11, false);
                    TL_stars.SavedStarGift savedStarGift3 = t4bVar.z2;
                    if (savedStarGift3 != null) {
                        v6b D = v.D(j16, false);
                        if (D != null) {
                            D.n(savedStarGift3);
                        }
                        u6b u6bVar = (u6b) v.K.get(j16);
                        if (u6bVar != null) {
                            ArrayList arrayList9 = u6bVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i12 = 0;
                            while (i12 < size2) {
                                Object obj = arrayList9.get(i12);
                                i12++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                v6b e11 = u6bVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e11 != null && e11.n(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    u6bVar.o(tL_starGiftCollection.collection_id);
                                }
                            }
                            v6b v6bVar3 = u6bVar.g;
                            if (v6bVar3 != null) {
                                v6bVar3.n(savedStarGift3);
                            }
                            if (z4) {
                                u6bVar.j();
                                sv7.f(u6bVar.a).k(sv7.K3, Long.valueOf(u6bVar.b), u6bVar);
                            }
                        }
                    }
                } else {
                    e7b.v(i11, false).M(j16);
                }
                t4bVar.dismiss();
                bm.f3(new hxa((byte) 1));
                return;
            case 17:
                e7b e7bVar = (e7b) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                bb7 bb7Var = (bb7) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i13 = e7bVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                mj7.s1(i13).k4(tL_messages_messages.users, false);
                mj7.s1(i13).d4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    bb7Var.k = tL_messages_messages.messages.get(0);
                    e7bVar.k0(bb7Var, j17, runnable, true);
                    return;
                }
            case 18:
                e7b e7bVar2 = (e7b) this.d;
                smc smcVar = (smc) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (e7bVar2.e) {
                    e7bVar2.e(j18, tLObject9, tL_textWithEntities, smcVar);
                    return;
                } else {
                    e7b.c("NO_BALANCE");
                    smcVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str13 = (String) this.f;
                bm.g3(new qc6(profileActivity2, (byte) 29), 200L);
                m41 b0 = m41.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = ii6.M0(2131744669, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = bm.V2(ii6.G((int) j19, "StarsGiftCompletedChannelText", str13));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                c7b c7bVar = (c7b) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                mj7 mj7Var5 = (mj7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                c7bVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.b(new sd7(mj7Var5, tLObject10, (byte) 7));
                    return;
                }
                if (tL_error3 != null) {
                    c7bVar.b.f((int) (-c7bVar.h), c7bVar.c(), c7bVar.g);
                    sv7.f(c7bVar.q.a).k(sv7.q1, Long.valueOf(bb7.B0(c7bVar.b.k)), Integer.valueOf(c7bVar.b.f1()), c7bVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = c7bVar.a.a;
                        gw1 gw1Var = c7bVar.c;
                        if (j21 >= 0) {
                            str4 = tlc.l(gw1Var.getMessagesController().X1(Long.valueOf(c7bVar.a.a)));
                        } else {
                            TLRPC.Chat M02 = gw1Var.getMessagesController().M0(Long.valueOf(-c7bVar.a.a));
                            str4 = M02 == null ? "" : M02.title;
                        }
                        String str14 = str4;
                        Context parentActivity = c7bVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.I1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new z8b(parentActivity, c7bVar.c.getResourceProvider(), j20, 5, str14, new b7b(c7bVar, j20, b3), 0L).show();
                    }
                    c7bVar.q.Q(false);
                    c7bVar.q.L();
                    return;
                }
                return;
            case 21:
                bab babVar = (bab) this.d;
                long j22 = this.b;
                e7b e7bVar3 = (e7b) this.e;
                bb7 bb7Var2 = (bb7) this.c;
                gw1 gw1Var2 = (gw1) this.f;
                qf6 qf6Var = babVar.H1;
                long j23 = babVar.u1;
                if (qf6Var == null) {
                    c7b c0 = e7bVar3.c0(bb7Var2, gw1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        bm.f3(new bra((Object) babVar, (Object) c0, (byte) 25));
                        return;
                    }
                    return;
                }
                int intValue = qf6Var.a.f(Long.valueOf(j22)).intValue();
                babVar.G1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    babVar.dismiss();
                    return;
                } else {
                    bm.f3(new l9b(babVar, b2));
                    return;
                }
            case 22:
                jfc jfcVar = (jfc) this.d;
                efc efcVar = (efc) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (jfcVar) {
                    arrayList2 = efcVar.b;
                    arrayList3 = efcVar.c;
                }
                if (tLObject11 instanceof TLRPC.TL_messages_translatedRichMessage) {
                    ArrayList<TL_iv.RichMessage> arrayList10 = ((TLRPC.TL_messages_translatedRichMessage) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i14 = 0; i14 < min; i14++) {
                        ((umc) arrayList3.get(i14)).a((Integer) arrayList2.get(i14), arrayList10.get(i14), efcVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            jfcVar.L(j24, false);
                            sv7.e().k(sv7.U4, 1, ii6.M0(2131743504, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            sv7.e().k(sv7.U4, 1, ii6.M0(2131743505, null));
                        }
                    }
                    for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                        ((umc) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), null, efcVar.d);
                    }
                }
                synchronized (jfcVar) {
                    for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                        jfcVar.y.remove(arrayList2.get(i16));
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
                vbd vbdVar = (vbd) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                vbdVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ ug7(tu0 tu0Var, de deVar, TLObject tLObject, long j, zmc zmcVar) {
        this.a = (byte) 1;
        this.d = tu0Var;
        this.e = deVar;
        this.f = tLObject;
        this.b = j;
        this.c = zmcVar;
    }

    public /* synthetic */ ug7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ug7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ug7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ ug7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
