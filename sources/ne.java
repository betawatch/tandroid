// default package

import android.os.Looper;
import android.util.SparseArray;
import android.util.StateSet;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ne implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ne(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:329:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0523  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        long j;
        int i2;
        int i3;
        File file;
        int i4;
        long j2;
        int i5;
        long j3;
        long j4;
        long j5;
        CharSequence U2;
        int i6;
        byte b = this.a;
        int i7 = 3;
        int i8 = 4;
        int i9 = 1;
        boolean z = false;
        boolean z2 = false;
        int i10 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                db6 db6Var = (db6) obj;
                ArrayList v = nx2.r(i10).v(11);
                String M0 = fg6.M0(2131751199, null);
                if (v != null && !v.isEmpty()) {
                    int i11 = 0;
                    while (true) {
                        if (i11 < v.size()) {
                            if (v.get(i11) instanceof TLRPC.TL_privacyValueAllowContacts) {
                                M0 = fg6.M0(2131751199, null);
                            } else {
                                if ((v.get(i11) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i11) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                                    M0 = fg6.M0(2131751200, null);
                                }
                                i11++;
                            }
                        }
                    }
                }
                db6Var.setText(ul.G2(ul.P2(M0, -1, 0, new gf(v, (byte) 0), null), true, ul.M(2.6666667f), ul.M(0.66f)));
                break;
            case 1:
                yt7.f(i10).k(4, new Object[0]);
                ul.f3(new jf((xj7) obj, (byte) 1), 250L);
                break;
            case 2:
                qh7.s1(i10).e3(0, ((TLRPC.Chat) obj).id, true);
                break;
            case 3:
                ((i10) obj).b.onAudioFocusChange(i10);
                break;
            case 4:
                r40 r40Var = (r40) ((fj2) obj).c;
                String str = dkc.a;
                yx4 yx4Var = ((s84) r40Var).a.C;
                r84 r84Var = new r84(i10);
                yx4Var.getClass();
                u4f.p(Looper.myLooper() == ((oob) yx4Var.c).a.getLooper());
                yx4Var.a++;
                yx4Var.m(new c40(yx4Var, r84Var, (byte) 5));
                yx4Var.t(Integer.valueOf(i10));
                break;
            case 5:
                File file2 = (File) obj;
                Set set = w70.a;
                long currentTimeMillis = System.currentTimeMillis();
                if (j21.a) {
                    if4.b("checkKeepMedia start task");
                }
                ArrayList arrayList = new ArrayList();
                int i12 = 0;
                boolean z3 = false;
                while (i12 < 4) {
                    if (uic.h(i12).o()) {
                        a71 a71Var = uic.h(i12).getMessagesController().k4;
                        arrayList.add(a71Var);
                        if (a71Var.e().size() > 0) {
                            z3 = true;
                        }
                    }
                    i12++;
                    z3 = z3;
                }
                int[] iArr = new int[4];
                boolean z4 = true;
                long j6 = Long.MAX_VALUE;
                for (int i13 = 0; i13 < 4; i13++) {
                    int i14 = fma.q().getInt(to9.k(i13, "keep_media_type_"), a71.b(i13));
                    iArr[i13] = i14;
                    if (i14 != 2) {
                        z4 = false;
                    }
                    long a = a71.a(i14);
                    if (a < j6) {
                        j6 = a;
                    }
                }
                if (z3) {
                    z4 = false;
                }
                SparseArray h = rr5.z().h();
                long j7 = 0;
                int i15 = 0;
                int i16 = 0;
                while (i15 < h.size()) {
                    if (z4 && (h.keyAt(i15) == i9 || h.keyAt(i15) == i7)) {
                        i4 = i7;
                        j2 = currentTimeMillis;
                        i5 = i9;
                    } else {
                        int i17 = h.keyAt(i15) == i8 ? i9 : 0;
                        try {
                            File[] listFiles = ((File) h.valueAt(i15)).listFiles();
                            i4 = i7;
                            try {
                                ArrayList arrayList2 = new ArrayList();
                                if (listFiles != null) {
                                    for (int i18 = 0; i18 < listFiles.length; i18++) {
                                        if (!listFiles[i18].isDirectory() && !set.contains(listFiles[i18].getAbsolutePath())) {
                                            arrayList2.add(new z61(listFiles[i18]));
                                        }
                                    }
                                }
                                for (int i19 = 0; i19 < arrayList.size(); i19++) {
                                    ((a71) arrayList.get(i19)).g(arrayList2);
                                }
                                int i20 = 0;
                                while (i20 < arrayList2.size()) {
                                    z61 z61Var = (z61) arrayList2.get(i20);
                                    boolean z5 = z61Var.d;
                                    File file3 = z61Var.a;
                                    try {
                                        if (z5) {
                                            j4 = a71.a(iArr[i4]);
                                            j2 = currentTimeMillis;
                                        } else {
                                            j2 = currentTimeMillis;
                                            int i21 = z61Var.b;
                                            if (i21 == 2) {
                                                continue;
                                            } else {
                                                if (i21 >= 0) {
                                                    j3 = a71.a(i21);
                                                } else {
                                                    int i22 = z61Var.c;
                                                    if (i22 >= 0) {
                                                        j3 = a71.a(iArr[i22]);
                                                    } else if (i17 == 0) {
                                                        j3 = j6;
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                                if (j3 != Long.MAX_VALUE) {
                                                    j4 = j3;
                                                } else {
                                                    continue;
                                                }
                                            }
                                            i20++;
                                            currentTimeMillis = j2;
                                        }
                                        long lastUsageFileTime = Utilities.getLastUsageFileTime(file3.getAbsolutePath());
                                        if (lastUsageFileTime > 316000000 && lastUsageFileTime < j5 && !set.contains(file3.getPath())) {
                                            try {
                                                if (j21.a) {
                                                    i16++;
                                                    j7 += file3.length();
                                                }
                                                file3.delete();
                                            } catch (Exception e) {
                                                if4.g(e, true);
                                            }
                                        }
                                        i20++;
                                        currentTimeMillis = j2;
                                    } catch (Throwable th) {
                                        th = th;
                                        i5 = 1;
                                        if4.g(th, true);
                                        i15++;
                                        i9 = i5;
                                        i7 = i4;
                                        currentTimeMillis = j2;
                                        i8 = 4;
                                    }
                                    j5 = i10 - j4;
                                }
                                j2 = currentTimeMillis;
                                i5 = 1;
                            } catch (Throwable th2) {
                                th = th2;
                                j2 = currentTimeMillis;
                                i5 = 1;
                                if4.g(th, true);
                                i15++;
                                i9 = i5;
                                i7 = i4;
                                currentTimeMillis = j2;
                                i8 = 4;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            i4 = i7;
                        }
                    }
                    i15++;
                    i9 = i5;
                    i7 = i4;
                    currentTimeMillis = j2;
                    i8 = 4;
                }
                long j8 = currentTimeMillis;
                int i23 = i9;
                int i24 = fma.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID);
                if (i24 != Integer.MAX_VALUE) {
                    long j9 = i24 == i23 ? 314572800L : (i24 << 20) * 1000;
                    long j10 = 0;
                    for (int i25 = 0; i25 < h.size(); i25++) {
                        j10 += Utilities.getDirSize(((File) h.valueAt(i25)).getAbsolutePath(), 0, true);
                    }
                    if (j10 > j9) {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i26 = 0; i26 < h.size(); i26++) {
                            w70.a((File) h.valueAt(i26), arrayList3);
                        }
                        for (int i27 = 0; i27 < arrayList.size(); i27++) {
                            ((a71) arrayList.get(i27)).g(arrayList3);
                        }
                        Collections.sort(arrayList3, new va((byte) 4));
                        j = 0;
                        int i28 = 0;
                        i2 = 0;
                        i3 = 0;
                        while (true) {
                            if (i28 < arrayList3.size()) {
                                if (((v70) arrayList3.get(i28)).b == 2) {
                                    i = i16;
                                } else {
                                    i = i16;
                                    if (((v70) arrayList3.get(i28)).e <= 0) {
                                        i2++;
                                    } else {
                                        long length = ((v70) arrayList3.get(i28)).a.length();
                                        j10 -= length;
                                        i3++;
                                        j += length;
                                        try {
                                            ((v70) arrayList3.get(i28)).a.delete();
                                        } catch (Exception unused) {
                                        }
                                        if (j10 >= j9) {
                                        }
                                    }
                                }
                                i28++;
                                i16 = i;
                            } else {
                                i = i16;
                            }
                        }
                        file = new File(file2, "acache");
                        if (file.exists()) {
                            try {
                                Utilities.clearDir(file.getAbsolutePath(), 0, i10 - 86400, false);
                            } catch (Throwable th4) {
                                if4.g(th4, true);
                            }
                        }
                        qh7.e1().edit().putInt("lastKeepMediaCheckTime", fma.G).apply();
                        if (!j21.a) {
                            if4.b("checkKeepMedia task end time " + (System.currentTimeMillis() - j8) + " auto deleted info: files " + i + " size " + ul.j0(j7, false, false) + "   deleted by size limit info: files " + i3 + " size " + ul.j0(j, false, false) + " unknownTimeFiles " + i2);
                            break;
                        }
                    }
                }
                i = i16;
                j = 0;
                i2 = 0;
                i3 = 0;
                file = new File(file2, "acache");
                if (file.exists()) {
                }
                qh7.e1().edit().putInt("lastKeepMediaCheckTime", fma.G).apply();
                if (!j21.a) {
                }
                break;
            case 6:
                ((z70) ((bu9) obj).b).a0(i10, true);
                break;
            case 7:
                ((d80) obj).u(i10);
                break;
            case 8:
                me0 me0Var = (me0) obj;
                if (me0Var.b) {
                    mkc mkcVar = me0Var.d;
                    if (mkcVar != null) {
                        mkcVar.a(Boolean.valueOf(i10 < 300));
                        try {
                            me0Var.a.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    me0Var.c = true;
                    int max = Math.max(50, i10 - 100);
                    ul.f3(new ne((Object) me0Var, max, (byte) 8), max);
                    break;
                }
                break;
            case 9:
                wd[] wdVarArr = (wd[]) obj;
                wd wdVar = wdVarArr[0];
                if (wdVar != null) {
                    try {
                        wdVar.setOnCancelListener(new n11(i10, z ? 1 : 0));
                        wdVarArr[0].show();
                        break;
                    } catch (Exception unused3) {
                        return;
                    }
                }
                break;
            case 10:
                zc1 zc1Var = (zc1) obj;
                uk5 uk5Var = zc1Var.d1;
                if (zc1Var.b1 != i10) {
                    zc1Var.setTimer(i10);
                    mkc mkcVar2 = zc1Var.r1;
                    if (mkcVar2 != null) {
                        mkcVar2.a(Integer.valueOf(i10));
                    }
                    if (i10 == 0) {
                        U2 = fg6.M0(zc1Var.q1 ? 2131743723 : 2131743728, null);
                        uk5Var.h = zc1Var.getMeasuredWidth();
                        uk5Var.q(false);
                        uk5Var.n(13.0f, 4.0f, 10.0f, 4.0f);
                        uk5Var.f0 = ul.M(0.0f);
                        uk5Var.e0 = -ul.M(1.0f);
                    } else if (i10 == Integer.MAX_VALUE) {
                        U2 = fg6.M0(zc1Var.q1 ? 2131743722 : 2131743727, null);
                        uk5Var.h = zc1Var.getMeasuredWidth();
                        uk5Var.q(false);
                        uk5Var.n(13.0f, 4.0f, 10.0f, 4.0f);
                        uk5Var.f0 = ul.M(0.0f);
                        uk5Var.e0 = -ul.M(1.0f);
                    } else if (i10 > 0) {
                        U2 = ul.U2(fg6.G(i10, zc1Var.q1 ? "TimerPeriodVideoSetSeconds" : "TimerPeriodPhotoSetSeconds", new Object[0]));
                        uk5Var.q(true);
                        uk5Var.h = uk5.a(U2, uk5Var.getTextPaint());
                        uk5Var.n(12.0f, 7.0f, 11.0f, 7.0f);
                        uk5Var.f0 = ul.M(2.0f);
                        uk5Var.e0 = 0.0f;
                    }
                    uk5Var.setTranslationY(((-Math.min(ul.M(34.0f), zc1Var.getEditTextHeight())) - ul.M(14.0f)) * (zc1Var instanceof gi8 ? -1.0f : 1.0f));
                    uk5Var.u(U2);
                    d99 d99Var = new d99(i10 > 0 ? R.raw.fire_on : R.raw.fire_off, ul.M(34.0f), ul.M(34.0f));
                    d99Var.start();
                    uk5Var.m(d99Var);
                    uk5Var.w();
                    zc1Var.o1 = false;
                    ul.r(zc1Var.p1);
                    zc1Var.invalidate();
                    break;
                }
                break;
            case 11:
                ((bd1) obj).a(Integer.valueOf(i10));
                break;
            case 12:
                ((bd1) obj).a(Integer.valueOf(i10));
                break;
            case 13:
                ((kk1) obj).f.c(i10);
                break;
            case 14:
                gw1 gw1Var = ((jr1) obj).g;
                if (gw1Var.uc == i10) {
                    gw1Var.hb();
                    break;
                }
                break;
            case 15:
                ((qr1) obj).a.k(this.b, 0, true, 0, true, 0);
                break;
            case 16:
                gw1 gw1Var2 = ((kr1) obj).g;
                if (gw1Var2.uc == i10) {
                    gw1Var2.hb();
                    break;
                }
                break;
            case 17:
                gw1 gw1Var3 = ((jr1) obj).g;
                if (gw1Var3.uc == i10) {
                    gw1Var3.hb();
                    break;
                }
                break;
            case 18:
                gw1 gw1Var4 = ((kr1) obj).g;
                if (gw1Var4.uc == i10) {
                    gw1Var4.hb();
                    break;
                }
                break;
            case 19:
                gw1 gw1Var5 = ((kr1) obj).g;
                if (gw1Var5.uc == i10) {
                    gw1Var5.hb();
                    break;
                }
                break;
            case 20:
                gw1 gw1Var6 = ((uu1) obj).n0;
                gw1Var6.C0.g1(i10, gw1Var6.O4);
                break;
            case 21:
                i6 = ((e) ((qv1) obj).a).currentAccount;
                ConnectionsManager.getInstance(i6).cancelRequest(i10, true);
                break;
            case 22:
                ((nvc) obj).a(Integer.valueOf(i10));
                break;
            case 23:
                ((nvc) obj).a(Integer.valueOf(i10));
                break;
            case 24:
                nd4 nd4Var = (nd4) obj;
                String i29 = kd4.i(i10);
                if (i29 != null) {
                    kd4.e.postRunnable(new dd4(i29, nd4Var, z2 ? 1 : 0));
                    break;
                }
                break;
            case 25:
                t72 t72Var = (t72) obj;
                UndoView undoView = t72Var.Q.N;
                if (i10 == t72Var.P && undoView.isShown()) {
                    undoView.d(1, true);
                    break;
                }
                break;
            case 26:
                v35 v35Var = (v35) obj;
                v35Var.getClass();
                try {
                    ((cs1) v35Var.b).scrollBy(0, i10);
                    break;
                } catch (Throwable th5) {
                    if4.g(th5, true);
                    return;
                }
            case 27:
                qd2 qd2Var = ((cd2) obj).a;
                int i30 = qd2Var.P5;
                if (i10 == i30) {
                    zp0 zp0Var = (zp0) qd2Var.K5.get(i30);
                    if (zp0Var != null) {
                        kg0 kg0Var = zp0Var.s;
                        if (kg0Var != null) {
                            kg0Var.setState(StateSet.NOTHING);
                        }
                        zp0Var.c(false);
                        if (!qd2Var.S5.r1) {
                            if (zp0Var.j != null) {
                                qd2Var.n();
                            } else if (zp0Var.i != null) {
                                qd2Var.n();
                                kd2 kd2Var = qd2Var.hb;
                                if (kd2Var != null) {
                                    kd2Var.k0(qd2Var, zp0Var.i);
                                }
                            }
                        }
                    }
                    qd2Var.P5 = -1;
                    qd2Var.q2();
                    break;
                }
                break;
            case 28:
                ConnectionsManager.lambda$onUpdateConfig$21(i10, (TLRPC.TL_config) obj);
                break;
            default:
                qy0 qy0Var = (qy0) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    qy0Var.dismiss();
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "create_bot");
                    premiumPreviewFragment.setCurrentAccount(i10);
                    S.presentFragment(premiumPreviewFragment);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ne(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
