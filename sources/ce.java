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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ce(int i, Object obj, byte b) {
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
        final int i10 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                de deVar = (de) obj;
                if (deVar.b && deVar.e == i10) {
                    ee eeVar = deVar.j;
                    int i11 = ee.n1;
                    eeVar.c();
                    break;
                }
                break;
            case 1:
                mi6 mi6Var = (mi6) obj;
                ArrayList v = gz2.r(i10).v(11);
                String M0 = on6.M0(2131751200, null);
                if (v != null && !v.isEmpty()) {
                    int i12 = 0;
                    while (true) {
                        if (i12 < v.size()) {
                            if (v.get(i12) instanceof TLRPC.TL_privacyValueAllowContacts) {
                                M0 = on6.M0(2131751200, null);
                            } else {
                                if ((v.get(i12) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i12) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                                    M0 = on6.M0(2131751201, null);
                                }
                                i12++;
                            }
                        }
                    }
                }
                mi6Var.setText(cm.H2(cm.Q2(M0, -1, 0, new of(v, (byte) 0), null), true, cm.M(2.6666667f), cm.M(0.66f)));
                break;
            case 2:
                v18.f(i10).k(4, new Object[0]);
                cm.g3(new qf((jr7) obj, (byte) 1), 250L);
                break;
            case 3:
                ep7.s1(i10).e3(0, ((TLRPC.Chat) obj).id, true);
                break;
            case 4:
                ((r10) obj).b.onAudioFocusChange(i10);
                break;
            case 5:
                h50 h50Var = (h50) ((yk2) obj).c;
                String str = ovc.a;
                u25 u25Var = ((pc4) h50Var).a.C;
                h05 h05Var = new h05() { // from class: oc4
                    @Override // h05
                    public final Object apply(Object obj2) {
                        return Integer.valueOf(i10);
                    }
                };
                u25Var.getClass();
                nif.q(Looper.myLooper() == ((fzb) u25Var.c).a.getLooper());
                u25Var.a++;
                u25Var.m(new n40(u25Var, h05Var, (byte) 6));
                u25Var.t(Integer.valueOf(i10));
                break;
            case 6:
                File file2 = (File) obj;
                Set set = n80.a;
                long currentTimeMillis = System.currentTimeMillis();
                if (g31.a) {
                    pj4.b("checkKeepMedia start task");
                }
                ArrayList arrayList = new ArrayList();
                int i13 = 0;
                boolean z3 = false;
                while (i13 < 4) {
                    if (ztc.h(i13).o()) {
                        z71 z71Var = ztc.h(i13).getMessagesController().n4;
                        arrayList.add(z71Var);
                        if (z71Var.e().size() > 0) {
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
                    int i15 = hwa.q().getInt(le9.l(i14, "keep_media_type_"), z71.b(i14));
                    iArr[i14] = i15;
                    if (i15 != 2) {
                        z4 = false;
                    }
                    long a = z71.a(i15);
                    if (a < j6) {
                        j6 = a;
                    }
                }
                if (z3) {
                    z4 = false;
                }
                SparseArray h = py5.z().h();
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
                                            arrayList2.add(new y71(listFiles[i19]));
                                        }
                                    }
                                }
                                for (int i20 = 0; i20 < arrayList.size(); i20++) {
                                    ((z71) arrayList.get(i20)).g(arrayList2);
                                }
                                int i21 = 0;
                                while (i21 < arrayList2.size()) {
                                    y71 y71Var = (y71) arrayList2.get(i21);
                                    boolean z5 = y71Var.d;
                                    File file3 = y71Var.a;
                                    try {
                                        if (z5) {
                                            j4 = z71.a(iArr[i4]);
                                            j2 = currentTimeMillis;
                                        } else {
                                            j2 = currentTimeMillis;
                                            int i22 = y71Var.b;
                                            if (i22 == 2) {
                                                continue;
                                            } else {
                                                if (i22 >= 0) {
                                                    j3 = z71.a(i22);
                                                } else {
                                                    int i23 = y71Var.c;
                                                    if (i23 >= 0) {
                                                        j3 = z71.a(iArr[i23]);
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
                                                if (g31.a) {
                                                    i17++;
                                                    j7 += file3.length();
                                                }
                                                file3.delete();
                                            } catch (Exception e) {
                                                pj4.g(e, true);
                                            }
                                        }
                                        i21++;
                                        currentTimeMillis = j2;
                                    } catch (Throwable th) {
                                        th = th;
                                        i5 = 1;
                                        pj4.g(th, true);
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
                                pj4.g(th, true);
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
                int i25 = hwa.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID);
                if (i25 != Integer.MAX_VALUE) {
                    long j9 = i25 == i24 ? 314572800L : (i25 << 20) * 1000;
                    long j10 = 0;
                    for (int i26 = 0; i26 < h.size(); i26++) {
                        j10 += Utilities.getDirSize(((File) h.valueAt(i26)).getAbsolutePath(), 0, true);
                    }
                    if (j10 > j9) {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i27 = 0; i27 < h.size(); i27++) {
                            n80.a((File) h.valueAt(i27), arrayList3);
                        }
                        for (int i28 = 0; i28 < arrayList.size(); i28++) {
                            ((z71) arrayList.get(i28)).g(arrayList3);
                        }
                        Collections.sort(arrayList3, new wa((byte) 4));
                        j = 0;
                        int i29 = 0;
                        i2 = 0;
                        i3 = 0;
                        while (true) {
                            if (i29 < arrayList3.size()) {
                                if (((m80) arrayList3.get(i29)).b == 2) {
                                    i = i17;
                                } else {
                                    i = i17;
                                    if (((m80) arrayList3.get(i29)).e <= 0) {
                                        i2++;
                                    } else {
                                        long length = ((m80) arrayList3.get(i29)).a.length();
                                        j10 -= length;
                                        i3++;
                                        j += length;
                                        try {
                                            ((m80) arrayList3.get(i29)).a.delete();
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
                                pj4.g(th4, true);
                            }
                        }
                        ep7.e1().edit().putInt("lastKeepMediaCheckTime", hwa.G).apply();
                        if (!g31.a) {
                            pj4.b("checkKeepMedia task end time " + (System.currentTimeMillis() - j8) + " auto deleted info: files " + i + " size " + cm.j0(j7, false, false) + "   deleted by size limit info: files " + i3 + " size " + cm.j0(j, false, false) + " unknownTimeFiles " + i2);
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
                ep7.e1().edit().putInt("lastKeepMediaCheckTime", hwa.G).apply();
                if (!g31.a) {
                }
                break;
            case 7:
                ((q80) ((y2a) obj).b).h0(i10, true);
                break;
            case 8:
                ((u80) obj).u(i10);
                break;
            case 9:
                df0 df0Var = (df0) obj;
                if (df0Var.b) {
                    yvc yvcVar = df0Var.d;
                    if (yvcVar != null) {
                        yvcVar.a(Boolean.valueOf(i10 < 300));
                        try {
                            df0Var.a.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    df0Var.c = true;
                    int max = Math.max(50, i10 - 100);
                    cm.g3(new ce((Object) df0Var, max, (byte) 9), max);
                    break;
                }
                break;
            case 10:
                ee[] eeVarArr = (ee[]) obj;
                ee eeVar2 = eeVarArr[0];
                if (eeVar2 != null) {
                    try {
                        eeVar2.setOnCancelListener(new i21(i10, z ? 1 : 0));
                        eeVarArr[0].show();
                        break;
                    } catch (Exception unused3) {
                        return;
                    }
                }
                break;
            case 11:
                yd1 yd1Var = (yd1) obj;
                pr5 pr5Var = yd1Var.g1;
                if (yd1Var.e1 != i10) {
                    yd1Var.setTimer(i10);
                    yvc yvcVar2 = yd1Var.u1;
                    if (yvcVar2 != null) {
                        yvcVar2.a(Integer.valueOf(i10));
                    }
                    if (i10 == 0) {
                        V2 = on6.M0(yd1Var.t1 ? 2131743648 : 2131743653, null);
                        pr5Var.h = yd1Var.getMeasuredWidth();
                        pr5Var.r(false);
                        pr5Var.o(13.0f, 4.0f, 10.0f, 4.0f);
                        pr5Var.i0 = cm.M(0.0f);
                        pr5Var.h0 = -cm.M(1.0f);
                    } else if (i10 == Integer.MAX_VALUE) {
                        V2 = on6.M0(yd1Var.t1 ? 2131743647 : 2131743652, null);
                        pr5Var.h = yd1Var.getMeasuredWidth();
                        pr5Var.r(false);
                        pr5Var.o(13.0f, 4.0f, 10.0f, 4.0f);
                        pr5Var.i0 = cm.M(0.0f);
                        pr5Var.h0 = -cm.M(1.0f);
                    } else if (i10 > 0) {
                        V2 = cm.V2(on6.G(i10, yd1Var.t1 ? "TimerPeriodVideoSetSeconds" : "TimerPeriodPhotoSetSeconds", new Object[0]));
                        pr5Var.r(true);
                        pr5Var.h = pr5.a(V2, pr5Var.getTextPaint());
                        pr5Var.o(12.0f, 7.0f, 11.0f, 7.0f);
                        pr5Var.i0 = cm.M(2.0f);
                        pr5Var.h0 = 0.0f;
                    }
                    pr5Var.setTranslationY(((-Math.min(cm.M(34.0f), yd1Var.getEditTextHeight())) - cm.M(14.0f)) * (yd1Var instanceof zq8 ? -1.0f : 1.0f));
                    pr5Var.v(V2);
                    bi9 bi9Var = new bi9(i10 > 0 ? R.raw.fire_on : R.raw.fire_off, cm.M(34.0f), cm.M(34.0f));
                    bi9Var.start();
                    pr5Var.n(bi9Var);
                    pr5Var.x();
                    yd1Var.r1 = false;
                    cm.r(yd1Var.s1);
                    yd1Var.invalidate();
                    break;
                }
                break;
            case 12:
                ((ae1) obj).a(Integer.valueOf(i10));
                break;
            case 13:
                ((ae1) obj).a(Integer.valueOf(i10));
                break;
            case 14:
                ((ml1) obj).f.c(i10);
                break;
            case 15:
                zw1 zw1Var = ((es1) obj).g;
                if (zw1Var.Bc == i10) {
                    zw1Var.lb();
                    break;
                }
                break;
            case 16:
                zw1 zw1Var2 = ((fs1) obj).g;
                if (zw1Var2.Bc == i10) {
                    zw1Var2.lb();
                    break;
                }
                break;
            case 17:
                zw1 zw1Var3 = ((es1) obj).g;
                if (zw1Var3.Bc == i10) {
                    zw1Var3.lb();
                    break;
                }
                break;
            case 18:
                ((ls1) obj).a.l(this.b, 0, true, 0, true, 0);
                break;
            case 19:
                zw1 zw1Var4 = ((fs1) obj).g;
                if (zw1Var4.Bc == i10) {
                    zw1Var4.lb();
                    break;
                }
                break;
            case 20:
                zw1 zw1Var5 = ((fs1) obj).g;
                if (zw1Var5.Bc == i10) {
                    zw1Var5.lb();
                    break;
                }
                break;
            case 21:
                zw1 zw1Var6 = ((nv1) obj).r0;
                zw1Var6.F0.g1(i10, zw1Var6.R4);
                break;
            case 22:
                i6 = ((e) ((jw1) obj).a).currentAccount;
                ConnectionsManager.getInstance(i6).cancelRequest(i10, true);
                break;
            case 23:
                ((m8d) obj).a(Integer.valueOf(i10));
                break;
            case 24:
                ((m8d) obj).a(Integer.valueOf(i10));
                break;
            case 25:
                th4 th4Var = (th4) obj;
                String i30 = qh4.i(i10);
                if (i30 != null) {
                    qh4.e.postRunnable(new kh4(i30, th4Var, z2 ? 1 : 0));
                    break;
                }
                break;
            case 26:
                x82 x82Var = (x82) obj;
                UndoView undoView = x82Var.T.Q;
                if (i10 == x82Var.S && undoView.isShown()) {
                    undoView.d(1, true);
                    break;
                }
                break;
            case 27:
                y2a y2aVar = (y2a) obj;
                y2aVar.getClass();
                try {
                    ((xs1) y2aVar.b).scrollBy(0, i10);
                    break;
                } catch (Throwable th5) {
                    pj4.g(th5, true);
                    return;
                }
            case 28:
                bf2 bf2Var = ((ne2) obj).a;
                int i31 = bf2Var.T5;
                if (i10 == i31) {
                    vq0 vq0Var = (vq0) bf2Var.O5.get(i31);
                    if (vq0Var != null) {
                        w2a w2aVar = vq0Var.s;
                        if (w2aVar != null) {
                            w2aVar.setState(StateSet.NOTHING);
                        }
                        vq0Var.c(false);
                        if (!bf2Var.W5.r1) {
                            if (vq0Var.j != null) {
                                bf2Var.o();
                            } else if (vq0Var.i != null) {
                                bf2Var.o();
                                ve2 ve2Var = bf2Var.rb;
                                if (ve2Var != null) {
                                    ve2Var.k0(bf2Var, vq0Var.i);
                                }
                            }
                        }
                    }
                    bf2Var.T5 = -1;
                    bf2Var.t2();
                    break;
                }
                break;
            default:
                ConnectionsManager.lambda$onUpdateConfig$21(i10, (TLRPC.TL_config) obj);
                break;
        }
    }

    public /* synthetic */ ce(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
