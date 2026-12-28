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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class mg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mg7(m5b m5bVar, TLObject tLObject, gj7 gj7Var, TLRPC.TL_error tL_error, long j) {
        this.a = (byte) 20;
        this.e = m5bVar;
        this.c = tLObject;
        this.d = gj7Var;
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
        i0f i0fVar = (i0f) this.d;
        c0f c0fVar = (c0f) this.e;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        long j = this.b;
        synchronized (i0fVar) {
            arrayList = c0fVar.b;
            arrayList2 = c0fVar.d;
            arrayList3 = c0fVar.c;
        }
        if (tLObject instanceof ied) {
            ArrayList<TLRPC.TL_textWithEntities> arrayList4 = ((ied) tLObject).result;
            ArrayList arrayList5 = new ArrayList();
            int size = arrayList3.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList3.get(i7);
                int i8 = i7 + 1;
                Pair pair = (Pair) obj;
                f0f f0fVar = (f0f) pair.first;
                f0f f0fVar2 = (f0f) pair.second;
                f0f f0fVar3 = new f0f();
                if (f0fVar2 != null && (tL_textWithEntities5 = f0fVar2.a) != null) {
                    f0fVar3.a = tL_textWithEntities5;
                } else if (f0fVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    } else {
                        tL_textWithEntities = arrayList4.get(i6);
                        i6++;
                    }
                    f0fVar3.a = yye.I0(f0fVar.a, tL_textWithEntities);
                }
                if (f0fVar.b.size() != (f0fVar2 == null ? 0 : f0fVar2.b.size())) {
                    ArrayList arrayList6 = f0fVar.b;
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
                        f0fVar3.b.add(tL_pollAnswer);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (f0fVar2 != null) {
                        f0fVar3.b = f0fVar2.b;
                    }
                }
                if (f0fVar2 != null && (tL_textWithEntities3 = f0fVar2.c) != null) {
                    f0fVar3.c = tL_textWithEntities3;
                } else if (f0fVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    } else {
                        int i12 = i6 + 1;
                        TLRPC.TL_textWithEntities tL_textWithEntities6 = arrayList4.get(i6);
                        i6 = i12;
                        tL_textWithEntities2 = tL_textWithEntities6;
                    }
                    f0fVar3.c = yye.I0(f0fVar.c, tL_textWithEntities2);
                }
                arrayList5.add(f0fVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((y7f) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (f0f) arrayList5.get(i13), c0fVar.e);
            }
        } else {
            if (tL_error != null) {
                if ("TO_LANG_INVALID".equals(tL_error.text)) {
                    i0fVar.M(j, false);
                    yv7.e().k(yv7.Y4, 1, ki6.M0(2131743395, null));
                } else if ("QUOTA_EXCEEDED".equals(tL_error.text)) {
                    i = 0;
                    yv7.e().k(yv7.Y4, 1, ki6.M0(2131743396, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((y7f) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, c0fVar.e);
                    }
                    synchronized (i0fVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            i0fVar.H.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (i0fVar) {
            }
        }
        i = 0;
        synchronized (i0fVar) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:193|(6:194|195|196|197|(1:(2:283|284)(3:199|(3:280|281|282)(5:201|202|(1:204)|205|(4:210|211|212|(4:213|214|215|(4:217|218|219|221)(2:271|272)))(2:207|208))|209))|273)|(3:274|275|276)|236|237) */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03ad, code lost:
    
        if (r2.collection_id.contains(java.lang.Integer.valueOf(r10.collection_id)) != false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x058a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x058b, code lost:
    
        tg4.g(r0, r5);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0a06  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z;
        byte b;
        f5b f5bVar;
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
                gj7 gj7Var = (gj7) this.d;
                ezc ezcVar = (ezc) this.e;
                d8f d8fVar = (d8f) this.c;
                kcd kcdVar = (kcd) this.f;
                long j = this.b;
                gj7Var.q4(ezcVar.users, false);
                gj7Var.j4(ezcVar.chats, false);
                if (d8fVar != null) {
                    d8fVar.a(kcdVar);
                    return;
                } else {
                    qk.f(gj7Var.currentAccount, gj7Var.O0(Long.valueOf(j)), kcdVar);
                    return;
                }
            case 1:
                bv0 bv0Var = (bv0) this.d;
                ze zeVar = (ze) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                d8f d8fVar2 = (d8f) this.c;
                zeVar.dismiss();
                if (tLObject instanceof ted) {
                    ted tedVar = (ted) tLObject;
                    gj7.w1(bv0Var.a).q4(tedVar.users, false);
                    for (int i4 = 0; i4 < tedVar.connected_bots.size(); i4++) {
                        if (tedVar.connected_bots.get(i4).bot_id == j2 && !tedVar.connected_bots.get(i4).revoked) {
                            d8fVar2.a(tedVar.connected_bots.get(i4));
                            return;
                        }
                    }
                }
                d8fVar2.a(null);
                return;
            case 2:
                uh2 uh2Var = (uh2) this.d;
                long j3 = this.b;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = (TLRPC.TL_chatBannedRights) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                lf2 lf2Var = new lf2(j3, uh2Var.Q, null, uh2Var.H, tL_chatBannedRights, str4, 1, true, false, null);
                lf2Var.b1 = new gh2(uh2Var, tLObject2);
                uh2Var.presentFragment(lf2Var);
                return;
            case 3:
                uh2 uh2Var2 = (uh2) this.d;
                long j4 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                lf2 lf2Var2 = new lf2(j4, uh2Var2.Q, tL_chatAdminRights, null, null, str5, 0, true, false, null);
                lf2Var2.b1 = new hh2(uh2Var2, tLObject3);
                uh2Var2.presentFragment(lf2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (TLRPC.TL_error) this.c, (Runnable) this.f);
                return;
            case 5:
                qn3 qn3Var = (qn3) this.d;
                xl7 xl7Var = (xl7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = xl7Var.b;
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
                                tg4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                nm.h3(new pn3(qn3Var, b));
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
                nm.h3(new pn3(qn3Var, b));
                return;
            case 6:
                qn3 qn3Var2 = (qn3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                pn3 pn3Var = (pn3) this.f;
                gj7.w1(qn3Var2.a).q4(arrayList5, true);
                qn3Var2.h.addAll(arrayList5);
                qn3Var2.f = j6;
                qn3Var2.g = str7;
                qn3Var2.e = TextUtils.isEmpty(str7);
                qn3Var2.d = true;
                pn3Var.run();
                return;
            case 7:
                w45 w45Var = (w45) this.d;
                f5b f5bVar2 = (f5b) this.e;
                long j7 = this.b;
                d8f d8fVar3 = (d8f) this.c;
                Context context = (Context) this.f;
                ik ikVar = w45Var.d2;
                int i6 = 0;
                while (i6 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) nm.X2(i6 == 1 ? ki6.M0(2131749829, str3) : ki6.a0(str3, str3, 2131749825, w45Var.X1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i7 = 0;
                    while (i7 < f5bVar2.l.size() && hashSet.size() < i3) {
                        dmc dmcVar = (dmc) f5bVar2.l.get(i7);
                        if (dmcVar == null || (starGift = dmcVar.gift) == null || (document = starGift.getDocument()) == null) {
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
                        spannableStringBuilder2.append((CharSequence) ki6.a0(null, null, 2131749823, fj3.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            TLRPC.Document document2 = (TLRPC.Document) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new nn(document2, ikVar.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            f5bVar2 = f5bVar2;
                        }
                        f5bVar = f5bVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) nm.I2(nm.m2(spannableStringBuilder2, new ng2(w45Var, d8fVar3, j7, (byte) 25)), true));
                    } else {
                        f5bVar = f5bVar2;
                        spannableStringBuilder.append((CharSequence) nm.I2(nm.m2(ki6.M0(2131749824, null), new qh1(context, (byte) 2)), true));
                    }
                    ik ikVar2 = i6 == 0 ? ikVar : w45Var.e2;
                    ikVar2.setText(spannableStringBuilder);
                    ikVar2.setMaxWidth(ym5.a(ikVar2.getText(), ikVar2.getPaint()));
                    i6++;
                    f5bVar2 = f5bVar;
                    i3 = 3;
                    str3 = null;
                }
                return;
            case 8:
                ze zeVar2 = (ze) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                j5 j5Var = (j5) this.c;
                ol7 ol7Var = (ol7) this.f;
                try {
                    zeVar2.dismiss();
                } catch (Exception e3) {
                    tg4.g(e3, true);
                }
                if (tLObject4 != null) {
                    tgd tgdVar = (tgd) tLObject4;
                    y26.B1 = tgdVar.peers;
                    y26.D1 = j8;
                    y26.C1 = SystemClock.elapsedRealtime();
                    int i8 = j5Var.a;
                    y26.E1 = i8;
                    gj7.w1(i8).j4(tgdVar.chats, false);
                    gj7.w1(j5Var.a).q4(tgdVar.users, false);
                    ol7Var.n(tgdVar.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                gj7 gj7Var2 = (gj7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                dj7 dj7Var = (dj7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    gj7Var2.y1.l(j9);
                    return;
                }
                gj7Var2.getClass();
                dj7Var.c = SystemClock.elapsedRealtime();
                dj7Var.d = false;
                dj7Var.a = arrayList6;
                dj7Var.b = num;
                gj7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                gj7 gj7Var3 = (gj7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject5 = (TLObject) this.c;
                long j10 = this.b;
                an1 an1Var = (an1) this.f;
                boolean z3 = tL_error == null && (emb.d(hqb.b, tLObject5) || emb.d(hqb.a, tLObject5));
                if (z3) {
                    SharedPreferences.Editor edit = gj7Var3.c4.edit();
                    gj7Var3.k4(edit, j10, false);
                    edit.putBoolean("dialog_bar_archived" + j10, false);
                    edit.apply();
                    gj7Var3.getNotificationCenter().k(3, new Object[0]);
                    gj7Var3.getNotificationCenter().k(82, Long.valueOf(j10));
                    gj7Var3.n3(gj7Var3.b2(Long.valueOf(j10)), null, true);
                }
                an1Var.a(Boolean.valueOf(z3), tL_error);
                return;
            case 11:
                gj7 gj7Var4 = (gj7) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                long j11 = this.b;
                odd oddVar = (odd) this.c;
                zzd zzdVar = (zzd) this.f;
                if (tLObject6 instanceof pdd) {
                    pdd pddVar = (pdd) tLObject6;
                    gj7Var4.Y4.k(j11, pddVar);
                    gj7Var4.getNotificationCenter().k(yv7.n3, Long.valueOf(j11));
                    gj7Var4.O4(j11, pddVar);
                    return;
                }
                if ((tLObject6 instanceof qdd) && oddVar == null && zzdVar.hash == 0) {
                    pdd pddVar2 = new pdd();
                    gj7Var4.Y4.k(j11, pddVar2);
                    gj7Var4.getNotificationCenter().k(yv7.n3, Long.valueOf(j11));
                    gj7Var4.O4(j11, pddVar2);
                    return;
                }
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                uu6 uu6Var = (uu6) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (uu6Var.g != null) {
                    try {
                        new File(uu6Var.g).delete();
                    } catch (Exception e4) {
                        tg4.g(e4, true);
                    }
                }
                uu6Var.d = j12;
                uu6Var.g = str8;
                uu6Var.e = null;
                uu6Var.f = null;
                photoViewer.s5.b.setLoading(false);
                nl8 nl8Var = photoViewer.d;
                if (nl8Var != null) {
                    nl8Var.X(photoViewer.R4);
                }
                wj8 wj8Var = photoViewer.k1;
                if (wj8Var != null) {
                    wj8Var.setImage(bitmap);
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
                nm.r(profileActivity.M5);
                for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                    ((TL_stories.StoryItem) arrayList7.get(i9)).pinned = zArr2[i9];
                }
                profileActivity.getMessagesController().S1().q0(j13, arrayList7, false);
                return;
            case 14:
                vfa vfaVar = (vfa) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final b86 b86Var = (b86) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                mfa mfaVar = new mfa(vfaVar);
                mfaVar.b = arrayList8;
                mfaVar.j = j14;
                mfaVar.g = vfaVar.getMessagesController().n1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i10 = 0;
                String str9 = "zip";
                while (i10 < size + 1) {
                    Uri uri2 = i10 == 0 ? uri : (Uri) arrayList8.get(i10 - 1);
                    if (uri2 == null || nm.K1(uri2, b3)) {
                        arrayList = arrayList8;
                        i2 = i10;
                        str = str9;
                        if (i2 == 0) {
                            final byte b4 = 0;
                            nm.h3(new Runnable() { // from class: afa
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    b86 b86Var2 = b86Var;
                                    switch (b5) {
                                        case 0:
                                            b86Var2.run(0L);
                                            break;
                                        case 1:
                                            b86Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, ki6.M0(2131748892, null), 0).show();
                                            b86Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String s = og4.s(MediaController.w(uri));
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
                                    tg4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    tg4.g(e, z2);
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
                                tg4.g(e, z2);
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
                                    mfaVar.h += length;
                                    if (i2 != 0) {
                                        mfaVar.f.add(o);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b5 = 2;
                                            nm.h3(new Runnable() { // from class: afa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b52 = b5;
                                                    b86 b86Var2 = b86Var;
                                                    switch (b52) {
                                                        case 0:
                                                            b86Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            b86Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, ki6.M0(2131748892, null), 0).show();
                                                            b86Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        mfaVar.a = o;
                                    }
                                    mfaVar.c.add(o);
                                    hashMap.put(o, mfaVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b6 = 1;
                                nm.h3(new Runnable() { // from class: afa
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b6;
                                        b86 b86Var2 = b86Var;
                                        switch (b52) {
                                            case 0:
                                                b86Var2.run(0L);
                                                break;
                                            case 1:
                                                b86Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, ki6.M0(2131748892, null), 0).show();
                                                b86Var2.run(0L);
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
                nm.h3(new mg7((Object) vfaVar, (Object) hashMap, j14, (Object) mfaVar, (Object) b86Var, (byte) 15));
                return;
            case 15:
                vfa vfaVar2 = (vfa) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                mfa mfaVar2 = (mfa) this.c;
                b86 b86Var2 = (b86) this.f;
                vfaVar2.y.putAll(hashMap2);
                vfaVar2.H.k(j15, mfaVar2);
                vfaVar2.getFileLoader().j0(mfaVar2.a, false, true, 0L, 67108864, true);
                vfaVar2.getNotificationCenter().k(yv7.x1, Long.valueOf(j15));
                b86Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    tg4.g(th9, true);
                    return;
                }
            case 16:
                c3b c3bVar = (c3b) this.d;
                d21 d21Var = (d21) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                d21Var.c(false);
                if (!emb.d(hqb.b, tLObject7)) {
                    if (tL_error2 != null) {
                        c3bVar.i().g0(tL_error2, false);
                        return;
                    } else {
                        c3bVar.i().t(ki6.M0(2131743328, null), null).k(false);
                        return;
                    }
                }
                int i11 = c3bVar.a;
                if (j16 >= 0) {
                    rzc c2 = gj7.w1(i11).c2(j16);
                    if (c2 != null) {
                        int max = Math.max(0, c2.stargifts_count - 1);
                        c2.stargifts_count = max;
                        if (max <= 0) {
                            c2.flags2 &= -257;
                        }
                    }
                } else {
                    vub P0 = gj7.w1(i11).P0(-j16);
                    if (P0 != null) {
                        int max2 = Math.max(0, P0.stargifts_count - 1);
                        P0.stargifts_count = max2;
                        if (max2 <= 0) {
                            P0.flags2 &= -262145;
                        }
                    }
                }
                dmc dmcVar2 = c3bVar.C2;
                int i12 = c3bVar.a;
                if (dmcVar2 != null) {
                    o5b v = o5b.v(i12, false);
                    dmc dmcVar3 = c3bVar.C2;
                    if (dmcVar3 != null) {
                        f5b D = v.D(j16, false);
                        if (D != null) {
                            D.n(dmcVar3);
                        }
                        e5b e5bVar = (e5b) v.K.get(j16);
                        if (e5bVar != null) {
                            ArrayList arrayList9 = e5bVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj = arrayList9.get(i13);
                                i13++;
                                iqc iqcVar = (iqc) obj;
                                f5b e10 = e5bVar.e(iqcVar.collection_id);
                                boolean z5 = e10 != null && e10.n(dmcVar3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                iqcVar.gifts_count = Math.max(0, iqcVar.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    e5bVar.o(iqcVar.collection_id);
                                }
                            }
                            f5b f5bVar3 = e5bVar.g;
                            if (f5bVar3 != null) {
                                f5bVar3.n(dmcVar3);
                            }
                            if (z4) {
                                e5bVar.j();
                                yv7.f(e5bVar.a).k(yv7.N3, Long.valueOf(e5bVar.b), e5bVar);
                            }
                        }
                    }
                } else {
                    o5b.v(i12, false).M(j16);
                }
                c3bVar.dismiss();
                nm.h3(new yt6((byte) 29));
                return;
            case 17:
                o5b o5bVar = (o5b) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                xa7 xa7Var = (xa7) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i14 = o5bVar.a;
                if (!(tLObject8 instanceof rcd)) {
                    runnable.run();
                    return;
                }
                rcd rcdVar = (rcd) tLObject8;
                gj7.w1(i14).q4(rcdVar.users, false);
                gj7.w1(i14).j4(rcdVar.chats, false);
                if (rcdVar.messages.size() != 1 || !(rcdVar.messages.get(0) instanceof TLRPC.TL_message) || !(rcdVar.messages.get(0).media instanceof TLRPC.TL_messageMediaPaidMedia)) {
                    runnable.run();
                    return;
                } else {
                    xa7Var.k = rcdVar.messages.get(0);
                    o5bVar.k0(xa7Var, j17, runnable, true);
                    return;
                }
            case 18:
                o5b o5bVar2 = (o5b) this.d;
                w7f w7fVar = (w7f) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                if (o5bVar2.e) {
                    o5bVar2.e(j18, tLObject9, tL_textWithEntities, w7fVar);
                    return;
                } else {
                    o5b.c("NO_BALANCE");
                    w7fVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                nm.i3(new s4b(profileActivity2, b3), 200L);
                u41 b0 = u41.b0(profileActivity2);
                TLRPC.Document document3 = starGift2.sticker;
                String M0 = ki6.M0(2131744562, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = nm.X2(ki6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(document3, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                m5b m5bVar = (m5b) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                gj7 gj7Var5 = (gj7) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                long j20 = this.b;
                m5bVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.b(new ae7(gj7Var5, tLObject10, (byte) 8));
                    return;
                }
                if (tL_error3 != null) {
                    m5bVar.b.f((int) (-m5bVar.h), m5bVar.c(), m5bVar.g);
                    yv7.f(m5bVar.q.a).k(yv7.q1, Long.valueOf(xa7.E0(m5bVar.b.k)), Integer.valueOf(m5bVar.b.j1()), m5bVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(tL_error3.text)) {
                        long j21 = m5bVar.a.a;
                        yv1 yv1Var = m5bVar.c;
                        if (j21 >= 0) {
                            str2 = n6f.l(yv1Var.getMessagesController().b2(Long.valueOf(m5bVar.a.a)));
                        } else {
                            tub O0 = yv1Var.getMessagesController().O0(Long.valueOf(-m5bVar.a.a));
                            str2 = O0 == null ? "" : O0.title;
                        }
                        String str12 = str2;
                        Context parentActivity = m5bVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.N1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new h7b(parentActivity, m5bVar.c.getResourceProvider(), j20, 5, str12, new l5b(m5bVar, j20, b2), 0L).show();
                    }
                    m5bVar.q.Q(false);
                    m5bVar.q.L();
                    return;
                }
                return;
            case 21:
                j8b j8bVar = (j8b) this.d;
                long j22 = this.b;
                o5b o5bVar3 = (o5b) this.e;
                xa7 xa7Var2 = (xa7) this.c;
                yv1 yv1Var2 = (yv1) this.f;
                tf6 tf6Var = j8bVar.K1;
                long j23 = j8bVar.x1;
                if (tf6Var == null) {
                    m5b c0 = o5bVar3.c0(xa7Var2, yv1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        nm.h3(new r0b((Object) j8bVar, (Object) c0, (byte) 14));
                        return;
                    }
                    return;
                }
                int intValue = tf6Var.a.f(Long.valueOf(j22)).intValue();
                j8bVar.J1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    j8bVar.dismiss();
                    return;
                } else {
                    nm.h3(new t7b(j8bVar, b3));
                    return;
                }
            case 22:
                i0f i0fVar = (i0f) this.d;
                d0f d0fVar = (d0f) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                long j24 = this.b;
                synchronized (i0fVar) {
                    arrayList2 = d0fVar.b;
                    arrayList3 = d0fVar.c;
                }
                if (tLObject11 instanceof hed) {
                    ArrayList<ylc> arrayList10 = ((hed) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i15 = 0; i15 < min; i15++) {
                        ((y7f) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), arrayList10.get(i15), d0fVar.d);
                    }
                } else {
                    if (tL_error4 != null) {
                        if ("TO_LANG_INVALID".equals(tL_error4.text)) {
                            i0fVar.M(j24, false);
                            yv7.e().k(yv7.Y4, 1, ki6.M0(2131743395, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error4.text)) {
                            yv7.e().k(yv7.Y4, 1, ki6.M0(2131743396, null));
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        ((y7f) arrayList3.get(i16)).a((Integer) arrayList2.get(i16), null, d0fVar.d);
                    }
                }
                synchronized (i0fVar) {
                    for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                        i0fVar.H.remove(arrayList2.get(i17));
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
                lyf lyfVar = (lyf) this.f;
                long j25 = this.b;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                lyfVar.b(3, null, j25);
                return;
        }
    }

    public /* synthetic */ mg7(bv0 bv0Var, ze zeVar, TLObject tLObject, long j, d8f d8fVar) {
        this.a = (byte) 1;
        this.d = bv0Var;
        this.e = zeVar;
        this.f = tLObject;
        this.b = j;
        this.c = d8fVar;
    }

    public /* synthetic */ mg7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ mg7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ mg7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ mg7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
