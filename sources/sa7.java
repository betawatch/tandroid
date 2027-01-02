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
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class sa7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ sa7(lva lvaVar, TLObject tLObject, rd7 rd7Var, bvb bvbVar, long j) {
        this.a = (byte) 20;
        this.e = lvaVar;
        this.c = tLObject;
        this.d = rd7Var;
        this.f = bvbVar;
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
        h1d h1dVar;
        int i3;
        int i4;
        h1d h1dVar2;
        h1d h1dVar3;
        int i5;
        h1d h1dVar4;
        h1d h1dVar5;
        fcf fcfVar = (fcf) this.d;
        acf acfVar = (acf) this.e;
        TLObject tLObject = (TLObject) this.c;
        bvb bvbVar = (bvb) this.f;
        long j = this.b;
        synchronized (fcfVar) {
            arrayList = acfVar.b;
            arrayList2 = acfVar.d;
            arrayList3 = acfVar.c;
        }
        if (tLObject instanceof vpd) {
            ArrayList<h1d> arrayList4 = ((vpd) tLObject).result;
            ArrayList arrayList5 = new ArrayList();
            int size = arrayList3.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList3.get(i7);
                int i8 = i7 + 1;
                Pair pair = (Pair) obj;
                dcf dcfVar = (dcf) pair.first;
                dcf dcfVar2 = (dcf) pair.second;
                dcf dcfVar3 = new dcf();
                if (dcfVar2 != null && (h1dVar5 = dcfVar2.a) != null) {
                    dcfVar3.a = h1dVar5;
                } else if (dcfVar.a != null) {
                    if (i6 >= arrayList4.size()) {
                        h1dVar = new h1d();
                    } else {
                        h1dVar = arrayList4.get(i6);
                        i6++;
                    }
                    dcfVar3.a = qaf.L0(dcfVar.a, h1dVar);
                }
                if (dcfVar.b.size() != (dcfVar2 == null ? 0 : dcfVar2.b.size())) {
                    ArrayList arrayList6 = dcfVar.b;
                    int size2 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj2 = arrayList6.get(i9);
                        i9++;
                        int i10 = size;
                        boc bocVar = (boc) obj2;
                        int i11 = i8;
                        if (i6 >= arrayList4.size()) {
                            h1dVar4 = new h1d();
                            i5 = i6;
                        } else {
                            i5 = i6 + 1;
                            h1dVar4 = arrayList4.get(i6);
                        }
                        goc gocVar = new goc();
                        gocVar.text = h1dVar4;
                        gocVar.option = bocVar.option;
                        dcfVar3.b.add(gocVar);
                        i8 = i11;
                        size = i10;
                        i6 = i5;
                    }
                    i3 = size;
                    i4 = i8;
                } else {
                    i3 = size;
                    i4 = i8;
                    if (dcfVar2 != null) {
                        dcfVar3.b = dcfVar2.b;
                    }
                }
                if (dcfVar2 != null && (h1dVar3 = dcfVar2.c) != null) {
                    dcfVar3.c = h1dVar3;
                } else if (dcfVar.c != null) {
                    if (i6 >= arrayList4.size()) {
                        h1dVar2 = new h1d();
                    } else {
                        int i12 = i6 + 1;
                        h1d h1dVar6 = arrayList4.get(i6);
                        i6 = i12;
                        h1dVar2 = h1dVar6;
                    }
                    dcfVar3.c = qaf.L0(dcfVar.c, h1dVar2);
                }
                arrayList5.add(dcfVar3);
                i7 = i4;
                size = i3;
            }
            int min = Math.min(arrayList2.size(), arrayList5.size());
            for (int i13 = 0; i13 < min; i13++) {
                ((sjf) arrayList2.get(i13)).a((Integer) arrayList.get(i13), (dcf) arrayList5.get(i13), acfVar.e);
            }
        } else {
            if (bvbVar != null) {
                if ("TO_LANG_INVALID".equals(bvbVar.text)) {
                    fcfVar.U(j, false);
                    jq7.e().k(jq7.Y4, 1, md6.M0(2131743297, null));
                } else if ("QUOTA_EXCEEDED".equals(bvbVar.text)) {
                    i = 0;
                    jq7.e().k(jq7.Y4, 1, md6.M0(2131743298, null));
                    for (i2 = i; i2 < arrayList2.size(); i2++) {
                        ((sjf) arrayList2.get(i2)).a((Integer) arrayList.get(i2), null, acfVar.e);
                    }
                    synchronized (fcfVar) {
                        for (int i14 = i; i14 < arrayList.size(); i14++) {
                            fcfVar.H.remove(arrayList.get(i14));
                        }
                    }
                    return;
                }
            }
            i = 0;
            while (i2 < arrayList2.size()) {
            }
            synchronized (fcfVar) {
            }
        }
        i = 0;
        synchronized (fcfVar) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:198|(6:199|200|201|202|(1:(2:288|289)(3:204|(3:285|286|287)(5:206|207|(1:209)|210|(4:215|216|217|(4:218|219|220|(4:222|223|224|226)(2:276|277)))(2:212|213))|214))|278)|(3:279|280|281)|242|243) */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x03cd, code lost:
    
        if (r2.collection_id.contains(java.lang.Integer.valueOf(r11.collection_id)) != false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x05a8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x05a9, code lost:
    
        xc4.g(r0, r5);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0a24  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z;
        byte b;
        eva evaVar;
        int i;
        cwc cwcVar;
        dsb b2;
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
        byte b3 = 1;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                rd7 rd7Var = (rd7) this.d;
                k8d k8dVar = (k8d) this.e;
                xjf xjfVar = (xjf) this.c;
                qnd qndVar = (qnd) this.f;
                long j = this.b;
                rd7Var.o4(k8dVar.users, false);
                rd7Var.h4(k8dVar.chats, false);
                if (xjfVar != null) {
                    xjfVar.a(qndVar);
                    return;
                } else {
                    sk.f(rd7Var.currentAccount, rd7Var.O0(Long.valueOf(j)), qndVar);
                    return;
                }
            case 1:
                nu0 nu0Var = (nu0) this.d;
                bf bfVar = (bf) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j2 = this.b;
                xjf xjfVar2 = (xjf) this.c;
                bfVar.dismiss();
                if (tLObject instanceof hqd) {
                    hqd hqdVar = (hqd) tLObject;
                    rd7.w1(nu0Var.a).o4(hqdVar.users, false);
                    for (int i4 = 0; i4 < hqdVar.connected_bots.size(); i4++) {
                        if (hqdVar.connected_bots.get(i4).bot_id == j2 && !hqdVar.connected_bots.get(i4).revoked) {
                            xjfVar2.a(hqdVar.connected_bots.get(i4));
                            return;
                        }
                    }
                }
                xjfVar2.a(null);
                return;
            case 2:
                nf2 nf2Var = (nf2) this.d;
                long j3 = this.b;
                mlb mlbVar = (mlb) this.e;
                String str4 = (String) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                hd2 hd2Var = new hd2(j3, nf2Var.Q, null, nf2Var.H, mlbVar, str4, 1, true, false, null);
                hd2Var.b1 = new ze2(nf2Var, tLObject2);
                nf2Var.presentFragment(hd2Var);
                return;
            case 3:
                nf2 nf2Var2 = (nf2) this.d;
                long j4 = this.b;
                klb klbVar = (klb) this.e;
                String str5 = (String) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                hd2 hd2Var2 = new hd2(j4, nf2Var2.Q, klbVar, null, null, str5, 0, true, false, null);
                hd2Var2.b1 = new af2(nf2Var2, tLObject3);
                nf2Var2.presentFragment(hd2Var2);
                return;
            case 4:
                ((ConferenceCall) this.d).lambda$requestLastBlock$2(this.b, (TLObject) this.e, (bvb) this.c, (Runnable) this.f);
                return;
            case 5:
                uk3 uk3Var = (uk3) this.d;
                hg7 hg7Var = (hg7) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                long j5 = this.b;
                String str6 = (String) this.f;
                SQLiteDatabase sQLiteDatabase = hg7Var.b;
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
                                xc4.g(e, z);
                                b = z;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    b = z;
                                }
                                pm.h3(new tk3(uk3Var, b));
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
                pm.h3(new tk3(uk3Var, b));
                return;
            case 6:
                uk3 uk3Var2 = (uk3) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                long j6 = this.b;
                String str7 = (String) this.c;
                tk3 tk3Var = (tk3) this.f;
                rd7.w1(uk3Var2.a).o4(arrayList5, true);
                uk3Var2.h.addAll(arrayList5);
                uk3Var2.f = j6;
                uk3Var2.g = str7;
                uk3Var2.e = TextUtils.isEmpty(str7);
                uk3Var2.d = true;
                tk3Var.run();
                return;
            case 7:
                h05 h05Var = (h05) this.d;
                eva evaVar2 = (eva) this.e;
                long j7 = this.b;
                xjf xjfVar3 = (xjf) this.c;
                Context context = (Context) this.f;
                kk kkVar = h05Var.d2;
                int i6 = 0;
                while (i6 < 2) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) pm.X2(i6 == 1 ? md6.M0(2131749829, str3) : md6.a0(str3, str3, 2131749825, h05Var.X1)));
                    spannableStringBuilder.append((CharSequence) " ");
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    int i7 = 0;
                    while (i7 < evaVar2.l.size() && hashSet.size() < i3) {
                        btc btcVar = (btc) evaVar2.l.get(i7);
                        if (btcVar == null || (cwcVar = btcVar.gift) == null || (b2 = vci.b(cwcVar)) == null) {
                            i = i7;
                        } else {
                            i = i7;
                            if (!hashSet.contains(Long.valueOf(b2.id))) {
                                hashSet2.add(b2);
                                hashSet.add(Long.valueOf(b2.id));
                            }
                        }
                        i7 = i + 1;
                        i3 = 3;
                    }
                    if (hashSet2.size() > 0) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        spannableStringBuilder2.append((CharSequence) md6.a0(null, null, 2131749823, pth.s(j7)).replaceAll(" ", " "));
                        spannableStringBuilder2.append((CharSequence) " ");
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            dsb dsbVar = (dsb) it.next();
                            spannableStringBuilder2.append((CharSequence) "\u2060e");
                            spannableStringBuilder2.setSpan(new pn(dsbVar, kkVar.getPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                            evaVar2 = evaVar2;
                        }
                        evaVar = evaVar2;
                        spannableStringBuilder2.append((CharSequence) " >");
                        spannableStringBuilder.append((CharSequence) pm.I2(pm.m2(spannableStringBuilder2, new ge2(h05Var, xjfVar3, j7, (byte) 25)), true));
                    } else {
                        evaVar = evaVar2;
                        spannableStringBuilder.append((CharSequence) pm.I2(pm.m2(md6.M0(2131749824, null), new wg1(context, (byte) 2)), true));
                    }
                    kk kkVar2 = i6 == 0 ? kkVar : h05Var.e2;
                    kkVar2.setText(spannableStringBuilder);
                    kkVar2.setMaxWidth(yh5.a(kkVar2.getText(), kkVar2.getPaint()));
                    i6++;
                    evaVar2 = evaVar;
                    i3 = 3;
                    str3 = null;
                }
                return;
            case 8:
                bf bfVar2 = (bf) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                long j8 = this.b;
                l5 l5Var = (l5) this.c;
                yf7 yf7Var = (yf7) this.f;
                try {
                    bfVar2.dismiss();
                } catch (Exception e3) {
                    xc4.g(e3, true);
                }
                if (tLObject4 != null) {
                    nsd nsdVar = (nsd) tLObject4;
                    mx5.B1 = nsdVar.peers;
                    mx5.D1 = j8;
                    mx5.C1 = SystemClock.elapsedRealtime();
                    int i8 = l5Var.a;
                    mx5.E1 = i8;
                    rd7.w1(i8).h4(nsdVar.chats, false);
                    rd7.w1(l5Var.a).o4(nsdVar.users, false);
                    yf7Var.o(nsdVar.peers.size() == 1);
                    return;
                }
                return;
            case 9:
                rd7 rd7Var2 = (rd7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                long j9 = this.b;
                od7 od7Var = (od7) this.c;
                Integer num = (Integer) this.f;
                if (arrayList6 == null) {
                    rd7Var2.y1.l(j9);
                    return;
                }
                rd7Var2.getClass();
                od7Var.c = SystemClock.elapsedRealtime();
                od7Var.d = false;
                od7Var.a = arrayList6;
                od7Var.b = num;
                rd7Var2.getNotificationCenter().k(15, Long.valueOf(j9), arrayList6);
                return;
            case 10:
                rd7 rd7Var3 = (rd7) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                long j10 = this.b;
                wod wodVar = (wod) this.c;
                cce cceVar = (cce) this.f;
                if (tLObject5 instanceof xod) {
                    xod xodVar = (xod) tLObject5;
                    rd7Var3.Y4.k(j10, xodVar);
                    rd7Var3.getNotificationCenter().k(jq7.n3, Long.valueOf(j10));
                    rd7Var3.M4(j10, xodVar);
                    return;
                }
                if ((tLObject5 instanceof yod) && wodVar == null && cceVar.hash == 0) {
                    xod xodVar2 = new xod();
                    rd7Var3.Y4.k(j10, xodVar2);
                    rd7Var3.getNotificationCenter().k(jq7.n3, Long.valueOf(j10));
                    rd7Var3.M4(j10, xodVar2);
                    return;
                }
                return;
            case 11:
                rd7 rd7Var4 = (rd7) this.d;
                bvb bvbVar = (bvb) this.e;
                TLObject tLObject6 = (TLObject) this.c;
                long j11 = this.b;
                bm1 bm1Var = (bm1) this.f;
                boolean z3 = bvbVar == null && (dja.b(xfb.b, tLObject6) || dja.b(xfb.a, tLObject6));
                if (z3) {
                    SharedPreferences.Editor edit = rd7Var4.c4.edit();
                    rd7Var4.i4(edit, j11, false);
                    edit.putBoolean("dialog_bar_archived" + j11, false);
                    edit.apply();
                    rd7Var4.getNotificationCenter().k(3, new Object[0]);
                    rd7Var4.getNotificationCenter().k(82, Long.valueOf(j11));
                    rd7Var4.l3(rd7Var4.b2(Long.valueOf(j11)), null, true);
                }
                bm1Var.a(Boolean.valueOf(z3), bvbVar);
                return;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) this.d;
                vp6 vp6Var = (vp6) this.e;
                long j12 = this.b;
                String str8 = (String) this.c;
                Bitmap bitmap = (Bitmap) this.f;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (vp6Var.g != null) {
                    try {
                        new File(vp6Var.g).delete();
                    } catch (Exception e4) {
                        xc4.g(e4, true);
                    }
                }
                vp6Var.d = j12;
                vp6Var.g = str8;
                vp6Var.e = null;
                vp6Var.f = null;
                photoViewer.s5.b.setLoading(false);
                qf8 qf8Var = photoViewer.d;
                if (qf8Var != null) {
                    qf8Var.X(photoViewer.R4);
                }
                ae8 ae8Var = photoViewer.k1;
                if (ae8Var != null) {
                    ae8Var.setImage(bitmap);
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
                pm.r(profileActivity.M5);
                for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                    ((i0d) arrayList7.get(i9)).pinned = zArr2[i9];
                }
                profileActivity.getMessagesController().S1().q0(j13, arrayList7, false);
                return;
            case 14:
                u6a u6aVar = (u6a) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                long j14 = this.b;
                Uri uri = (Uri) this.c;
                final q26 q26Var = (q26) this.f;
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                n6a n6aVar = new n6a(u6aVar);
                n6aVar.b = arrayList8;
                n6aVar.j = j14;
                n6aVar.g = u6aVar.getMessagesController().n1(j14);
                HashMap hashMap = new HashMap();
                int size = arrayList8.size();
                int i10 = 0;
                String str9 = "zip";
                while (i10 < size + 1) {
                    Uri uri2 = i10 == 0 ? uri : (Uri) arrayList8.get(i10 - 1);
                    if (uri2 == null || pm.K1(uri2, b4)) {
                        arrayList = arrayList8;
                        i2 = i10;
                        str = str9;
                        if (i2 == 0) {
                            final byte b5 = 0;
                            pm.h3(new Runnable() { // from class: b6a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    q26 q26Var2 = q26Var;
                                    switch (b6) {
                                        case 0:
                                            q26Var2.run(0L);
                                            break;
                                        case 1:
                                            q26Var2.run(0L);
                                            break;
                                        default:
                                            Toast.makeText(a.b, md6.M0(2131748892, null), 0).show();
                                            q26Var2.run(0L);
                                            break;
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        String s = sc4.s(MediaController.w(uri));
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
                                    xc4.g(e, true);
                                } catch (Exception e8) {
                                    e = e8;
                                    xc4.g(e, z2);
                                    file.delete();
                                    if (o != null) {
                                    }
                                    i10 = i2 + 1;
                                    str9 = str;
                                    arrayList8 = arrayList;
                                    b4 = 0;
                                }
                                file.delete();
                                if (o != null) {
                                }
                                i10 = i2 + 1;
                                str9 = str;
                                arrayList8 = arrayList;
                                b4 = 0;
                            } catch (Exception e9) {
                                e = e9;
                                z2 = true;
                                xc4.g(e, z2);
                                file.delete();
                                if (o != null) {
                                }
                                i10 = i2 + 1;
                                str9 = str;
                                arrayList8 = arrayList;
                                b4 = 0;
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
                                    n6aVar.h += length;
                                    if (i2 != 0) {
                                        n6aVar.f.add(o);
                                    } else {
                                        if (length > 33554432) {
                                            file2.delete();
                                            final byte b6 = 2;
                                            pm.h3(new Runnable() { // from class: b6a
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b62 = b6;
                                                    q26 q26Var2 = q26Var;
                                                    switch (b62) {
                                                        case 0:
                                                            q26Var2.run(0L);
                                                            break;
                                                        case 1:
                                                            q26Var2.run(0L);
                                                            break;
                                                        default:
                                                            Toast.makeText(a.b, md6.M0(2131748892, null), 0).show();
                                                            q26Var2.run(0L);
                                                            break;
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                        n6aVar.a = o;
                                    }
                                    n6aVar.c.add(o);
                                    hashMap.put(o, n6aVar);
                                }
                            }
                            str = str9;
                            if (i2 == 0) {
                                final byte b7 = 1;
                                pm.h3(new Runnable() { // from class: b6a
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b7;
                                        q26 q26Var2 = q26Var;
                                        switch (b62) {
                                            case 0:
                                                q26Var2.run(0L);
                                                break;
                                            case 1:
                                                q26Var2.run(0L);
                                                break;
                                            default:
                                                Toast.makeText(a.b, md6.M0(2131748892, null), 0).show();
                                                q26Var2.run(0L);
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
                    b4 = 0;
                }
                pm.h3(new sa7((Object) u6aVar, (Object) hashMap, j14, (Object) n6aVar, (Object) q26Var, (byte) 15));
                return;
            case 15:
                u6a u6aVar2 = (u6a) this.d;
                HashMap hashMap2 = (HashMap) this.e;
                long j15 = this.b;
                n6a n6aVar2 = (n6a) this.c;
                q26 q26Var2 = (q26) this.f;
                u6aVar2.y.putAll(hashMap2);
                u6aVar2.H.k(j15, n6aVar2);
                u6aVar2.getFileLoader().j0(n6aVar2.a, false, true, 0L, 67108864, true);
                u6aVar2.getNotificationCenter().k(jq7.x1, Long.valueOf(j15));
                q26Var2.run(j15);
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    return;
                } catch (Throwable th9) {
                    xc4.g(th9, true);
                    return;
                }
            case 16:
                bta btaVar = (bta) this.d;
                o11 o11Var = (o11) this.e;
                TLObject tLObject7 = (TLObject) this.c;
                long j16 = this.b;
                bvb bvbVar2 = (bvb) this.f;
                o11Var.c(false);
                if (!dja.b(xfb.b, tLObject7)) {
                    if (bvbVar2 != null) {
                        btaVar.j().f0(bvbVar2, false);
                        return;
                    } else {
                        btaVar.j().t(md6.M0(2131743230, null), null).k(false);
                        return;
                    }
                }
                int i11 = btaVar.a;
                if (j16 >= 0) {
                    x8d c2 = rd7.w1(i11).c2(j16);
                    if (c2 != null) {
                        int max = Math.max(0, c2.stargifts_count - 1);
                        c2.stargifts_count = max;
                        if (max <= 0) {
                            c2.flags2 &= -257;
                        }
                    }
                } else {
                    nlb P0 = rd7.w1(i11).P0(-j16);
                    if (P0 != null) {
                        int max2 = Math.max(0, P0.stargifts_count - 1);
                        P0.stargifts_count = max2;
                        if (max2 <= 0) {
                            P0.flags2 &= -262145;
                        }
                    }
                }
                btc btcVar2 = btaVar.C2;
                int i12 = btaVar.a;
                if (btcVar2 != null) {
                    nva v = nva.v(i12, false);
                    btc btcVar3 = btaVar.C2;
                    if (btcVar3 != null) {
                        eva D = v.D(j16, false);
                        if (D != null) {
                            D.n(btcVar3);
                        }
                        dva dvaVar = (dva) v.K.get(j16);
                        if (dvaVar != null) {
                            ArrayList arrayList9 = dvaVar.e;
                            int size2 = arrayList9.size();
                            boolean z4 = false;
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj = arrayList9.get(i13);
                                i13++;
                                hxc hxcVar = (hxc) obj;
                                eva e10 = dvaVar.e(hxcVar.collection_id);
                                boolean z5 = e10 != null && e10.n(btcVar3);
                                if (!z5) {
                                    z4 = z4;
                                    break;
                                }
                                hxcVar.gifts_count = Math.max(0, hxcVar.gifts_count - 1);
                                z4 = true;
                                if (z5) {
                                    dvaVar.o(hxcVar.collection_id);
                                }
                            }
                            eva evaVar3 = dvaVar.g;
                            if (evaVar3 != null) {
                                evaVar3.n(btcVar3);
                            }
                            if (z4) {
                                dvaVar.j();
                                jq7.f(dvaVar.a).k(jq7.N3, Long.valueOf(dvaVar.b), dvaVar);
                            }
                        }
                    }
                } else {
                    nva.v(i12, false).M(j16);
                }
                btaVar.dismiss();
                pm.h3(new hja((byte) 3));
                return;
            case 17:
                nva nvaVar = (nva) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                n57 n57Var = (n57) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.f;
                int i14 = nvaVar.a;
                if (!(tLObject8 instanceof wnd)) {
                    runnable.run();
                    return;
                }
                wnd wndVar = (wnd) tLObject8;
                rd7.w1(i14).o4(wndVar.users, false);
                rd7.w1(i14).h4(wndVar.chats, false);
                if (wndVar.messages.size() != 1 || !(wndVar.messages.get(0) instanceof lgc) || !(wndVar.messages.get(0).media instanceof yec)) {
                    runnable.run();
                    return;
                } else {
                    n57Var.k = wndVar.messages.get(0);
                    nvaVar.k0(n57Var, j17, runnable, true);
                    return;
                }
            case 18:
                nva nvaVar2 = (nva) this.d;
                qjf qjfVar = (qjf) this.e;
                long j18 = this.b;
                TLObject tLObject9 = (TLObject) this.c;
                h1d h1dVar = (h1d) this.f;
                if (nvaVar2.e) {
                    nvaVar2.e(j18, tLObject9, h1dVar, qjfVar);
                    return;
                } else {
                    nva.c("NO_BALANCE");
                    qjfVar.a(Boolean.FALSE, null);
                    return;
                }
            case 19:
                ProfileActivity profileActivity2 = (ProfileActivity) this.d;
                cwc cwcVar2 = (cwc) this.e;
                SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) this.c;
                long j19 = this.b;
                String str11 = (String) this.f;
                pm.i3(new pua(profileActivity2, b4), 200L);
                d41 b0 = d41.b0(profileActivity2);
                dsb dsbVar2 = cwcVar2.sticker;
                String M0 = md6.M0(2131744526, null);
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = pm.X2(md6.G((int) j19, "StarsGiftCompletedChannelText", str11));
                }
                b0.s(dsbVar2, M0, spannableStringBuilder3).k(false);
                return;
            case 20:
                lva lvaVar = (lva) this.e;
                TLObject tLObject10 = (TLObject) this.c;
                rd7 rd7Var5 = (rd7) this.d;
                bvb bvbVar3 = (bvb) this.f;
                long j20 = this.b;
                lvaVar.getClass();
                if (tLObject10 != null) {
                    Utilities.d.b(new x77(rd7Var5, tLObject10, (byte) 8));
                    return;
                }
                if (bvbVar3 != null) {
                    lvaVar.b.f((int) (-lvaVar.h), lvaVar.c(), lvaVar.g);
                    jq7.f(lvaVar.q.a).k(jq7.q1, Long.valueOf(n57.E0(lvaVar.b.k)), Integer.valueOf(lvaVar.b.j1()), lvaVar.b.k.reactions);
                    if ("BALANCE_TOO_LOW".equals(bvbVar3.text)) {
                        long j21 = lvaVar.a.a;
                        ku1 ku1Var = lvaVar.c;
                        if (j21 >= 0) {
                            str2 = hif.l(ku1Var.getMessagesController().b2(Long.valueOf(lvaVar.a.a)));
                        } else {
                            jlb O0 = ku1Var.getMessagesController().O0(Long.valueOf(-lvaVar.a.a));
                            str2 = O0 == null ? "" : O0.title;
                        }
                        String str12 = str2;
                        Context parentActivity = lvaVar.c.getParentActivity();
                        if (parentActivity == null) {
                            parentActivity = LaunchActivity.N1;
                        }
                        if (parentActivity == null) {
                            parentActivity = a.b;
                        }
                        new dxa(parentActivity, lvaVar.c.getResourceProvider(), j20, 5, str12, new kva(lvaVar, j20, b3), 0L).show();
                    }
                    lvaVar.q.Q(false);
                    lvaVar.q.L();
                    return;
                }
                return;
            case 21:
                fya fyaVar = (fya) this.d;
                long j22 = this.b;
                nva nvaVar3 = (nva) this.e;
                n57 n57Var2 = (n57) this.c;
                ku1 ku1Var2 = (ku1) this.f;
                ha6 ha6Var = fyaVar.K1;
                long j23 = fyaVar.x1;
                if (ha6Var == null) {
                    lva c0 = nvaVar3.c0(n57Var2, ku1Var2, j22, false, true, Long.valueOf(j23));
                    if (c0 != null) {
                        pm.h3(new npa((Object) fyaVar, (Object) c0, (byte) 19));
                        return;
                    }
                    return;
                }
                int intValue = ha6Var.a.f(Long.valueOf(j22)).intValue();
                fyaVar.J1 = intValue;
                if (intValue == Integer.MIN_VALUE) {
                    fyaVar.dismiss();
                    return;
                } else {
                    pm.h3(new pxa(fyaVar, b4));
                    return;
                }
            case 22:
                fcf fcfVar = (fcf) this.d;
                boolean[] zArr3 = (boolean[]) this.e;
                yba ybaVar = (yba) this.c;
                ar6 ar6Var = (ar6) this.f;
                long j24 = this.b;
                if (zArr3[0]) {
                    return;
                }
                ybaVar.run();
                ar6Var.run();
                fcfVar.U(j24, false);
                return;
            case 23:
                a();
                return;
            case 24:
                fcf fcfVar2 = (fcf) this.d;
                bcf bcfVar = (bcf) this.e;
                TLObject tLObject11 = (TLObject) this.c;
                bvb bvbVar4 = (bvb) this.f;
                long j25 = this.b;
                synchronized (fcfVar2) {
                    arrayList2 = bcfVar.b;
                    arrayList3 = bcfVar.c;
                }
                if (tLObject11 instanceof upd) {
                    ArrayList<prc> arrayList10 = ((upd) tLObject11).result;
                    int min = Math.min(arrayList3.size(), arrayList10.size());
                    for (int i15 = 0; i15 < min; i15++) {
                        ((sjf) arrayList3.get(i15)).a((Integer) arrayList2.get(i15), arrayList10.get(i15), bcfVar.d);
                    }
                } else {
                    if (bvbVar4 != null) {
                        if ("TO_LANG_INVALID".equals(bvbVar4.text)) {
                            fcfVar2.U(j25, false);
                            jq7.e().k(jq7.Y4, 1, md6.M0(2131743297, null));
                        } else if ("QUOTA_EXCEEDED".equals(bvbVar4.text)) {
                            jq7.e().k(jq7.Y4, 1, md6.M0(2131743298, null));
                        }
                    }
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        ((sjf) arrayList3.get(i16)).a((Integer) arrayList2.get(i16), null, bcfVar.d);
                    }
                }
                synchronized (fcfVar2) {
                    for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                        fcfVar2.H.remove(arrayList2.get(i17));
                    }
                }
                return;
            default:
                boolean[] zArr4 = (boolean[]) this.d;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.e;
                int[] iArr = (int[]) this.c;
                r9g r9gVar = (r9g) this.f;
                long j26 = this.b;
                if (zArr4[0]) {
                    return;
                }
                zArr4[0] = true;
                connectionsManager.cancelRequest(iArr[0], true);
                r9gVar.b(3, null, j26);
                return;
        }
    }

    public /* synthetic */ sa7(nu0 nu0Var, bf bfVar, TLObject tLObject, long j, xjf xjfVar) {
        this.a = (byte) 1;
        this.d = nu0Var;
        this.e = bfVar;
        this.f = tLObject;
        this.b = j;
        this.c = xjfVar;
    }

    public /* synthetic */ sa7(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ sa7(Object obj, Object obj2, long j, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.c = obj3;
        this.f = obj4;
    }

    public /* synthetic */ sa7(Object obj, Object obj2, Object obj3, long j, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.b = j;
        this.f = obj4;
    }

    public /* synthetic */ sa7(Object obj, Object obj2, Object obj3, Object obj4, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
        this.b = j;
    }
}
