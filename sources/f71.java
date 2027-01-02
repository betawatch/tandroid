// default package

import android.os.StatFs;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b81 b;

    public /* synthetic */ f71(b81 b81Var, byte b) {
        this.a = b;
        this.b = b81Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object[] objArr = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                b81 b81Var = this.b;
                b81Var.resumeDelayedFragmentAnimation();
                b81Var.O = false;
                b81Var.I0(true);
                b81Var.G0();
                break;
            case 1:
                b81 b81Var2 = this.b;
                b81Var2.getFileLoader().d.c();
                f81 f81Var = new f81(false);
                LongSparseArray longSparseArray = new LongSparseArray();
                b81Var2.s0(sc4.k(4), 6, longSparseArray, f81Var);
                b81Var2.s0(sc4.k(0), 0, longSparseArray, f81Var);
                b81Var2.s0(sc4.k(100), 0, longSparseArray, f81Var);
                b81Var2.s0(sc4.k(2), 1, longSparseArray, f81Var);
                b81Var2.s0(sc4.k(101), 1, longSparseArray, f81Var);
                b81Var2.s0(sc4.k(1), 4, longSparseArray, f81Var);
                b81Var2.s0(sc4.k(6), 6, longSparseArray, f81Var);
                b81Var2.s0(sc4.k(3), 2, longSparseArray, f81Var);
                b81Var2.s0(sc4.k(5), 2, longSparseArray, f81Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < longSparseArray.size(); i++) {
                    u71 u71Var = (u71) longSparseArray.valueAt(i);
                    arrayList.add(u71Var);
                    if (b81Var2.getMessagesController().f2(((u71) arrayList.get(i)).a) == null) {
                        long j = u71Var.a;
                        if (j > 0) {
                            arrayList2.add(Long.valueOf(j));
                        } else {
                            arrayList3.add(Long.valueOf(j));
                        }
                    }
                }
                Collections.sort(f81Var.d, new wa((byte) 14));
                Collections.sort(f81Var.e, new wa((byte) 14));
                Collections.sort(f81Var.f, new wa((byte) 14));
                Collections.sort(f81Var.g, new wa((byte) 14));
                Collections.sort(f81Var.h, new wa((byte) 14));
                b81Var2.getMessagesStorage().a.b(new h71(b81Var2, arrayList2, arrayList3, arrayList, f81Var, (byte) 0));
                break;
            default:
                b81 b81Var3 = this.b;
                b81Var3.f = b81.v0(sc4.k(4), 5);
                if (!b81.l0) {
                    b81Var3.n = b81.v0(sc4.k(4), 4);
                    if (!b81.l0) {
                        long v0 = b81.v0(sc4.k(0), 0);
                        b81Var3.y = v0;
                        b81Var3.y = b81.v0(sc4.k(100), 0) + v0;
                        if (!b81.l0) {
                            long v02 = b81.v0(sc4.k(2), 0);
                            b81Var3.H = v02;
                            b81Var3.H = b81.v0(sc4.k(101), 0) + v02;
                            if (!b81.l0) {
                                b81Var3.I = b81.v0(pm.R0(), 1);
                                boolean z = i21.a;
                                if (!b81.l0) {
                                    long v03 = b81.v0(sc4.k(3), 1);
                                    b81Var3.r = v03;
                                    b81Var3.r = b81.v0(sc4.k(5), 1) + v03;
                                    if (!b81.l0) {
                                        long v04 = b81.v0(sc4.k(3), 2);
                                        b81Var3.x = v04;
                                        b81Var3.x = b81.v0(sc4.k(5), 2) + v04;
                                        if (!b81.l0) {
                                            b81Var3.J = b81.v0(new File(sc4.k(4), "acache"), 0);
                                            if (!b81.l0) {
                                                b81Var3.h = b81.v0(sc4.k(4), 3);
                                                if (!b81.l0) {
                                                    b81Var3.J += b81Var3.h;
                                                    b81Var3.s = b81.v0(sc4.k(1), 0);
                                                    b81Var3.w = b81.v0(sc4.k(6), 0);
                                                    if (!b81.l0) {
                                                        long j2 = b81Var3.f + b81Var3.n + b81Var3.H + b81Var3.I + b81Var3.s + b81Var3.y + b81Var3.r + b81Var3.x + b81Var3.w + b81Var3.J;
                                                        b81.n0 = Long.valueOf(j2);
                                                        b81Var3.K = j2;
                                                        b81.m0 = System.currentTimeMillis();
                                                        ArrayList g1 = pm.g1();
                                                        File file = (File) g1.get(0);
                                                        file.getAbsolutePath();
                                                        if (!TextUtils.isEmpty(yda.c0)) {
                                                            int size = g1.size();
                                                            for (int i2 = 0; i2 < size; i2++) {
                                                                File file2 = (File) g1.get(i2);
                                                                if (file2.getAbsolutePath().startsWith(yda.c0)) {
                                                                    file = file2;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            StatFs statFs = new StatFs(file.getPath());
                                                            long blockSizeLong = statFs.getBlockSizeLong();
                                                            long availableBlocksLong = statFs.getAvailableBlocksLong();
                                                            b81Var3.L = statFs.getBlockCountLong() * blockSizeLong;
                                                            b81Var3.M = availableBlocksLong * blockSizeLong;
                                                        } catch (Exception e) {
                                                            xc4.g(e, true);
                                                        }
                                                        pm.h3(new f71(b81Var3, objArr == true ? 1 : 0));
                                                        fd4 fd4Var = b81Var3.getFileLoader().d;
                                                        fd4Var.d();
                                                        fd4Var.a.b(new f71(b81Var3, b));
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                break;
        }
    }
}
