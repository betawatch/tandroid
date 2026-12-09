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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                ic6 ic6Var = (ic6) obj;
                ArrayList v = sx2.r(i10).v(11);
                String M0 = kh6.M0(2131751199, null);
                if (v != null && !v.isEmpty()) {
                    int i12 = 0;
                    while (true) {
                        if (i12 < v.size()) {
                            if (v.get(i12) instanceof TLRPC.TL_privacyValueAllowContacts) {
                                M0 = kh6.M0(2131751199, null);
                            } else {
                                if ((v.get(i12) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i12) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                                    M0 = kh6.M0(2131751200, null);
                                }
                                i12++;
                            }
                        }
                    }
                }
                ic6Var.setText(bm.H2(bm.Q2(M0, -1, 0, new nf(v, (byte) 0), null), true, bm.M(2.6666667f), bm.M(0.66f)));
                break;
            case 2:
                dv7.f(i10).k(4, new Object[0]);
                bm.g3(new pf((dl7) obj, (byte) 1), 250L);
                break;
            case 3:
                xi7.s1(i10).e3(0, ((TLRPC.Chat) obj).id, true);
                break;
            case 4:
                ((n10) obj).b.onAudioFocusChange(i10);
                break;
            case 5:
                w40 w40Var = (w40) ((jj2) obj).c;
                String str = wkc.a;
                cy4 cy4Var = ((w84) w40Var).a.C;
                v84 v84Var = new v84(i10);
                cy4Var.getClass();
                p5f.p(Looper.myLooper() == ((kpb) cy4Var.c).a.getLooper());
                cy4Var.a++;
                cy4Var.m(new f40(cy4Var, v84Var, (byte) 6));
                cy4Var.t(Integer.valueOf(i10));
                break;
            case 6:
                File file2 = (File) obj;
                Set set = b80.a;
                long currentTimeMillis = System.currentTimeMillis();
                if (o21.a) {
                    mf4.b("checkKeepMedia start task");
                }
                ArrayList arrayList = new ArrayList();
                int i13 = 0;
                boolean z3 = false;
                while (i13 < 4) {
                    if (njc.h(i13).o()) {
                        f71 f71Var = njc.h(i13).getMessagesController().k4;
                        arrayList.add(f71Var);
                        if (f71Var.e().size() > 0) {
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
                    int i15 = bna.q().getInt(op9.k(i14, "keep_media_type_"), f71.b(i14));
                    iArr[i14] = i15;
                    if (i15 != 2) {
                        z4 = false;
                    }
                    long a = f71.a(i15);
                    if (a < j6) {
                        j6 = a;
                    }
                }
                if (z3) {
                    z4 = false;
                }
                SparseArray h = vs5.z().h();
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
                                            arrayList2.add(new e71(listFiles[i19]));
                                        }
                                    }
                                }
                                for (int i20 = 0; i20 < arrayList.size(); i20++) {
                                    ((f71) arrayList.get(i20)).g(arrayList2);
                                }
                                int i21 = 0;
                                while (i21 < arrayList2.size()) {
                                    e71 e71Var = (e71) arrayList2.get(i21);
                                    boolean z5 = e71Var.d;
                                    File file3 = e71Var.a;
                                    try {
                                        if (z5) {
                                            j4 = f71.a(iArr[i4]);
                                            j2 = currentTimeMillis;
                                        } else {
                                            j2 = currentTimeMillis;
                                            int i22 = e71Var.b;
                                            if (i22 == 2) {
                                                continue;
                                            } else {
                                                if (i22 >= 0) {
                                                    j3 = f71.a(i22);
                                                } else {
                                                    int i23 = e71Var.c;
                                                    if (i23 >= 0) {
                                                        j3 = f71.a(iArr[i23]);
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
                                                mf4.g(e, true);
                                            }
                                        }
                                        i21++;
                                        currentTimeMillis = j2;
                                    } catch (Throwable th) {
                                        th = th;
                                        i5 = 1;
                                        mf4.g(th, true);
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
                                mf4.g(th, true);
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
                int i25 = bna.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID);
                if (i25 != Integer.MAX_VALUE) {
                    long j9 = i25 == i24 ? 314572800L : (i25 << 20) * 1000;
                    long j10 = 0;
                    for (int i26 = 0; i26 < h.size(); i26++) {
                        j10 += Utilities.getDirSize(((File) h.valueAt(i26)).getAbsolutePath(), 0, true);
                    }
                    if (j10 > j9) {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i27 = 0; i27 < h.size(); i27++) {
                            b80.a((File) h.valueAt(i27), arrayList3);
                        }
                        for (int i28 = 0; i28 < arrayList.size(); i28++) {
                            ((f71) arrayList.get(i28)).g(arrayList3);
                        }
                        Collections.sort(arrayList3, new wa((byte) 4));
                        j = 0;
                        int i29 = 0;
                        i2 = 0;
                        i3 = 0;
                        while (true) {
                            if (i29 < arrayList3.size()) {
                                if (((a80) arrayList3.get(i29)).b == 2) {
                                    i = i17;
                                } else {
                                    i = i17;
                                    if (((a80) arrayList3.get(i29)).e <= 0) {
                                        i2++;
                                    } else {
                                        long length = ((a80) arrayList3.get(i29)).a.length();
                                        j10 -= length;
                                        i3++;
                                        j += length;
                                        try {
                                            ((a80) arrayList3.get(i29)).a.delete();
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
                                mf4.g(th4, true);
                            }
                        }
                        xi7.e1().edit().putInt("lastKeepMediaCheckTime", bna.G).apply();
                        if (!o21.a) {
                            mf4.b("checkKeepMedia task end time " + (System.currentTimeMillis() - j8) + " auto deleted info: files " + i + " size " + bm.j0(j7, false, false) + "   deleted by size limit info: files " + i3 + " size " + bm.j0(j, false, false) + " unknownTimeFiles " + i2);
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
                xi7.e1().edit().putInt("lastKeepMediaCheckTime", bna.G).apply();
                if (!o21.a) {
                }
                break;
            case 7:
                ((e80) ((xu9) obj).b).a0(i10, true);
                break;
            case 8:
                ((i80) obj).u(i10);
                break;
            case 9:
                re0 re0Var = (re0) obj;
                if (re0Var.b) {
                    glc glcVar = re0Var.d;
                    if (glcVar != null) {
                        glcVar.a(Boolean.valueOf(i10 < 300));
                        try {
                            re0Var.a.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    re0Var.c = true;
                    int max = Math.max(50, i10 - 100);
                    bm.g3(new be((Object) re0Var, max, (byte) 9), max);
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
                ed1 ed1Var = (ed1) obj;
                yl5 yl5Var = ed1Var.d1;
                if (ed1Var.b1 != i10) {
                    ed1Var.setTimer(i10);
                    glc glcVar2 = ed1Var.r1;
                    if (glcVar2 != null) {
                        glcVar2.a(Integer.valueOf(i10));
                    }
                    if (i10 == 0) {
                        V2 = kh6.M0(ed1Var.q1 ? 2131743714 : 2131743719, null);
                        yl5Var.h = ed1Var.getMeasuredWidth();
                        yl5Var.q(false);
                        yl5Var.n(13.0f, 4.0f, 10.0f, 4.0f);
                        yl5Var.f0 = bm.M(0.0f);
                        yl5Var.e0 = -bm.M(1.0f);
                    } else if (i10 == Integer.MAX_VALUE) {
                        V2 = kh6.M0(ed1Var.q1 ? 2131743713 : 2131743718, null);
                        yl5Var.h = ed1Var.getMeasuredWidth();
                        yl5Var.q(false);
                        yl5Var.n(13.0f, 4.0f, 10.0f, 4.0f);
                        yl5Var.f0 = bm.M(0.0f);
                        yl5Var.e0 = -bm.M(1.0f);
                    } else if (i10 > 0) {
                        V2 = bm.V2(kh6.G(i10, ed1Var.q1 ? "TimerPeriodVideoSetSeconds" : "TimerPeriodPhotoSetSeconds", new Object[0]));
                        yl5Var.q(true);
                        yl5Var.h = yl5.a(V2, yl5Var.getTextPaint());
                        yl5Var.n(12.0f, 7.0f, 11.0f, 7.0f);
                        yl5Var.f0 = bm.M(2.0f);
                        yl5Var.e0 = 0.0f;
                    }
                    yl5Var.setTranslationY(((-Math.min(bm.M(34.0f), ed1Var.getEditTextHeight())) - bm.M(14.0f)) * (ed1Var instanceof lj8 ? -1.0f : 1.0f));
                    yl5Var.u(V2);
                    ia9 ia9Var = new ia9(i10 > 0 ? R.raw.fire_on : R.raw.fire_off, bm.M(34.0f), bm.M(34.0f));
                    ia9Var.start();
                    yl5Var.m(ia9Var);
                    yl5Var.w();
                    ed1Var.o1 = false;
                    bm.r(ed1Var.p1);
                    ed1Var.invalidate();
                    break;
                }
                break;
            case 12:
                ((gd1) obj).a(Integer.valueOf(i10));
                break;
            case 13:
                ((gd1) obj).a(Integer.valueOf(i10));
                break;
            case 14:
                ((qk1) obj).f.c(i10);
                break;
            case 15:
                kw1 kw1Var = ((or1) obj).g;
                if (kw1Var.uc == i10) {
                    kw1Var.hb();
                    break;
                }
                break;
            case 16:
                ((vr1) obj).a.k(this.b, 0, true, 0, true, 0);
                break;
            case 17:
                kw1 kw1Var2 = ((pr1) obj).g;
                if (kw1Var2.uc == i10) {
                    kw1Var2.hb();
                    break;
                }
                break;
            case 18:
                kw1 kw1Var3 = ((or1) obj).g;
                if (kw1Var3.uc == i10) {
                    kw1Var3.hb();
                    break;
                }
                break;
            case 19:
                kw1 kw1Var4 = ((pr1) obj).g;
                if (kw1Var4.uc == i10) {
                    kw1Var4.hb();
                    break;
                }
                break;
            case 20:
                kw1 kw1Var5 = ((pr1) obj).g;
                if (kw1Var5.uc == i10) {
                    kw1Var5.hb();
                    break;
                }
                break;
            case 21:
                kw1 kw1Var6 = ((yu1) obj).n0;
                kw1Var6.C0.g1(i10, kw1Var6.O4);
                break;
            case 22:
                i6 = ((e) ((uv1) obj).a).currentAccount;
                ConnectionsManager.getInstance(i6).cancelRequest(i10, true);
                break;
            case 23:
                ((hwc) obj).a(Integer.valueOf(i10));
                break;
            case 24:
                ((hwc) obj).a(Integer.valueOf(i10));
                break;
            case 25:
                rd4 rd4Var = (rd4) obj;
                String i30 = od4.i(i10);
                if (i30 != null) {
                    od4.e.postRunnable(new hd4(i30, rd4Var, z2 ? 1 : 0));
                    break;
                }
                break;
            case 26:
                x72 x72Var = (x72) obj;
                UndoView undoView = x72Var.Q.N;
                if (i10 == x72Var.P && undoView.isShown()) {
                    undoView.d(1, true);
                    break;
                }
                break;
            case 27:
                a55 a55Var = (a55) obj;
                a55Var.getClass();
                try {
                    ((hs1) a55Var.b).scrollBy(0, i10);
                    break;
                } catch (Throwable th5) {
                    mf4.g(th5, true);
                    return;
                }
            case 28:
                vd2 vd2Var = ((hd2) obj).a;
                int i31 = vd2Var.P5;
                if (i10 == i31) {
                    eq0 eq0Var = (eq0) vd2Var.K5.get(i31);
                    if (eq0Var != null) {
                        pg0 pg0Var = eq0Var.s;
                        if (pg0Var != null) {
                            pg0Var.setState(StateSet.NOTHING);
                        }
                        eq0Var.c(false);
                        if (!vd2Var.S5.r1) {
                            if (eq0Var.j != null) {
                                vd2Var.n();
                            } else if (eq0Var.i != null) {
                                vd2Var.n();
                                pd2 pd2Var = vd2Var.hb;
                                if (pd2Var != null) {
                                    pd2Var.l0(vd2Var, eq0Var.i);
                                }
                            }
                        }
                    }
                    vd2Var.P5 = -1;
                    vd2Var.q2();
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
