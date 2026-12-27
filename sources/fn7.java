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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fn7(rfb rfbVar, TLObject tLObject, wp7 wp7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = rfbVar;
        this.c = tLObject;
        this.d = wp7Var;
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
        z7e z7eVar = (z7e) this.d;
        t7e t7eVar = (t7e) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (z7eVar) {
            arrayList = t7eVar.b;
            arrayList2 = t7eVar.d;
            arrayList3 = t7eVar.c;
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
                w7e w7eVar = (w7e) pair.first;
                w7e w7eVar2 = (w7e) pair.second;
                w7e w7eVar3 = new w7e();
                if (w7eVar2 != null && (tL_textWithEntities5 = w7eVar2.a) != null) {
                    w7eVar3.a = tL_textWithEntities5;
                } else if (w7eVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    w7eVar3.a = o6e.I0(w7eVar.a, tL_textWithEntities);
                }
                if (w7eVar.b.size() != (w7eVar2 == null ? 0 : w7eVar2.b.size())) {
                    ArrayList arrayList6 = w7eVar.b;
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
                        w7eVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (w7eVar2 != null) {
                        w7eVar3.b = w7eVar2.b;
                    }
                }
                if (w7eVar2 != null && (tL_textWithEntities3 = w7eVar2.c) != null) {
                    w7eVar3.c = tL_textWithEntities3;
                } else if (w7eVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    w7eVar3.c = o6e.I0(w7eVar.c, tL_textWithEntities2);
                }
                arrayList5.add(w7eVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((zfe) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (w7e) arrayList5.get(i13), t7eVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    z7eVar.M(j, false);
                    q28.e().k(q28.Y4, 1, oo6.M0(2131743395, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    q28.e().k(q28.Y4, 1, oo6.M0(2131743396, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((zfe) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, t7eVar.e);
                    }
                    synchronized (z7eVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            z7eVar.H.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (z7eVar) {
            }
        }
        i = 0;
        synchronized (z7eVar) {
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
    
        lk4.g(r0, r5);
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
        kfb kfbVar;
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
                wp7 wp7Var = (wp7) this.d;
                TLRPC.Updates updates = (TLRPC.Updates) this.e;
                ege egeVar = (ege) this.c;
                clc clcVar = (clc) this.f;
                long j = this.b;
                wp7Var.q4(updates.users, false);
                wp7Var.j4(updates.chats, false);
                if (egeVar != null) {
                    egeVar.a(clcVar);
                    return;
                } else {
                    dl.f(wp7Var.currentAccount, wp7Var.O0(Long.valueOf(j)), clcVar);
                    return;
                }
            case 1:
                bw0 bw0Var = (bw0) this.d;
                df dfVar = (df) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                ege egeVar2 = (ege) this.c;
                dfVar.dismiss();
                if (tLObject instanceof tmc) {
                    tmc tmcVar = (tmc) tLObject;
                    wp7.w1(bw0Var.a).q4(tmcVar.users, false);
                    for (int i4 = 0; i4 < tmcVar.connected_bots.size(); i4++) {
                        if (tmcVar.connected_bots.get(i4).bot_id == j2 && !tmcVar.connected_bots.get(i4).revoked) {
                            egeVar2.a(tmcVar.connected_bots.get(i4));
                            return;
                        }
                    }
                }
                egeVar2.a(null);
                return;
            case 2:
                gk2 gk2Var = (gk2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                th2 th2Var = new th2(j3, gk2Var.Q, null, gk2Var.H, tL_chatBannedRights, str4, 1, true, false, null);
                th2Var.b1 = new rj2(gk2Var, tLObject2);
                gk2Var.presentFragment(th2Var);
                return;
            case 3:
                gk2 gk2Var2 = (gk2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                th2 th2Var2 = new th2(j4, gk2Var2.Q, tL_chatAdminRights, null, null, str5, 0, true, false, null);
                th2Var2.b1 = new sj2(gk2Var2, tLObject3);
                gk2Var2.presentFragment(th2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                pq3 pq3Var = (pq3) this.d;
                ms7 ms7Var = (ms7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = ms7Var.b;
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
                                lk4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                an.h3(new oq3(pq3Var, b));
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
                an.h3(new oq3(pq3Var, b));
                return;
            case 6:
                pq3 pq3Var2 = (pq3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                oq3 oq3Var = (oq3) this.f;
                wp7.w1(pq3Var2.a).q4(arrayList5, true);
                pq3Var2.h.addAll(arrayList5);
                pq3Var2.f = j6;
                pq3Var2.g = str7;
                pq3Var2.e = TextUtils.isEmpty(str7);
                pq3Var2.d = true;
                oq3Var.run();
                return;
            case 7:
                w85 w85Var = (w85) this.d;
                kfb kfbVar2 = (kfb) this.e;
                long j7 = this.b;
                ege egeVar3 = (ege) this.c;
                Context context = (Context) this.f;
                v41 v41Var = w85Var.d2;
                int i6 = 0;
                while (i6 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) an.X2(i6 == 1 ? oo6.M0(2131749829, str3) : oo6.a0(str3, str3, 2131749825, w85Var.X1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i7 = 0;
                    while (i7 < kfbVar2.l.size() && hashSet.size() < i3) {
                        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) kfbVar2.l.get(i7);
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
                        spannableStringBuilder2.append((CharSequence) oo6.a0(null, null, 2131749823, cm3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new ao(document2, v41Var.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            kfbVar2 = kfbVar2;
                        }
                        kfbVar = kfbVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) an.I2(an.m2(spannableStringBuilder2, new yi2(w85Var, egeVar3, j7, (byte) 25)), true));
                    } else {
                        kfbVar = kfbVar2;
                        spannableStringBuilder.append((CharSequence) an.I2(an.m2(oo6.M0(2131749824, null), new bj1(context, (byte) 2)), true));
                    }
                    v41 v41Var2 = i6 == 0 ? v41Var : w85Var.e2;
                    v41Var2.setText(spannableStringBuilder);
                    v41Var2.setMaxWidth(ls5.a(v41Var2.getText(), v41Var2.getPaint()));
                    i6++;
                    kfbVar2 = kfbVar;
                    i3 = 3;
                    str3 = null;
                }
                return;
            case 8:
                df dfVar2 = (df) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                k5 k5Var = (k5) this.c;
                ds7 ds7Var = (ds7) this.f;
                try {
                    dfVar2.dismiss();
                } catch (Exception e3) {
                    lk4.g(e3, true);
                }
                if (tLObject4 != null) {
                    boc bocVar = (boc) tLObject4;
                    t86.B1 = bocVar.peers;
                    t86.D1 = j8;
                    t86.C1 = SystemClock.elapsedRealtime();
                    int i8 = k5Var.a;
                    t86.E1 = i8;
                    wp7.w1(i8).j4(bocVar.chats, false);
                    wp7.w1(k5Var.a).q4(bocVar.users, false);
                    ds7Var.p(bocVar.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                wp7 wp7Var2 = (wp7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                tp7 tp7Var = (tp7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    wp7Var2.y1.l(j9);
                    return;
                }
                wp7Var2.getClass();
                tp7Var.c = SystemClock.elapsedRealtime();
                tp7Var.d = false;
                tp7Var.a = arrayList6;
                tp7Var.b = num;
                wp7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                wp7 wp7Var3 = (wp7) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                long j10 = this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.c;
                r6d r6dVar = (r6d) this.f;
                if (tLObject5 instanceof TLRPC.TL_messages_savedReactionsTags) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) tLObject5;
                    wp7Var3.Y4.k(j10, tL_messages_savedReactionsTags);
                    wp7Var3.getNotificationCenter().k(q28.n3, Long.valueOf(j10));
                    wp7Var3.O4(j10, tL_messages_savedReactionsTags);
                    return;
                }
                if ((tLObject5 instanceof TLRPC.TL_messages_savedReactionsTagsNotModified) && messages_savedreactiontags == null && r6dVar.hash == 0) {
                    TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags2 = new TLRPC.TL_messages_savedReactionsTags();
                    wp7Var3.Y4.k(j10, tL_messages_savedReactionsTags2);
                    wp7Var3.getNotificationCenter().k(q28.n3, Long.valueOf(j10));
                    wp7Var3.O4(j10, tL_messages_savedReactionsTags2);
                    return;
                }
                return;
            case 11:
                wp7 wp7Var4 = (wp7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject6 = (TLObject) this.c;
                long j11 = this.b;
                ko1 ko1Var = (ko1) this.f;
                boolean z3 = tL_error == null && (tLObject6 instanceof TLRPC.Bool);
                if (z3) {
                    SharedPreferences.Editor edit = wp7Var4.c4.edit();
                    wp7Var4.k4(edit, j11, false);
                    edit.putBoolean("dialog_bar_archived" + j11, false);
                    edit.apply();
                    wp7Var4.getNotificationCenter().k(3, new Object[0]);
                    wp7Var4.getNotificationCenter().k(82, Long.valueOf(j11));
                    wp7Var4.n3(wp7Var4.b2(Long.valueOf(j11)), null, true);
                }
                ko1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                f17 f17Var = (f17) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (f17Var.g != null) {
                    try {
                        new File(f17Var.g).delete();
                    } catch (Exception e4) {
                        lk4.g(e4, true);
                    }
                }
                f17Var.d = j12;
                f17Var.g = str8;
                f17Var.e = null;
                f17Var.f = null;
                photoViewer.s5.b.setLoading(false);
                ys8 ys8Var = photoViewer.d;
                if (ys8Var != null) {
                    ys8Var.X(photoViewer.R4);
                }
                fr8 fr8Var = photoViewer.k1;
                if (fr8Var != null) {
                    fr8Var.setImage(bitmap);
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
                xoa xoaVar = (xoa) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final yd6 yd6Var = (yd6) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                ooa ooaVar = new ooa(xoaVar);
                ooaVar.b = arrayList8;
                ooaVar.j = j14;
                ooaVar.g = xoaVar.getMessagesController().n1(j14);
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
                            an.h3(new Runnable() { // from class: coa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    yd6 yd6Var2 = yd6Var;
                                    switch (b5) {
                                        case 0:
                                            yd6Var2.run(0L);
                                            break;
                                        case 1:
                                            yd6Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, oo6.M0(2131748892, null), 0).show();
                                            yd6Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String s = gk4.s(MediaController.w(uri));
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
                                    lk4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    lk4.g(e, z2);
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
                                lk4.g(e, z2);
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
                                    ooaVar.h += length;
                                    if (i2 != 0) {
                                        ooaVar.f.add(o);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b5 = 2;
                                            an.h3(new Runnable() { // from class: coa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b52 = b5;
                                                    yd6 yd6Var2 = yd6Var;
                                                    switch (b52) {
                                                        case 0:
                                                            yd6Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            yd6Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, oo6.M0(2131748892, null), 0).show();
                                                            yd6Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        ooaVar.a = o;
                                    }
                                    ooaVar.c.add(o);
                                    hashMap.put(o, ooaVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b6 = 1;
                                an.h3(new Runnable() { // from class: coa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        yd6 yd6Var2 = yd6Var;
                                        switch (b52) {
                                            case 0:
                                                yd6Var2.run(0L);
                                                break;
                                            case 1:
                                                yd6Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, oo6.M0(2131748892, null), 0).show();
                                                yd6Var2.run(0L);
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
                an.h3(new fn7((Object) xoaVar, (Object) hashMap, j14, (Object) ooaVar, (Object) yd6Var, (byte) 15));
                return;
            case 15:
                xoa xoaVar2 = (xoa) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                ooa ooaVar2 = (ooa) this.c;
                yd6 yd6Var2 = (yd6) this.f;
                xoaVar2.y.putAll(hashMap2);
                xoaVar2.H.k(j15, ooaVar2);
                xoaVar2.getFileLoader().j0(ooaVar2.a, false, true, 0L, 67108864, true);
                xoaVar2.getNotificationCenter().k(q28.x1, Long.valueOf(j15));
                yd6Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    lk4.g(th9, true);
                    return;
                }
            case 16:
                hdb hdbVar = (hdb) this.d;
                e31 e31Var = (e31) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                e31Var.c(false);
                if (!(tLObject7 instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error2 != null) {
                        hdbVar.j().g0(tL_error2, false);
                        return;
                    } else {
                        hdbVar.j().t(oo6.M0(2131743328, null), null).k(false);
                        return;
                    }
                }
                int i11 = hdbVar.a;
                if (j16 >= 0) {
                    TLRPC.UserFull c2 = wp7.w1(i11).c2(j16);
                    if (c2 != null) {
                        int max = Math.max(0, c2.stargifts_count - 1);
                        c2.stargifts_count = max;
                        if (max <= 0) {
                            c2.flags2 &= -257;
                        }
                    }
                } else {
                    TLRPC.ChatFull P0 = wp7.w1(i11).P0(-j16);
                    if (P0 != null) {
                        int max2 = Math.max(0, P0.stargifts_count - 1);
                        P0.stargifts_count = max2;
                        if (max2 <= 0) {
                            P0.flags2 &= -262145;
                        }
                    }
                }
                TL_stars.SavedStarGift savedStarGift2 = hdbVar.C2;
                int i12 = hdbVar.a;
                if (savedStarGift2 != null) {
                    tfb v = tfb.v(i12, false);
                    TL_stars.SavedStarGift savedStarGift3 = hdbVar.C2;
                    if (savedStarGift3 != null) {
                        kfb D = v.D(j16, false);
                        if (D != null) {
                            D.n(savedStarGift3);
                        }
                        jfb jfbVar = (jfb) v.K.get(j16);
                        if (jfbVar != null) {
                            ArrayList arrayList9 = jfbVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj = arrayList9.get(i13);
                                i13++;
                                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                kfb e10 = jfbVar.e(tL_starGiftCollection.collection_id);
                                boolean z5 = e10 != null && e10.n(savedStarGift3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                tL_starGiftCollection.gifts_count = Math.max(0, tL_starGiftCollection.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    jfbVar.o(tL_starGiftCollection.collection_id);
                                }
                            }
                            kfb kfbVar3 = jfbVar.g;
                            if (kfbVar3 != null) {
                                kfbVar3.n(savedStarGift3);
                            }
                            if (z4) {
                                jfbVar.j();
                                q28.f(jfbVar.a).k(q28.N3, Long.valueOf(jfbVar.b), jfbVar);
                            }
                        }
                    }
                } else {
                    tfb.v(i12, false).M(j16);
                }
                hdbVar.dismiss();
                an.h3(new i07((byte) 29));
                return;
            case 17:
                tfb tfbVar = (tfb) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                hh7 hh7Var = (hh7) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i14 = tfbVar.a;
                if (!(tLObject8 instanceof TLRPC.TL_messages_messages)) {
                    runnable.run();
                    return;
                }
                TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) tLObject8;
                wp7.w1(i14).q4(tL_messages_messages.users, false);
                wp7.w1(i14).j4(tL_messages_messages.chats, false);
                if (tL_messages_messages.messages.size() != 1 || !(tL_messages_messages.messages.get(0) instanceof TLRPC.TL_message) || !(tL_messages_messages.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    hh7Var.k = tL_messages_messages.messages.get(0);
                    tfbVar.k0(hh7Var, j17, runnable, true);
                    return;
                }
            case 18:
                tfb tfbVar2 = (tfb) this.d;
                xfe xfeVar = (xfe) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (tfbVar2.e) {
                    tfbVar2.e(j18, tLObject9, tL_textWithEntities, xfeVar);
                    return;
                } else {
                    tfb.c("NO_BALANCE");
                    xfeVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                an.i3(new web(profileActivity2, b3), 200L);
                w51 b0 = w51.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = oo6.M0(2131744562, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = an.X2(oo6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                rfb rfbVar = (rfb) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                wp7 wp7Var5 = (wp7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                rfbVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.b(new ok7(wp7Var5, tLObject10, (byte) 8));
                    return;
                }
                if (tL_error3 != null) {
                    rfbVar.b.f((int) (-rfbVar.h), rfbVar.c(), rfbVar.g);
                    q28.f(rfbVar.q.a).k(q28.q1, Long.valueOf(hh7.E0(rfbVar.b.k)), Integer.valueOf(rfbVar.b.i1()), rfbVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = rfbVar.a.a;
                        qx1 qx1Var = rfbVar.c;
                        if (j21 >= 0) {
                            str2 = nee.l(qx1Var.getMessagesController().b2(Long.valueOf(rfbVar.a.a)));
                        } else {
                            TLRPC.Chat O0 = qx1Var.getMessagesController().O0(Long.valueOf(-rfbVar.a.a));
                            str2 = O0 == null ? "" : O0.title;
                        }
                        String str12 = str2;
                        Context parentActivity = rfbVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.N1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new mhb(parentActivity, rfbVar.c.getResourceProvider(), j20, 5, str12, new qfb(rfbVar, j20, b2), 0L).show();
                    }
                    rfbVar.q.Q(false);
                    rfbVar.q.L();
                    return;
                }
                return;
            case 21:
                oib oibVar = (oib) this.d;
                long j22 = this.b;
                tfb tfbVar3 = (tfb) this.e;
                hh7 hh7Var2 = (hh7) this.c;
                qx1 qx1Var2 = (qx1) this.f;
                xl6 xl6Var = oibVar.K1;
                long j23 = oibVar.x1;
                if (xl6Var == null) {
                    rfb c0 = tfbVar3.c0(hh7Var2, qx1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        an.h3(new uab((Object) oibVar, (Object) c0, (byte) 14));
                        return;
                    }
                    return;
                }
                int intValue = xl6Var.a.f(Long.valueOf(j22)).intValue();
                oibVar.J1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    oibVar.dismiss();
                    return;
                } else {
                    an.h3(new yhb(oibVar, b3));
                    return;
                }
            case 22:
                z7e z7eVar = (z7e) this.d;
                u7e u7eVar = (u7e) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (z7eVar) {
                    arrayList2 = u7eVar.b;
                    arrayList3 = u7eVar.c;
                }
                if (tLObject11 instanceof kmc) {
                    ArrayList<j6c> arrayList10 = ((kmc) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i15 = 0; i15 < min; i15++) {
                        ((zfe) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), arrayList10.get(i15), u7eVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            z7eVar.M(j24, false);
                            q28.e().k(q28.Y4, 1, oo6.M0(2131743395, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            q28.e().k(q28.Y4, 1, oo6.M0(2131743396, null));
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        ((zfe) arrayList3.get(i16)).a((Integer) arrayList2.get(i16), null, u7eVar.d);
                    }
                }
                synchronized (z7eVar) {
                    for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                        z7eVar.H.remove(arrayList2.get(i17));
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
                m6f m6fVar = (m6f) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                m6fVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ fn7(bw0 bw0Var, df dfVar, TLObject tLObject, long j, ege egeVar) {
        this.a = (byte) 1;
        this.d = bw0Var;
        this.e = dfVar;
        this.f = tLObject;
        this.b = j;
        this.c = egeVar;
    }

    public /* synthetic */ fn7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ fn7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ fn7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ fn7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
