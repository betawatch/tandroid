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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                vj6 vj6Var = (vj6) obj;
                ArrayList v = j03.r(i10).v(11);
                String M0 = xo6.M0(2131751164, null);
                if (v != null && !v.isEmpty()) {
                    int i12 = 0;
                    while (true) {
                        if (i12 < v.size()) {
                            if (v.get(i12) instanceof TLRPC.TL_privacyValueAllowContacts) {
                                M0 = xo6.M0(2131751164, null);
                            } else {
                                if ((v.get(i12) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i12) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                                    M0 = xo6.M0(2131751165, null);
                                }
                                i12++;
                            }
                        }
                    }
                }
                vj6Var.setText(cn.I2(cn.R2(M0, -1, 0, new og(v, (byte) 0), null), true, cn.M(2.6666667f), cn.M(0.66f)));
                break;
            case 2:
                j38.f(i10).k(4, new Object[0]);
                cn.h3(new qg((vs7) obj, (byte) 1), 250L);
                break;
            case 3:
                pq7.v1(i10).i3(0, ((TLRPC.Chat) obj).id, true);
                break;
            case 4:
                ((r20) obj).b.onAudioFocusChange(i10);
                break;
            case 5:
                h60 h60Var = (h60) ((ab7) obj).c;
                String str = ayc.a;
                y35 y35Var = ((ud4) h60Var).a.C;
                m15 m15Var = new m15() { // from class: td4
                    @Override // m15
                    public final Object apply(Object obj2) {
                        return Integer.valueOf(i10);
                    }
                };
                y35Var.getClass();
                alf.q(Looper.myLooper() == ((h1c) y35Var.c).a.getLooper());
                y35Var.a++;
                y35Var.m(new a30(y35Var, m15Var, (byte) 7));
                y35Var.t(Integer.valueOf(i10));
                break;
            case 6:
                File file2 = (File) obj;
                Set set = n90.a;
                long currentTimeMillis = System.currentTimeMillis();
                if (g41.a) {
                    tk4.b("checkKeepMedia start task");
                }
                ArrayList arrayList = new ArrayList();
                int i13 = 0;
                boolean z3 = false;
                while (i13 < 4) {
                    if (hwc.h(i13).o()) {
                        z81 z81Var = hwc.h(i13).getMessagesController().n4;
                        arrayList.add(z81Var);
                        if (z81Var.e().size() > 0) {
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
                    int i15 = yxa.q().getInt(dg9.m(i14, "keep_media_type_"), z81.b(i14));
                    iArr[i14] = i15;
                    if (i15 != 2) {
                        z4 = false;
                    }
                    long a = z81.a(i15);
                    if (a < j6) {
                        j6 = a;
                    }
                }
                if (z3) {
                    z4 = false;
                }
                SparseArray h = wz5.z().h();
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
                                            arrayList2.add(new y81(listFiles[i19]));
                                        }
                                    }
                                }
                                for (int i20 = 0; i20 < arrayList.size(); i20++) {
                                    ((z81) arrayList.get(i20)).g(arrayList2);
                                }
                                int i21 = 0;
                                while (i21 < arrayList2.size()) {
                                    y81 y81Var = (y81) arrayList2.get(i21);
                                    boolean z5 = y81Var.d;
                                    File file3 = y81Var.a;
                                    try {
                                        if (z5) {
                                            j4 = z81.a(iArr[i4]);
                                            j2 = currentTimeMillis;
                                        } else {
                                            j2 = currentTimeMillis;
                                            int i22 = y81Var.b;
                                            if (i22 == 2) {
                                                continue;
                                            } else {
                                                if (i22 >= 0) {
                                                    j3 = z81.a(i22);
                                                } else {
                                                    int i23 = y81Var.c;
                                                    if (i23 >= 0) {
                                                        j3 = z81.a(iArr[i23]);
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
                                                if (g41.a) {
                                                    i17++;
                                                    j7 += file3.length();
                                                }
                                                file3.delete();
                                            } catch (Exception e) {
                                                tk4.g(e, true);
                                            }
                                        }
                                        i21++;
                                        currentTimeMillis = j2;
                                    } catch (Throwable th) {
                                        th = th;
                                        i5 = 1;
                                        tk4.g(th, true);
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
                                tk4.g(th, true);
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
                int i25 = yxa.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID);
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
                            ((z81) arrayList.get(i28)).g(arrayList3);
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
                                tk4.g(th4, true);
                            }
                        }
                        pq7.f1().edit().putInt("lastKeepMediaCheckTime", yxa.F).apply();
                        if (!g41.a) {
                            tk4.b("checkKeepMedia task end time " + (System.currentTimeMillis() - j8) + " auto deleted info: files " + i + " size " + cn.j0(j7, false, false) + "   deleted by size limit info: files " + i3 + " size " + cn.j0(j, false, false) + " unknownTimeFiles " + i2);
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
                pq7.f1().edit().putInt("lastKeepMediaCheckTime", yxa.F).apply();
                if (!g41.a) {
                }
                break;
            case 7:
                ((q90) ((n4a) obj).b).h0(i10, true);
                break;
            case 8:
                ((u90) obj).u(i10);
                break;
            case 9:
                dg0 dg0Var = (dg0) obj;
                if (dg0Var.b) {
                    kyc kycVar = dg0Var.d;
                    if (kycVar != null) {
                        kycVar.a(Boolean.valueOf(i10 < 300));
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
                        efVar2.setOnCancelListener(new j31(i10, z ? 1 : 0));
                        efVarArr[0].show();
                        break;
                    } catch (Exception unused3) {
                        return;
                    }
                }
                break;
            case 11:
                xe1 xe1Var = (xe1) obj;
                ws5 ws5Var = xe1Var.g1;
                if (xe1Var.e1 != i10) {
                    xe1Var.setTimer(i10);
                    kyc kycVar2 = xe1Var.u1;
                    if (kycVar2 != null) {
                        kycVar2.a(Integer.valueOf(i10));
                    }
                    if (i10 == 0) {
                        W2 = xo6.M0(xe1Var.t1 ? 2131743572 : 2131743577, null);
                        ws5Var.h = xe1Var.getMeasuredWidth();
                        ws5Var.r(false);
                        ws5Var.o(13.0f, 4.0f, 10.0f, 4.0f);
                        ws5Var.i0 = cn.M(0.0f);
                        ws5Var.h0 = -cn.M(1.0f);
                    } else if (i10 == Integer.MAX_VALUE) {
                        W2 = xo6.M0(xe1Var.t1 ? 2131743571 : 2131743576, null);
                        ws5Var.h = xe1Var.getMeasuredWidth();
                        ws5Var.r(false);
                        ws5Var.o(13.0f, 4.0f, 10.0f, 4.0f);
                        ws5Var.i0 = cn.M(0.0f);
                        ws5Var.h0 = -cn.M(1.0f);
                    } else if (i10 > 0) {
                        W2 = cn.W2(xo6.G(i10, xe1Var.t1 ? "TimerPeriodVideoSetSeconds" : "TimerPeriodPhotoSetSeconds", new Object[0]));
                        ws5Var.r(true);
                        ws5Var.h = ws5.a(W2, ws5Var.getTextPaint());
                        ws5Var.o(12.0f, 7.0f, 11.0f, 7.0f);
                        ws5Var.i0 = cn.M(2.0f);
                        ws5Var.h0 = 0.0f;
                    }
                    ws5Var.setTranslationY(((-Math.min(cn.M(34.0f), xe1Var.getEditTextHeight())) - cn.M(14.0f)) * (xe1Var instanceof ns8 ? -1.0f : 1.0f));
                    ws5Var.v(W2);
                    vj9 vj9Var = new vj9(i10 > 0 ? R.raw.fire_on : R.raw.fire_off, cn.M(34.0f), cn.M(34.0f));
                    vj9Var.start();
                    ws5Var.n(vj9Var);
                    ws5Var.y();
                    xe1Var.r1 = false;
                    cn.r(xe1Var.s1);
                    xe1Var.invalidate();
                    break;
                }
                break;
            case 12:
                ((ze1) obj).a(Integer.valueOf(i10));
                break;
            case 13:
                ((ze1) obj).a(Integer.valueOf(i10));
                break;
            case 14:
                ((km1) obj).f.c(i10);
                break;
            case 15:
                yx1 yx1Var = ((ct1) obj).g;
                if (yx1Var.Fc == i10) {
                    yx1Var.ob();
                    break;
                }
                break;
            case 16:
                yx1 yx1Var2 = ((dt1) obj).g;
                if (yx1Var2.Fc == i10) {
                    yx1Var2.ob();
                    break;
                }
                break;
            case 17:
                ((jt1) obj).a.l(this.b, 0, true, 0, true, 0);
                break;
            case 18:
                yx1 yx1Var3 = ((ct1) obj).g;
                if (yx1Var3.Fc == i10) {
                    yx1Var3.ob();
                    break;
                }
                break;
            case 19:
                yx1 yx1Var4 = ((dt1) obj).g;
                if (yx1Var4.Fc == i10) {
                    yx1Var4.ob();
                    break;
                }
                break;
            case 20:
                yx1 yx1Var5 = ((dt1) obj).g;
                if (yx1Var5.Fc == i10) {
                    yx1Var5.ob();
                    break;
                }
                break;
            case 21:
                yx1 yx1Var6 = ((lw1) obj).s0;
                yx1Var6.G0.g1(i10, yx1Var6.S4);
                break;
            case 22:
                i6 = ((e) ((ix1) obj).a).currentAccount;
                ConnectionsManager.getInstance(i6).cancelRequest(i10, true);
                break;
            case 23:
                ((yad) obj).a(Integer.valueOf(i10));
                break;
            case 24:
                ((yad) obj).a(Integer.valueOf(i10));
                break;
            case 25:
                xi4 xi4Var = (xi4) obj;
                String i30 = ui4.i(i10);
                if (i30 != null) {
                    ui4.e.postRunnable(new oi4(i30, xi4Var, z2 ? 1 : 0));
                    break;
                }
                break;
            case 26:
                u92 u92Var = (u92) obj;
                UndoView undoView = u92Var.T.Q;
                if (i10 == u92Var.S && undoView.isShown()) {
                    undoView.d(1, true);
                    break;
                }
                break;
            case 27:
                n4a n4aVar = (n4a) obj;
                n4aVar.getClass();
                try {
                    ((vt1) n4aVar.b).scrollBy(0, i10);
                    break;
                } catch (Throwable th5) {
                    tk4.g(th5, true);
                    return;
                }
            case 28:
                eg2 eg2Var = ((of2) obj).a;
                int i31 = eg2Var.T5;
                if (i10 == i31) {
                    vr0 vr0Var = (vr0) eg2Var.O5.get(i31);
                    if (vr0Var != null) {
                        l4a l4aVar = vr0Var.s;
                        if (l4aVar != null) {
                            l4aVar.setState(StateSet.NOTHING);
                        }
                        vr0Var.c(false);
                        if (!eg2Var.W5.r1) {
                            if (vr0Var.j != null) {
                                eg2Var.k();
                            } else if (vr0Var.i != null) {
                                eg2Var.k();
                                xf2 xf2Var = eg2Var.rb;
                                if (xf2Var != null) {
                                    xf2Var.j0(eg2Var, vr0Var.i);
                                }
                            }
                        }
                    }
                    eg2Var.T5 = -1;
                    eg2Var.y2();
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
