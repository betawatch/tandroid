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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class be implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ be(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:324:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x050a  */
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
        CharSequence V2;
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
                ce ceVar = (ce) obj;
                if (ceVar.b && ceVar.e == i10) {
                    de deVar = ceVar.j;
                    int i11 = de.k1;
                    deVar.c();
                    break;
                }
                break;
            case 1:
                gd6 gd6Var = (gd6) obj;
                ArrayList v = by2.r(i10).v(11);
                String M0 = ii6.M0(2131751200, null);
                if (v != null && !v.isEmpty()) {
                    int i12 = 0;
                    while (true) {
                        if (i12 < v.size()) {
                            if (v.get(i12) instanceof TLRPC.TL_privacyValueAllowContacts) {
                                M0 = ii6.M0(2131751200, null);
                            } else {
                                if ((v.get(i12) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i12) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                                    M0 = ii6.M0(2131751201, null);
                                }
                                i12++;
                            }
                        }
                    }
                }
                gd6Var.setText(bm.H2(bm.Q2(M0, -1, 0, new nf(v, (byte) 0), null), true, bm.M(2.6666667f), bm.M(0.66f)));
                break;
            case 2:
                sv7.f(i10).k(4, new Object[0]);
                bm.g3(new pf((rl7) obj, (byte) 1), 250L);
                break;
            case 3:
                mj7.s1(i10).e3(0, ((TLRPC.Chat) obj).id, true);
                break;
            case 4:
                ((m10) obj).b.onAudioFocusChange(i10);
                break;
            case 5:
                x40 x40Var = (x40) ((vj2) obj).c;
                String str = pmc.a;
                ry4 ry4Var = ((m94) x40Var).a.C;
                l94 l94Var = new l94(i10);
                ry4Var.getClass();
                m7f.p(Looper.myLooper() == ((crb) ry4Var.c).a.getLooper());
                ry4Var.a++;
                ry4Var.m(new d40(ry4Var, l94Var, (byte) 6));
                ry4Var.t(Integer.valueOf(i10));
                break;
            case 6:
                File file2 = (File) obj;
                Set set = c80.a;
                long currentTimeMillis = System.currentTimeMillis();
                if (o21.a) {
                    cg4.b("checkKeepMedia start task");
                }
                ArrayList arrayList = new ArrayList();
                int i13 = 0;
                boolean z3 = false;
                while (i13 < 4) {
                    if (glc.h(i13).o()) {
                        i71 i71Var = glc.h(i13).getMessagesController().k4;
                        arrayList.add(i71Var);
                        if (i71Var.e().size() > 0) {
                            z3 = true;
                        }
                    }
                    i13++;
                    z3 = z3;
                }
                int[] iArr = new int[4];
                boolean z4 = true;
                long j6 = Long.MAX_VALUE;
                for (int i14 = 0; i14 < 4; i14++) {
                    int i15 = hoa.q().getInt(qs9.j(i14, "keep_media_type_"), i71.b(i14));
                    iArr[i14] = i15;
                    if (i15 != 2) {
                        z4 = false;
                    }
                    long a = i71.a(i15);
                    if (a < j6) {
                        j6 = a;
                    }
                }
                if (z3) {
                    z4 = false;
                }
                SparseArray h = st5.z().h();
                long j7 = 0;
                int i16 = 0;
                int i17 = 0;
                while (i16 < h.size()) {
                    if (z4 && (h.keyAt(i16) == i9 || h.keyAt(i16) == i7)) {
                        i4 = i7;
                        j2 = currentTimeMillis;
                        i5 = i9;
                    } else {
                        int i18 = h.keyAt(i16) == i8 ? i9 : 0;
                        try {
                            File[] listFiles = ((File) h.valueAt(i16)).listFiles();
                            i4 = i7;
                            try {
                                ArrayList arrayList2 = new ArrayList();
                                if (listFiles != null) {
                                    for (int i19 = 0; i19 < listFiles.length; i19++) {
                                        if (!listFiles[i19].isDirectory() && !set.contains(listFiles[i19].getAbsolutePath())) {
                                            arrayList2.add(new h71(listFiles[i19]));
                                        }
                                    }
                                }
                                for (int i20 = 0; i20 < arrayList.size(); i20++) {
                                    ((i71) arrayList.get(i20)).g(arrayList2);
                                }
                                int i21 = 0;
                                while (i21 < arrayList2.size()) {
                                    h71 h71Var = (h71) arrayList2.get(i21);
                                    boolean z5 = h71Var.d;
                                    File file3 = h71Var.a;
                                    try {
                                        if (z5) {
                                            j4 = i71.a(iArr[i4]);
                                            j2 = currentTimeMillis;
                                        } else {
                                            j2 = currentTimeMillis;
                                            int i22 = h71Var.b;
                                            if (i22 == 2) {
                                                continue;
                                            } else {
                                                if (i22 >= 0) {
                                                    j3 = i71.a(i22);
                                                } else {
                                                    int i23 = h71Var.c;
                                                    if (i23 >= 0) {
                                                        j3 = i71.a(iArr[i23]);
                                                    } else if (i18 == 0) {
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
                                            i21++;
                                            currentTimeMillis = j2;
                                        }
                                        long lastUsageFileTime = Utilities.getLastUsageFileTime(file3.getAbsolutePath());
                                        if (lastUsageFileTime > 316000000 && lastUsageFileTime < j5 && !set.contains(file3.getPath())) {
                                            try {
                                                if (o21.a) {
                                                    i17++;
                                                    j7 += file3.length();
                                                }
                                                file3.delete();
                                            } catch (Exception e) {
                                                cg4.g(e, true);
                                            }
                                        }
                                        i21++;
                                        currentTimeMillis = j2;
                                    } catch (Throwable th) {
                                        th = th;
                                        i5 = 1;
                                        cg4.g(th, true);
                                        i16++;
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
                                cg4.g(th, true);
                                i16++;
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
                    i16++;
                    i9 = i5;
                    i7 = i4;
                    currentTimeMillis = j2;
                    i8 = 4;
                }
                long j8 = currentTimeMillis;
                int i24 = i9;
                int i25 = hoa.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID);
                if (i25 != Integer.MAX_VALUE) {
                    long j9 = i25 == i24 ? 314572800L : (i25 << 20) * 1000;
                    long j10 = 0;
                    for (int i26 = 0; i26 < h.size(); i26++) {
                        j10 += Utilities.getDirSize(((File) h.valueAt(i26)).getAbsolutePath(), 0, true);
                    }
                    if (j10 > j9) {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i27 = 0; i27 < h.size(); i27++) {
                            c80.a((File) h.valueAt(i27), arrayList3);
                        }
                        for (int i28 = 0; i28 < arrayList.size(); i28++) {
                            ((i71) arrayList.get(i28)).g(arrayList3);
                        }
                        Collections.sort(arrayList3, new wa((byte) 4));
                        j = 0;
                        int i29 = 0;
                        i2 = 0;
                        i3 = 0;
                        while (true) {
                            if (i29 < arrayList3.size()) {
                                if (((b80) arrayList3.get(i29)).b == 2) {
                                    i = i17;
                                } else {
                                    i = i17;
                                    if (((b80) arrayList3.get(i29)).e <= 0) {
                                        i2++;
                                    } else {
                                        long length = ((b80) arrayList3.get(i29)).a.length();
                                        j10 -= length;
                                        i3++;
                                        j += length;
                                        try {
                                            ((b80) arrayList3.get(i29)).a.delete();
                                        } catch (Exception unused) {
                                        }
                                        if (j10 >= j9) {
                                        }
                                    }
                                }
                                i29++;
                                i17 = i;
                            } else {
                                i = i17;
                            }
                        }
                        file = new File(file2, "acache");
                        if (file.exists()) {
                            try {
                                Utilities.clearDir(file.getAbsolutePath(), 0, i10 - 86400, false);
                            } catch (Throwable th4) {
                                cg4.g(th4, true);
                            }
                        }
                        mj7.e1().edit().putInt("lastKeepMediaCheckTime", hoa.G).apply();
                        if (!o21.a) {
                            cg4.b("checkKeepMedia task end time " + (System.currentTimeMillis() - j8) + " auto deleted info: files " + i + " size " + bm.j0(j7, false, false) + "   deleted by size limit info: files " + i3 + " size " + bm.j0(j, false, false) + " unknownTimeFiles " + i2);
                            break;
                        }
                    }
                }
                i = i17;
                j = 0;
                i2 = 0;
                i3 = 0;
                file = new File(file2, "acache");
                if (file.exists()) {
                }
                mj7.e1().edit().putInt("lastKeepMediaCheckTime", hoa.G).apply();
                if (!o21.a) {
                }
                break;
            case 7:
                ((f80) ((zv9) obj).b).b0(i10, true);
                break;
            case 8:
                ((j80) obj).u(i10);
                break;
            case 9:
                se0 se0Var = (se0) obj;
                if (se0Var.b) {
                    zmc zmcVar = se0Var.d;
                    if (zmcVar != null) {
                        zmcVar.a(Boolean.valueOf(i10 < 300));
                        try {
                            se0Var.a.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    se0Var.c = true;
                    int max = Math.max(50, i10 - 100);
                    bm.g3(new be((Object) se0Var, max, (byte) 9), max);
                    break;
                }
                break;
            case 10:
                de[] deVarArr = (de[]) obj;
                de deVar2 = deVarArr[0];
                if (deVar2 != null) {
                    try {
                        deVar2.setOnCancelListener(new s11(i10, z ? 1 : 0));
                        deVarArr[0].show();
                        break;
                    } catch (Exception unused3) {
                        return;
                    }
                }
                break;
            case 11:
                hd1 hd1Var = (hd1) obj;
                vm5 vm5Var = hd1Var.d1;
                if (hd1Var.b1 != i10) {
                    hd1Var.setTimer(i10);
                    zmc zmcVar2 = hd1Var.r1;
                    if (zmcVar2 != null) {
                        zmcVar2.a(Integer.valueOf(i10));
                    }
                    if (i10 == 0) {
                        V2 = ii6.M0(hd1Var.q1 ? 2131743684 : 2131743689, null);
                        vm5Var.h = hd1Var.getMeasuredWidth();
                        vm5Var.q(false);
                        vm5Var.n(13.0f, 4.0f, 10.0f, 4.0f);
                        vm5Var.f0 = bm.M(0.0f);
                        vm5Var.e0 = -bm.M(1.0f);
                    } else if (i10 == Integer.MAX_VALUE) {
                        V2 = ii6.M0(hd1Var.q1 ? 2131743683 : 2131743688, null);
                        vm5Var.h = hd1Var.getMeasuredWidth();
                        vm5Var.q(false);
                        vm5Var.n(13.0f, 4.0f, 10.0f, 4.0f);
                        vm5Var.f0 = bm.M(0.0f);
                        vm5Var.e0 = -bm.M(1.0f);
                    } else if (i10 > 0) {
                        V2 = bm.V2(ii6.G(i10, hd1Var.q1 ? "TimerPeriodVideoSetSeconds" : "TimerPeriodPhotoSetSeconds", new Object[0]));
                        vm5Var.q(true);
                        vm5Var.h = vm5.a(V2, vm5Var.getTextPaint());
                        vm5Var.n(12.0f, 7.0f, 11.0f, 7.0f);
                        vm5Var.f0 = bm.M(2.0f);
                        vm5Var.e0 = 0.0f;
                    }
                    vm5Var.setTranslationY(((-Math.min(bm.M(34.0f), hd1Var.getEditTextHeight())) - bm.M(14.0f)) * (hd1Var instanceof hk8 ? -1.0f : 1.0f));
                    vm5Var.u(V2);
                    eb9 eb9Var = new eb9(i10 > 0 ? R.raw.fire_on : R.raw.fire_off, bm.M(34.0f), bm.M(34.0f));
                    eb9Var.start();
                    vm5Var.m(eb9Var);
                    vm5Var.w();
                    hd1Var.o1 = false;
                    bm.r(hd1Var.p1);
                    hd1Var.invalidate();
                    break;
                }
                break;
            case 12:
                ((jd1) obj).a(Integer.valueOf(i10));
                break;
            case 13:
                ((jd1) obj).a(Integer.valueOf(i10));
                break;
            case 14:
                ((qk1) obj).f.c(i10);
                break;
            case 15:
                ((qr1) obj).a.k(this.b, 0, true, 0, true, 0);
                break;
            case 16:
                gw1 gw1Var = ((kr1) obj).g;
                if (gw1Var.xc == i10) {
                    gw1Var.eb();
                    break;
                }
                break;
            case 17:
                gw1 gw1Var2 = ((lr1) obj).g;
                if (gw1Var2.xc == i10) {
                    gw1Var2.eb();
                    break;
                }
                break;
            case 18:
                gw1 gw1Var3 = ((kr1) obj).g;
                if (gw1Var3.xc == i10) {
                    gw1Var3.eb();
                    break;
                }
                break;
            case 19:
                gw1 gw1Var4 = ((lr1) obj).g;
                if (gw1Var4.xc == i10) {
                    gw1Var4.eb();
                    break;
                }
                break;
            case 20:
                gw1 gw1Var5 = ((lr1) obj).g;
                if (gw1Var5.xc == i10) {
                    gw1Var5.eb();
                    break;
                }
                break;
            case 21:
                gw1 gw1Var6 = ((uu1) obj).o0;
                gw1Var6.C0.g1(i10, gw1Var6.O4);
                break;
            case 22:
                i6 = ((e) ((qv1) obj).a).currentAccount;
                ConnectionsManager.getInstance(i6).cancelRequest(i10, true);
                break;
            case 23:
                ((byc) obj).a(Integer.valueOf(i10));
                break;
            case 24:
                ((byc) obj).a(Integer.valueOf(i10));
                break;
            case 25:
                he4 he4Var = (he4) obj;
                String i30 = ee4.i(i10);
                if (i30 != null) {
                    ee4.e.postRunnable(new xd4(i30, he4Var, z2 ? 1 : 0));
                    break;
                }
                break;
            case 26:
                u72 u72Var = (u72) obj;
                UndoView undoView = u72Var.Q.N;
                if (i10 == u72Var.P && undoView.isShown()) {
                    undoView.d(1, true);
                    break;
                }
                break;
            case 27:
                ckd ckdVar = (ckd) obj;
                ckdVar.getClass();
                try {
                    ((es1) ckdVar.a).scrollBy(0, i10);
                    break;
                } catch (Throwable th5) {
                    cg4.g(th5, true);
                    return;
                }
            case 28:
                yd2 yd2Var = ((kd2) obj).a;
                int i31 = yd2Var.Q5;
                if (i10 == i31) {
                    fq0 fq0Var = (fq0) yd2Var.L5.get(i31);
                    if (fq0Var != null) {
                        xv9 xv9Var = fq0Var.s;
                        if (xv9Var != null) {
                            xv9Var.setState(StateSet.NOTHING);
                        }
                        fq0Var.c(false);
                        if (!yd2Var.T5.r1) {
                            if (fq0Var.j != null) {
                                yd2Var.n();
                            } else if (fq0Var.i != null) {
                                yd2Var.n();
                                sd2 sd2Var = yd2Var.kb;
                                if (sd2Var != null) {
                                    sd2Var.x0(yd2Var, fq0Var.i);
                                }
                            }
                        }
                    }
                    yd2Var.Q5 = -1;
                    yd2Var.s2();
                    break;
                }
                break;
            default:
                ConnectionsManager.lambda$onUpdateConfig$21(i10, (TLRPC.TL_config) obj);
                break;
        }
    }

    public /* synthetic */ be(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
