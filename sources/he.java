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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class he implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ he(int i, Object obj, byte b) {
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
                oa6 oa6Var = (oa6) obj;
                ArrayList v = jx2.r(i10).v(11);
                String M0 = qf6.M0(2131751198, null);
                if (v != null && !v.isEmpty()) {
                    int i11 = 0;
                    while (true) {
                        if (i11 < v.size()) {
                            if (v.get(i11) instanceof TLRPC.TL_privacyValueAllowContacts) {
                                M0 = qf6.M0(2131751198, null);
                            } else {
                                if ((v.get(i11) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i11) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                                    M0 = qf6.M0(2131751199, null);
                                }
                                i11++;
                            }
                        }
                    }
                }
                oa6Var.setText(pl.G2(pl.P2(M0, -1, 0, new af(v, (byte) 0), null), true, pl.M(2.6666667f), pl.M(0.66f)));
                break;
            case 1:
                es7.f(i10).k(4, new Object[0]);
                pl.f3(new cf((gj7) obj, (byte) 1), 250L);
                break;
            case 2:
                ah7.s1(i10).e3(0, ((TLRPC.Chat) obj).id, true);
                break;
            case 3:
                ((d10) obj).b.onAudioFocusChange(i10);
                break;
            case 4:
                m40 m40Var = (m40) ((bj2) obj).c;
                String str = hic.a;
                kx4 kx4Var = ((p84) m40Var).a.C;
                o84 o84Var = new o84(i10);
                kx4Var.getClass();
                v2f.p(Looper.myLooper() == ((tmb) kx4Var.c).a.getLooper());
                kx4Var.a++;
                kx4Var.m(new x30(kx4Var, o84Var, (byte) 5));
                kx4Var.t(Integer.valueOf(i10));
                break;
            case 5:
                File file2 = (File) obj;
                Set set = r70.a;
                long currentTimeMillis = System.currentTimeMillis();
                if (e21.a) {
                    ve4.b("checkKeepMedia start task");
                }
                ArrayList arrayList = new ArrayList();
                int i12 = 0;
                boolean z3 = false;
                while (i12 < 4) {
                    if (ygc.h(i12).o()) {
                        v61 v61Var = ygc.h(i12).getMessagesController().k4;
                        arrayList.add(v61Var);
                        if (v61Var.e().size() > 0) {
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
                    int i14 = mka.q().getInt(ep9.j(i13, "keep_media_type_"), v61.b(i13));
                    iArr[i13] = i14;
                    if (i14 != 2) {
                        z4 = false;
                    }
                    long a = v61.a(i14);
                    if (a < j6) {
                        j6 = a;
                    }
                }
                if (z3) {
                    z4 = false;
                }
                SparseArray h = dr5.z().h();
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
                                            arrayList2.add(new u61(listFiles[i18]));
                                        }
                                    }
                                }
                                for (int i19 = 0; i19 < arrayList.size(); i19++) {
                                    ((v61) arrayList.get(i19)).g(arrayList2);
                                }
                                int i20 = 0;
                                while (i20 < arrayList2.size()) {
                                    u61 u61Var = (u61) arrayList2.get(i20);
                                    boolean z5 = u61Var.d;
                                    File file3 = u61Var.a;
                                    try {
                                        if (z5) {
                                            j4 = v61.a(iArr[i4]);
                                            j2 = currentTimeMillis;
                                        } else {
                                            j2 = currentTimeMillis;
                                            int i21 = u61Var.b;
                                            if (i21 == 2) {
                                                continue;
                                            } else {
                                                if (i21 >= 0) {
                                                    j3 = v61.a(i21);
                                                } else {
                                                    int i22 = u61Var.c;
                                                    if (i22 >= 0) {
                                                        j3 = v61.a(iArr[i22]);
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
                                                if (e21.a) {
                                                    i16++;
                                                    j7 += file3.length();
                                                }
                                                file3.delete();
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                            }
                                        }
                                        i20++;
                                        currentTimeMillis = j2;
                                    } catch (Throwable th) {
                                        th = th;
                                        i5 = 1;
                                        ve4.g(th, true);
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
                                ve4.g(th, true);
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
                int i24 = mka.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID);
                if (i24 != Integer.MAX_VALUE) {
                    long j9 = i24 == i23 ? 314572800L : (i24 << 20) * 1000;
                    long j10 = 0;
                    for (int i25 = 0; i25 < h.size(); i25++) {
                        j10 += Utilities.getDirSize(((File) h.valueAt(i25)).getAbsolutePath(), 0, true);
                    }
                    if (j10 > j9) {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i26 = 0; i26 < h.size(); i26++) {
                            r70.a((File) h.valueAt(i26), arrayList3);
                        }
                        for (int i27 = 0; i27 < arrayList.size(); i27++) {
                            ((v61) arrayList.get(i27)).g(arrayList3);
                        }
                        Collections.sort(arrayList3, new ta((byte) 4));
                        j = 0;
                        int i28 = 0;
                        i2 = 0;
                        i3 = 0;
                        while (true) {
                            if (i28 < arrayList3.size()) {
                                if (((q70) arrayList3.get(i28)).b == 2) {
                                    i = i16;
                                } else {
                                    i = i16;
                                    if (((q70) arrayList3.get(i28)).e <= 0) {
                                        i2++;
                                    } else {
                                        long length = ((q70) arrayList3.get(i28)).a.length();
                                        j10 -= length;
                                        i3++;
                                        j += length;
                                        try {
                                            ((q70) arrayList3.get(i28)).a.delete();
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
                                ve4.g(th4, true);
                            }
                        }
                        ah7.e1().edit().putInt("lastKeepMediaCheckTime", mka.F).apply();
                        if (!e21.a) {
                            ve4.b("checkKeepMedia task end time " + (System.currentTimeMillis() - j8) + " auto deleted info: files " + i + " size " + pl.j0(j7, false, false) + "   deleted by size limit info: files " + i3 + " size " + pl.j0(j, false, false) + " unknownTimeFiles " + i2);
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
                ah7.e1().edit().putInt("lastKeepMediaCheckTime", mka.F).apply();
                if (!e21.a) {
                }
                break;
            case 6:
                ((u70) ((ls9) obj).b).a0(i10, true);
                break;
            case 7:
                ((y70) obj).u(i10);
                break;
            case 8:
                he0 he0Var = (he0) obj;
                if (he0Var.b) {
                    qic qicVar = he0Var.d;
                    if (qicVar != null) {
                        qicVar.a(Boolean.valueOf(i10 < 300));
                        try {
                            he0Var.a.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    he0Var.c = true;
                    int max = Math.max(50, i10 - 100);
                    pl.f3(new he((Object) he0Var, max, (byte) 8), max);
                    break;
                }
                break;
            case 9:
                qd[] qdVarArr = (qd[]) obj;
                qd qdVar = qdVarArr[0];
                if (qdVar != null) {
                    try {
                        qdVar.setOnCancelListener(new i11(i10, z ? 1 : 0));
                        qdVarArr[0].show();
                        break;
                    } catch (Exception unused3) {
                        return;
                    }
                }
                break;
            case 10:
                uc1 uc1Var = (uc1) obj;
                gk5 gk5Var = uc1Var.d1;
                if (uc1Var.b1 != i10) {
                    uc1Var.setTimer(i10);
                    qic qicVar2 = uc1Var.r1;
                    if (qicVar2 != null) {
                        qicVar2.a(Integer.valueOf(i10));
                    }
                    if (i10 == 0) {
                        U2 = qf6.M0(uc1Var.q1 ? 2131743764 : 2131743769, null);
                        gk5Var.h = uc1Var.getMeasuredWidth();
                        gk5Var.q(false);
                        gk5Var.n(13.0f, 4.0f, 10.0f, 4.0f);
                        gk5Var.f0 = pl.M(0.0f);
                        gk5Var.e0 = -pl.M(1.0f);
                    } else if (i10 == Integer.MAX_VALUE) {
                        U2 = qf6.M0(uc1Var.q1 ? 2131743763 : 2131743768, null);
                        gk5Var.h = uc1Var.getMeasuredWidth();
                        gk5Var.q(false);
                        gk5Var.n(13.0f, 4.0f, 10.0f, 4.0f);
                        gk5Var.f0 = pl.M(0.0f);
                        gk5Var.e0 = -pl.M(1.0f);
                    } else if (i10 > 0) {
                        U2 = pl.U2(qf6.G(i10, uc1Var.q1 ? "TimerPeriodVideoSetSeconds" : "TimerPeriodPhotoSetSeconds", new Object[0]));
                        gk5Var.q(true);
                        gk5Var.h = gk5.a(U2, gk5Var.getTextPaint());
                        gk5Var.n(12.0f, 7.0f, 11.0f, 7.0f);
                        gk5Var.f0 = pl.M(2.0f);
                        gk5Var.e0 = 0.0f;
                    }
                    gk5Var.setTranslationY(((-Math.min(pl.M(34.0f), uc1Var.getEditTextHeight())) - pl.M(14.0f)) * (uc1Var instanceof sg8 ? -1.0f : 1.0f));
                    gk5Var.u(U2);
                    l79 l79Var = new l79(i10 > 0 ? R.raw.fire_on : R.raw.fire_off, pl.M(34.0f), pl.M(34.0f));
                    l79Var.start();
                    gk5Var.m(l79Var);
                    gk5Var.w();
                    uc1Var.o1 = false;
                    pl.r(uc1Var.p1);
                    uc1Var.invalidate();
                    break;
                }
                break;
            case 11:
                ((wc1) obj).a(Integer.valueOf(i10));
                break;
            case 12:
                ((wc1) obj).a(Integer.valueOf(i10));
                break;
            case 13:
                ((fk1) obj).f.c(i10);
                break;
            case 14:
                cw1 cw1Var = ((er1) obj).g;
                if (cw1Var.pc == i10) {
                    cw1Var.hb();
                    break;
                }
                break;
            case 15:
                ((lr1) obj).a.k(this.b, 0, true, 0, true, 0);
                break;
            case 16:
                cw1 cw1Var2 = ((fr1) obj).g;
                if (cw1Var2.pc == i10) {
                    cw1Var2.hb();
                    break;
                }
                break;
            case 17:
                cw1 cw1Var3 = ((er1) obj).g;
                if (cw1Var3.pc == i10) {
                    cw1Var3.hb();
                    break;
                }
                break;
            case 18:
                cw1 cw1Var4 = ((fr1) obj).g;
                if (cw1Var4.pc == i10) {
                    cw1Var4.hb();
                    break;
                }
                break;
            case 19:
                cw1 cw1Var5 = ((fr1) obj).g;
                if (cw1Var5.pc == i10) {
                    cw1Var5.hb();
                    break;
                }
                break;
            case 20:
                cw1 cw1Var6 = ((qu1) obj).H0;
                cw1Var6.C0.g1(i10, cw1Var6.O4);
                break;
            case 21:
                i6 = ((e) ((mv1) obj).a).currentAccount;
                ConnectionsManager.getInstance(i6).cancelRequest(i10, true);
                break;
            case 22:
                ((rtc) obj).a(Integer.valueOf(i10));
                break;
            case 23:
                ((rtc) obj).a(Integer.valueOf(i10));
                break;
            case 24:
                zc4 zc4Var = (zc4) obj;
                String i29 = wc4.i(i10);
                if (i29 != null) {
                    wc4.e.postRunnable(new pc4(i29, zc4Var, z2 ? 1 : 0));
                    break;
                }
                break;
            case 25:
                p72 p72Var = (p72) obj;
                UndoView undoView = p72Var.Q.N;
                if (i10 == p72Var.P && undoView.isShown()) {
                    undoView.d(1, true);
                    break;
                }
                break;
            case 26:
                if9 if9Var = (if9) obj;
                if9Var.getClass();
                try {
                    ((xr1) if9Var.b).scrollBy(0, i10);
                    break;
                } catch (Throwable th5) {
                    ve4.g(th5, true);
                    return;
                }
            case 27:
                md2 md2Var = ((yc2) obj).a;
                int i30 = md2Var.Q5;
                if (i10 == i30) {
                    up0 up0Var = (up0) md2Var.L5.get(i30);
                    if (up0Var != null) {
                        fg0 fg0Var = up0Var.s;
                        if (fg0Var != null) {
                            fg0Var.setState(StateSet.NOTHING);
                        }
                        up0Var.c(false);
                        if (!md2Var.T5.r1) {
                            if (up0Var.j != null) {
                                md2Var.o();
                            } else if (up0Var.i != null) {
                                md2Var.o();
                                gd2 gd2Var = md2Var.ib;
                                if (gd2Var != null) {
                                    gd2Var.l0(md2Var, up0Var.i);
                                }
                            }
                        }
                    }
                    md2Var.Q5 = -1;
                    md2Var.r2();
                    break;
                }
                break;
            case 28:
                ConnectionsManager.lambda$onUpdateConfig$21(i10, (TLRPC.TL_config) obj);
                break;
            default:
                ly0 ly0Var = (ly0) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    ly0Var.dismiss();
                    PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "create_bot");
                    premiumPreviewFragment.setCurrentAccount(i10);
                    S.presentFragment(premiumPreviewFragment);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ he(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
