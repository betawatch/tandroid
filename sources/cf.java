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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cf(int i, Object obj, byte b) {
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
        CharSequence W2;
        int i6;
        byte b = this.a;
        int i7 = 3;
        int i8 = 4;
        int i9 = 1;
        boolean z = false;
        boolean z2 = false;
        final int i10 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                df dfVar = (df) obj;
                if (dfVar.b && dfVar.e == i10) {
                    ef efVar = dfVar.j;
                    int i11 = ef.n1;
                    efVar.c();
                    break;
                }
                break;
            case 1:
                tj6 tj6Var = (tj6) obj;
                ArrayList v = h03.r(i10).v(11);
                String M0 = uo6.M0(2131751164, null);
                if (v != null && !v.isEmpty()) {
                    int i12 = 0;
                    while (true) {
                        if (i12 < v.size()) {
                            if (v.get(i12) instanceof TLRPC.TL_privacyValueAllowContacts) {
                                M0 = uo6.M0(2131751164, null);
                            } else {
                                if ((v.get(i12) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i12) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                                    M0 = uo6.M0(2131751165, null);
                                }
                                i12++;
                            }
                        }
                    }
                }
                tj6Var.setText(cn.I2(cn.R2(M0, -1, 0, new og(v, (byte) 0), null), true, cn.M(2.6666667f), cn.M(0.66f)));
                break;
            case 2:
                v28.f(i10).k(4, new Object[0]);
                cn.h3(new qg((hs7) obj, (byte) 1), 250L);
                break;
            case 3:
                cq7.w1(i10).j3(0, ((TLRPC.Chat) obj).id, true);
                break;
            case 4:
                ((r20) obj).b.onAudioFocusChange(i10);
                break;
            case 5:
                h60 h60Var = (h60) ((la7) obj).c;
                String str = swc.a;
                w35 w35Var = ((sd4) h60Var).a.C;
                k15 k15Var = new k15() { // from class: rd4
                    @Override // k15
                    public final Object apply(Object obj2) {
                        return Integer.valueOf(i10);
                    }
                };
                w35Var.getClass();
                tjf.q(Looper.myLooper() == ((a0c) w35Var.c).a.getLooper());
                w35Var.a++;
                w35Var.m(new a30(w35Var, k15Var, (byte) 7));
                w35Var.t(Integer.valueOf(i10));
                break;
            case 6:
                File file2 = (File) obj;
                Set set = n90.a;
                long currentTimeMillis = System.currentTimeMillis();
                if (e41.a) {
                    rk4.b("checkKeepMedia start task");
                }
                ArrayList arrayList = new ArrayList();
                int i13 = 0;
                boolean z3 = false;
                while (i13 < 4) {
                    if (yuc.h(i13).o()) {
                        x81 x81Var = yuc.h(i13).getMessagesController().n4;
                        arrayList.add(x81Var);
                        if (x81Var.e().size() > 0) {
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
                    int i15 = xwa.q().getInt(bxb.i(i14, "keep_media_type_"), x81.b(i14));
                    iArr[i14] = i15;
                    if (i15 != 2) {
                        z4 = false;
                    }
                    long a = x81.a(i15);
                    if (a < j6) {
                        j6 = a;
                    }
                }
                if (z3) {
                    z4 = false;
                }
                SparseArray h = sz5.z().h();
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
                                            arrayList2.add(new w81(listFiles[i19]));
                                        }
                                    }
                                }
                                for (int i20 = 0; i20 < arrayList.size(); i20++) {
                                    ((x81) arrayList.get(i20)).g(arrayList2);
                                }
                                int i21 = 0;
                                while (i21 < arrayList2.size()) {
                                    w81 w81Var = (w81) arrayList2.get(i21);
                                    boolean z5 = w81Var.d;
                                    File file3 = w81Var.a;
                                    try {
                                        if (z5) {
                                            j4 = x81.a(iArr[i4]);
                                            j2 = currentTimeMillis;
                                        } else {
                                            j2 = currentTimeMillis;
                                            int i22 = w81Var.b;
                                            if (i22 == 2) {
                                                continue;
                                            } else {
                                                if (i22 >= 0) {
                                                    j3 = x81.a(i22);
                                                } else {
                                                    int i23 = w81Var.c;
                                                    if (i23 >= 0) {
                                                        j3 = x81.a(iArr[i23]);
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
                                                if (e41.a) {
                                                    i17++;
                                                    j7 += file3.length();
                                                }
                                                file3.delete();
                                            } catch (Exception e) {
                                                rk4.g(e, true);
                                            }
                                        }
                                        i21++;
                                        currentTimeMillis = j2;
                                    } catch (Throwable th) {
                                        th = th;
                                        i5 = 1;
                                        rk4.g(th, true);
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
                                rk4.g(th, true);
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
                int i25 = xwa.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID);
                if (i25 != Integer.MAX_VALUE) {
                    long j9 = i25 == i24 ? 314572800L : (i25 << 20) * 1000;
                    long j10 = 0;
                    for (int i26 = 0; i26 < h.size(); i26++) {
                        j10 += Utilities.getDirSize(((File) h.valueAt(i26)).getAbsolutePath(), 0, true);
                    }
                    if (j10 > j9) {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i27 = 0; i27 < h.size(); i27++) {
                            n90.a((File) h.valueAt(i27), arrayList3);
                        }
                        for (int i28 = 0; i28 < arrayList.size(); i28++) {
                            ((x81) arrayList.get(i28)).g(arrayList3);
                        }
                        Collections.sort(arrayList3, new wa((byte) 4));
                        j = 0;
                        int i29 = 0;
                        i2 = 0;
                        i3 = 0;
                        while (true) {
                            if (i29 < arrayList3.size()) {
                                if (((m90) arrayList3.get(i29)).b == 2) {
                                    i = i17;
                                } else {
                                    i = i17;
                                    if (((m90) arrayList3.get(i29)).e <= 0) {
                                        i2++;
                                    } else {
                                        long length = ((m90) arrayList3.get(i29)).a.length();
                                        j10 -= length;
                                        i3++;
                                        j += length;
                                        try {
                                            ((m90) arrayList3.get(i29)).a.delete();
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
                                rk4.g(th4, true);
                            }
                        }
                        cq7.g1().edit().putInt("lastKeepMediaCheckTime", xwa.F).apply();
                        if (!e41.a) {
                            rk4.b("checkKeepMedia task end time " + (System.currentTimeMillis() - j8) + " auto deleted info: files " + i + " size " + cn.j0(j7, false, false) + "   deleted by size limit info: files " + i3 + " size " + cn.j0(j, false, false) + " unknownTimeFiles " + i2);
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
                cq7.g1().edit().putInt("lastKeepMediaCheckTime", xwa.F).apply();
                if (!e41.a) {
                }
                break;
            case 7:
                ((q90) ((m3a) obj).b).h0(i10, true);
                break;
            case 8:
                ((u90) obj).u(i10);
                break;
            case 9:
                dg0 dg0Var = (dg0) obj;
                if (dg0Var.b) {
                    cxc cxcVar = dg0Var.d;
                    if (cxcVar != null) {
                        cxcVar.a(Boolean.valueOf(i10 < 300));
                        try {
                            dg0Var.a.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    dg0Var.c = true;
                    int max = Math.max(50, i10 - 100);
                    cn.h3(new cf((Object) dg0Var, max, (byte) 9), max);
                    break;
                }
                break;
            case 10:
                ef[] efVarArr = (ef[]) obj;
                ef efVar2 = efVarArr[0];
                if (efVar2 != null) {
                    try {
                        efVar2.setOnCancelListener(new h31(i10, z ? 1 : 0));
                        efVarArr[0].show();
                        break;
                    } catch (Exception unused3) {
                        return;
                    }
                }
                break;
            case 11:
                ve1 ve1Var = (ve1) obj;
                ss5 ss5Var = ve1Var.g1;
                if (ve1Var.e1 != i10) {
                    ve1Var.setTimer(i10);
                    cxc cxcVar2 = ve1Var.u1;
                    if (cxcVar2 != null) {
                        cxcVar2.a(Integer.valueOf(i10));
                    }
                    if (i10 == 0) {
                        W2 = uo6.M0(ve1Var.t1 ? 2131743575 : 2131743580, null);
                        ss5Var.h = ve1Var.getMeasuredWidth();
                        ss5Var.r(false);
                        ss5Var.o(13.0f, 4.0f, 10.0f, 4.0f);
                        ss5Var.i0 = cn.M(0.0f);
                        ss5Var.h0 = -cn.M(1.0f);
                    } else if (i10 == Integer.MAX_VALUE) {
                        W2 = uo6.M0(ve1Var.t1 ? 2131743574 : 2131743579, null);
                        ss5Var.h = ve1Var.getMeasuredWidth();
                        ss5Var.r(false);
                        ss5Var.o(13.0f, 4.0f, 10.0f, 4.0f);
                        ss5Var.i0 = cn.M(0.0f);
                        ss5Var.h0 = -cn.M(1.0f);
                    } else if (i10 > 0) {
                        W2 = cn.W2(uo6.G(i10, ve1Var.t1 ? "TimerPeriodVideoSetSeconds" : "TimerPeriodPhotoSetSeconds", new Object[0]));
                        ss5Var.r(true);
                        ss5Var.h = ss5.a(W2, ss5Var.getTextPaint());
                        ss5Var.o(12.0f, 7.0f, 11.0f, 7.0f);
                        ss5Var.i0 = cn.M(2.0f);
                        ss5Var.h0 = 0.0f;
                    }
                    ss5Var.setTranslationY(((-Math.min(cn.M(34.0f), ve1Var.getEditTextHeight())) - cn.M(14.0f)) * (ve1Var instanceof nr8 ? -1.0f : 1.0f));
                    ss5Var.v(W2);
                    vi9 vi9Var = new vi9(i10 > 0 ? R.raw.fire_on : R.raw.fire_off, cn.M(34.0f), cn.M(34.0f));
                    vi9Var.start();
                    ss5Var.n(vi9Var);
                    ss5Var.y();
                    ve1Var.r1 = false;
                    cn.r(ve1Var.s1);
                    ve1Var.invalidate();
                    break;
                }
                break;
            case 12:
                ((xe1) obj).a(Integer.valueOf(i10));
                break;
            case 13:
                ((xe1) obj).a(Integer.valueOf(i10));
                break;
            case 14:
                ((im1) obj).f.c(i10);
                break;
            case 15:
                wx1 wx1Var = ((at1) obj).g;
                if (wx1Var.Fc == i10) {
                    wx1Var.pb();
                    break;
                }
                break;
            case 16:
                wx1 wx1Var2 = ((bt1) obj).g;
                if (wx1Var2.Fc == i10) {
                    wx1Var2.pb();
                    break;
                }
                break;
            case 17:
                ((ht1) obj).a.l(this.b, 0, true, 0, true, 0);
                break;
            case 18:
                wx1 wx1Var3 = ((at1) obj).g;
                if (wx1Var3.Fc == i10) {
                    wx1Var3.pb();
                    break;
                }
                break;
            case 19:
                wx1 wx1Var4 = ((bt1) obj).g;
                if (wx1Var4.Fc == i10) {
                    wx1Var4.pb();
                    break;
                }
                break;
            case 20:
                wx1 wx1Var5 = ((bt1) obj).g;
                if (wx1Var5.Fc == i10) {
                    wx1Var5.pb();
                    break;
                }
                break;
            case 21:
                wx1 wx1Var6 = ((jw1) obj).s0;
                wx1Var6.G0.g1(i10, wx1Var6.S4);
                break;
            case 22:
                i6 = ((e) ((gx1) obj).a).currentAccount;
                ConnectionsManager.getInstance(i6).cancelRequest(i10, true);
                break;
            case 23:
                ((n9d) obj).a(Integer.valueOf(i10));
                break;
            case 24:
                ((n9d) obj).a(Integer.valueOf(i10));
                break;
            case 25:
                vi4 vi4Var = (vi4) obj;
                String i30 = si4.i(i10);
                if (i30 != null) {
                    si4.e.postRunnable(new mi4(i30, vi4Var, z2 ? 1 : 0));
                    break;
                }
                break;
            case 26:
                s92 s92Var = (s92) obj;
                UndoView undoView = s92Var.T.Q;
                if (i10 == s92Var.S && undoView.isShown()) {
                    undoView.d(1, true);
                    break;
                }
                break;
            case 27:
                m3a m3aVar = (m3a) obj;
                m3aVar.getClass();
                try {
                    ((tt1) m3aVar.b).scrollBy(0, i10);
                    break;
                } catch (Throwable th5) {
                    rk4.g(th5, true);
                    return;
                }
            case 28:
                dg2 dg2Var = ((nf2) obj).a;
                int i31 = dg2Var.T5;
                if (i10 == i31) {
                    ur0 ur0Var = (ur0) dg2Var.O5.get(i31);
                    if (ur0Var != null) {
                        k3a k3aVar = ur0Var.s;
                        if (k3aVar != null) {
                            k3aVar.setState(StateSet.NOTHING);
                        }
                        ur0Var.c(false);
                        if (!dg2Var.W5.r1) {
                            if (ur0Var.j != null) {
                                dg2Var.k();
                            } else if (ur0Var.i != null) {
                                dg2Var.k();
                                wf2 wf2Var = dg2Var.rb;
                                if (wf2Var != null) {
                                    wf2Var.i0(dg2Var, ur0Var.i);
                                }
                            }
                        }
                    }
                    dg2Var.T5 = -1;
                    dg2Var.y2();
                    break;
                }
                break;
            default:
                ConnectionsManager.lambda$onUpdateConfig$21(i10, (TLRPC.TL_config) obj);
                break;
        }
    }

    public /* synthetic */ cf(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
