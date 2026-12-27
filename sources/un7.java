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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class un7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ un7(qgb qgbVar, TLObject tLObject, kq7 kq7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = qgbVar;
        this.c = tLObject;
        this.d = kq7Var;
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
        l9e l9eVar = (l9e) this.d;
        f9e f9eVar = (f9e) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (l9eVar) {
            arrayList = f9eVar.b;
            arrayList2 = f9eVar.d;
            arrayList3 = f9eVar.c;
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
                i9e i9eVar = (i9e) pair.first;
                i9e i9eVar2 = (i9e) pair.second;
                i9e i9eVar3 = new i9e();
                if (i9eVar2 != null && (tL_textWithEntities5 = i9eVar2.a) != null) {
                    i9eVar3.a = tL_textWithEntities5;
                } else if (i9eVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    i9eVar3.a = a8e.I0(i9eVar.a, tL_textWithEntities);
                }
                if (i9eVar.b.size() != (i9eVar2 == null ? 0 : i9eVar2.b.size())) {
                    ArrayList arrayList6 = i9eVar.b;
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
                        i9eVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (i9eVar2 != null) {
                        i9eVar3.b = i9eVar2.b;
                    }
                }
                if (i9eVar2 != null && (tL_textWithEntities3 = i9eVar2.c) != null) {
                    i9eVar3.c = tL_textWithEntities3;
                } else if (i9eVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    i9eVar3.c = a8e.I0(i9eVar.c, tL_textWithEntities2);
                }
                arrayList5.add(i9eVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((lhe) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (i9e) arrayList5.get(i13), f9eVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    l9eVar.M(j, false);
                    e38.e().k(e38.Y4, 1, qo6.M0(2131743395, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    e38.e().k(e38.Y4, 1, qo6.M0(2131743396, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((lhe) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, f9eVar.e);
                    }
                    synchronized (l9eVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            l9eVar.H.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (l9eVar) {
            }
        }
        i = 0;
        synchronized (l9eVar) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:193|(6:194|195|196|197|(1:(2:283|284)(3:199|(3:280|281|282)(5:201|202|(1:204)|205|(4:210|211|212|(4:213|214|215|(4:217|218|219|221)(2:271|272)))(2:207|208))|209))|273)|(3:274|275|276)|233|234) */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03a9, code lost:
    
        if (r2.collection_id.contains(java.lang.Integer.valueOf(r10.collection_id)) != false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0586, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0587, code lost:
    
        mk4.g(r0, r5);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x09f6  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z;
        byte b;
        jgb jgbVar;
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
                kq7 kq7Var = (kq7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                qhe qheVar = (qhe) this.c;
                kmc kmcVar = (kmc) this.f;
                long j = this.b;
                kq7Var.q4(updates.users, false);
                kq7Var.j4(updates.chats, false);
                if (qheVar != null) {
                    qheVar.a(kmcVar);
                    return;
                } else {
                    dl.f(kq7Var.currentAccount, kq7Var.O0(Long.valueOf(j)), kmcVar);
                    return;
                }
            case 1:
                bw0 bw0Var = (bw0) this.d;
                df dfVar = (df) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                qhe qheVar2 = (qhe) this.c;
                dfVar.dismiss();
                if (tLObject instanceof boc) {
                    boc bocVar = (boc) tLObject;
                    kq7.w1(bw0Var.a).q4(bocVar.users, false);
                    for (int i4 = 0; i4 < bocVar.connected_bots.size(); i4++) {
                        if (bocVar.connected_bots.get(i4).bot_id == j2 && !bocVar.connected_bots.get(i4).revoked) {
                            qheVar2.a(bocVar.connected_bots.get(i4));
                            return;
                        }
                    }
                }
                qheVar2.a(null);
                return;
            case 2:
                hk2 hk2Var = (hk2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                uh2 uh2Var = new uh2(j3, hk2Var.Q, null, hk2Var.H, tL_chatBannedRights, str4, 1, true, false, null);
                uh2Var.b1 = new sj2(hk2Var, tLObject2);
                hk2Var.presentFragment(uh2Var);
                return;
            case 3:
                hk2 hk2Var2 = (hk2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                uh2 uh2Var2 = new uh2(j4, hk2Var2.Q, tL_chatAdminRights, null, null, str5, 0, true, false, null);
                uh2Var2.b1 = new tj2(hk2Var2, tLObject3);
                hk2Var2.presentFragment(uh2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                qq3 qq3Var = (qq3) this.d;
                at7 at7Var = (at7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = at7Var.b;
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
                                mk4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                an.h3(new pq3(qq3Var, b));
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
                an.h3(new pq3(qq3Var, b));
                return;
            case 6:
                qq3 qq3Var2 = (qq3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                pq3 pq3Var = (pq3) this.f;
                kq7.w1(qq3Var2.a).q4(arrayList5, true);
                qq3Var2.h.addAll(arrayList5);
                qq3Var2.f = j6;
                qq3Var2.g = str7;
                qq3Var2.e = TextUtils.isEmpty(str7);
                qq3Var2.d = true;
                pq3Var.run();
                return;
            case 7:
                x85 x85Var = (x85) this.d;
                jgb jgbVar2 = (jgb) this.e;
                long j7 = this.b;
                qhe qheVar3 = (qhe) this.c;
                Context context = (Context) this.f;
                w41 w41Var = x85Var.d2;
                int i6 = 0;
                while (i6 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) an.X2(i6 == 1 ? qo6.M0(2131749829, str3) : qo6.a0(str3, str3, 2131749825, x85Var.X1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i7 = 0;
                    while (i7 < jgbVar2.l.size() && hashSet.size() < i3) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) jgbVar2.l.get(i7);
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
                        spannableStringBuilder2.append((CharSequence) qo6.a0(null, null, 2131749823, dm3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new ao(document2, w41Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            jgbVar2 = jgbVar2;
                        }
                        jgbVar = jgbVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) an.I2(an.m2(spannableStringBuilder2, new zi2(x85Var, qheVar3, j7, (byte) 25)), true));
                    } else {
                        jgbVar = jgbVar2;
                        spannableStringBuilder.append((CharSequence) an.I2(an.m2(qo6.M0(2131749824, null), new cj1(context, (byte) 2)), true));
                    }
                    w41 w41Var2 = i6 == 0 ? w41Var : x85Var.e2;
                    w41Var2.setText(spannableStringBuilder);
                    w41Var2.setMaxWidth(ns5.a(w41Var2.getText(), w41Var2.getPaint()));
                    i6++;
                    jgbVar2 = jgbVar;
                    i3 = 3;
                    str3 = null;
                }
                return;
            case 8:
                df dfVar2 = (df) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                rs7 rs7Var = (rs7) this.f;
                try {
                    dfVar2.dismiss();
                } catch (Exception e3) {
                    mk4.g(e3, true);
                }
                if (tLObject4 != null) {
                    jpc jpcVar = (jpc) tLObject4;
                    v86.B1 = jpcVar.peers;
                    v86.D1 = j8;
                    v86.C1 = SystemClock.elapsedRealtime();
                    int i8 = k5Var.a;
                    v86.E1 = i8;
                    kq7.w1(i8).j4(jpcVar.chats, false);
                    kq7.w1(k5Var.a).q4(jpcVar.users, false);
                    rs7Var.p(jpcVar.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                kq7 kq7Var2 = (kq7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                hq7 hq7Var = (hq7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    kq7Var2.y1.l(j9);
                    return;
                }
                kq7Var2.getClass();
                hq7Var.c = SystemClock.elapsedRealtime();
                hq7Var.d = false;
                hq7Var.a = arrayList6;
                hq7Var.b = num;
                kq7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                kq7 kq7Var3 = (kq7) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                long j10 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                b8d b8dVar = (b8d) this.f;
                if (tLObject5 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject5;
                    kq7Var3.Y4.k(j10, tL_messages_savedReactionsTags);
                    kq7Var3.getNotificationCenter().k(e38.n3, Long.valueOf(j10));
                    kq7Var3.O4(j10, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject5 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && b8dVar.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    kq7Var3.Y4.k(j10, tL_messages_savedReactionsTags2);
                    kq7Var3.getNotificationCenter().k(e38.n3, Long.valueOf(j10));
                    kq7Var3.O4(j10, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 11:
                kq7 kq7Var4 = (kq7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject6 = (TLObject) this.c;
                long j11 = this.b;
                lo1 lo1Var = (lo1) this.f;
                boolean z3 = tL_error == null && (tLObject6 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = kq7Var4.c4.edit();
                    kq7Var4.k4(edit, j11, false);
                    edit.putBoolean("dialog_bar_archived" + j11, false);
                    edit.apply();
                    kq7Var4.getNotificationCenter().k(3, new Object[0]);
                    kq7Var4.getNotificationCenter().k(82, Long.valueOf(j11));
                    kq7Var4.n3(kq7Var4.b2(Long.valueOf(j11)), null, true);
                }
                lo1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                t17 t17Var = (t17) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (t17Var.g != null) {
                    try {
                        new File(t17Var.g).delete();
                    } catch (Exception e4) {
                        mk4.g(e4, true);
                    }
                }
                t17Var.d = j12;
                t17Var.g = str8;
                t17Var.e = null;
                t17Var.f = null;
                photoViewer.s5.b.setLoading(false);
                yt8 yt8Var = photoViewer.d;
                if (yt8Var != null) {
                    yt8Var.X(photoViewer.R4);
                }
                fs8 fs8Var = photoViewer.k1;
                if (fs8Var != null) {
                    fs8Var.setImage(bitmap);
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
                an.r(profileActivity.M5);
                for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                    ((TL_stories.StoryItem) arrayList7.get(i9)).pinned = zArr2[i9];
                }
                profileActivity.getMessagesController().S1().q0(j13, arrayList7, false);
                return;
            case 14:
                wpa wpaVar = (wpa) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final ae6 ae6Var = (ae6) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                npa npaVar = new npa(wpaVar);
                npaVar.b = arrayList8;
                npaVar.j = j14;
                npaVar.g = wpaVar.getMessagesController().n1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i10 = 0;
                String str9 = "zip";
                while (i10 < size + 1) {
                    Uri uri2 = i10 == 0 ? uri : (Uri) arrayList8.get(i10 - 1);
                    if (uri2 == null || an.K1(uri2, b3)) {
                        arrayList = arrayList8;
                        i2 = i10;
                        str = str9;
                        if (i2 == 0) {
                            final byte b4 = 0;
                            an.h3(new Runnable() { // from class: bpa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    ae6 ae6Var2 = ae6Var;
                                    switch (b5) {
                                        case 0:
                                            ae6Var2.run(0L);
                                            break;
                                        case 1:
                                            ae6Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, qo6.M0(2131748892, null), 0).show();
                                            ae6Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String s = hk4.s(MediaController.w(uri));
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
                                    mk4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    mk4.g(e, z2);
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
                                mk4.g(e, z2);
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
                                    npaVar.h += length;
                                    if (i2 != 0) {
                                        npaVar.f.add(o);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b5 = 2;
                                            an.h3(new Runnable() { // from class: bpa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b52 = b5;
                                                    ae6 ae6Var2 = ae6Var;
                                                    switch (b52) {
                                                        case 0:
                                                            ae6Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            ae6Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, qo6.M0(2131748892, null), 0).show();
                                                            ae6Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        npaVar.a = o;
                                    }
                                    npaVar.c.add(o);
                                    hashMap.put(o, npaVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b6 = 1;
                                an.h3(new Runnable() { // from class: bpa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        ae6 ae6Var2 = ae6Var;
                                        switch (b52) {
                                            case 0:
                                                ae6Var2.run(0L);
                                                break;
                                            case 1:
                                                ae6Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, qo6.M0(2131748892, null), 0).show();
                                                ae6Var2.run(0L);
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
                an.h3(new un7((Object) wpaVar, (Object) hashMap, j14, (Object) npaVar, (Object) ae6Var, (byte) 15));
                return;
            case 15:
                wpa wpaVar2 = (wpa) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                npa npaVar2 = (npa) this.c;
                ae6 ae6Var2 = (ae6) this.f;
                wpaVar2.y.putAll(hashMap2);
                wpaVar2.H.k(j15, npaVar2);
                wpaVar2.getFileLoader().j0(npaVar2.a, false, true, 0L, 67108864, true);
                wpaVar2.getNotificationCenter().k(e38.x1, Long.valueOf(j15));
                ae6Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    mk4.g(th9, true);
                    return;
                }
            case 16:
                geb gebVar = (geb) this.d;
                f31 f31Var = (f31) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                f31Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        gebVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        gebVar.j().t(qo6.M0(2131743328, null), null).k(false);
                        return;
                    }
                }
                int i11 = gebVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull c2 = kq7.w1(i11).c2(j16);
                    if (c2 != null) {
                        int max = Math.max(0, c2.stargifts_count - 1);
                        c2.stargifts_count = max;
                        if (max <= 0) {
                            c2.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull P0 = kq7.w1(i11).P0(-j16);
                    if (P0 != null) {
                        int max2 = Math.max(0, P0.stargifts_count - 1);
                        P0.stargifts_count = max2;
                        if (max2 <= 0) {
                            P0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = gebVar.C2;
                int i12 = gebVar.a;
                if (savedStarGift2 != null) {
                    sgb v = sgb.v(i12, false);
                    TL_stars.SavedStarGift savedStarGift3 = gebVar.C2;
                    if (savedStarGift3 != null) {
                        jgb D = v.D(j16, false);
                        if (D != null) {
                            D.n(savedStarGift3);
                        }
                        igb igbVar = (igb) v.K.get(j16);
                        if (igbVar != null) {
                            ArrayList arrayList9 = igbVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj = arrayList9.get(i13);
                                i13++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                jgb e10 = igbVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e10 != null && e10.n(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    igbVar.o(tL_starGiftCollection.collection_id);
                                }
                            }
                            jgb jgbVar3 = igbVar.g;
                            if (jgbVar3 != null) {
                                jgbVar3.n(savedStarGift3);
                            }
                            if (z4) {
                                igbVar.j();
                                e38.f(igbVar.a).k(e38.N3, Long.valueOf(igbVar.b), igbVar);
                            }
                        }
                    }
                } else {
                    sgb.v(i12, false).M(j16);
                }
                gebVar.dismiss();
                an.h3(new w07((byte) 29));
                return;
            case 17:
                sgb sgbVar = (sgb) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                vh7 vh7Var = (vh7) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i14 = sgbVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                kq7.w1(i14).q4(tL_messages_messages.users, false);
                kq7.w1(i14).j4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    vh7Var.k = tL_messages_messages.messages.get(0);
                    sgbVar.k0(vh7Var, j17, runnable, true);
                    return;
                }
            case 18:
                sgb sgbVar2 = (sgb) this.d;
                jhe jheVar = (jhe) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (sgbVar2.e) {
                    sgbVar2.e(j18, tLObject9, tL_textWithEntities, jheVar);
                    return;
                } else {
                    sgb.c("NO_BALANCE");
                    jheVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                an.i3(new vfb(profileActivity2, b3), 200L);
                x51 b0 = x51.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = qo6.M0(2131744562, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = an.X2(qo6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                qgb qgbVar = (qgb) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                kq7 kq7Var5 = (kq7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                qgbVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.b(new dl7(kq7Var5, tLObject10, (byte) 8));
                    return;
                }
                if (tL_error3 != null) {
                    qgbVar.b.f((int) (-qgbVar.h), qgbVar.c(), qgbVar.g);
                    e38.f(qgbVar.q.a).k(e38.q1, Long.valueOf(vh7.E0(qgbVar.b.k)), Integer.valueOf(qgbVar.b.i1()), qgbVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = qgbVar.a.a;
                        rx1 rx1Var = qgbVar.c;
                        if (j21 >= 0) {
                            str2 = zfe.l(rx1Var.getMessagesController().b2(Long.valueOf(qgbVar.a.a)));
                        } else {
                            TLRPC.Chat O0 = rx1Var.getMessagesController().O0(Long.valueOf(-qgbVar.a.a));
                            str2 = O0 == null ? "" : O0.title;
                        }
                        String str12 = str2;
                        Context parentActivity = qgbVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.N1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new lib(parentActivity, qgbVar.c.getResourceProvider(), j20, 5, str12, new pgb(qgbVar, j20, b2), 0L).show();
                    }
                    qgbVar.q.Q(false);
                    qgbVar.q.L();
                    return;
                }
                return;
            case 21:
                njb njbVar = (njb) this.d;
                long j22 = this.b;
                sgb sgbVar3 = (sgb) this.e;
                vh7 vh7Var2 = (vh7) this.c;
                rx1 rx1Var2 = (rx1) this.f;
                zl6 zl6Var = njbVar.K1;
                long j23 = njbVar.x1;
                if (zl6Var == null) {
                    qgb c0 = sgbVar3.c0(vh7Var2, rx1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        an.h3(new jbb((Object) njbVar, (Object) c0, (byte) 17));
                        return;
                    }
                    return;
                }
                int intValue = zl6Var.a.f(Long.valueOf(j22)).intValue();
                njbVar.J1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    njbVar.dismiss();
                    return;
                } else {
                    an.h3(new xib(njbVar, b3));
                    return;
                }
            case 22:
                l9e l9eVar = (l9e) this.d;
                g9e g9eVar = (g9e) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (l9eVar) {
                    arrayList2 = g9eVar.b;
                    arrayList3 = g9eVar.c;
                }
                if (tLObject11 instanceof snc) {
                    ArrayList<r7c> arrayList10 = ((snc) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i15 = 0; i15 < min; i15++) {
                        ((lhe) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), arrayList10.get(i15), g9eVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            l9eVar.M(j24, false);
                            e38.e().k(e38.Y4, 1, qo6.M0(2131743395, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            e38.e().k(e38.Y4, 1, qo6.M0(2131743396, null));
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        ((lhe) arrayList3.get(i16)).a((Integer) arrayList2.get(i16), null, g9eVar.d);
                    }
                }
                synchronized (l9eVar) {
                    for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                        l9eVar.H.remove(arrayList2.get(i17));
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
                b8f b8fVar = (b8f) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                b8fVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ un7(bw0 bw0Var, df dfVar, TLObject tLObject, long j, qhe qheVar) {
        this.a = (byte) 1;
        this.d = bw0Var;
        this.e = dfVar;
        this.f = tLObject;
        this.b = j;
        this.c = qheVar;
    }

    public /* synthetic */ un7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ un7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ un7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ un7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
