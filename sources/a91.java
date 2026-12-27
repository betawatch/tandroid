// default package

import android.os.StatFs;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w91 b;

    public /* synthetic */ a91(w91 w91Var, byte b) {
        this.a = b;
        this.b = w91Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object[] objArr = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                w91 w91Var = this.b;
                w91Var.resumeDelayedFragmentAnimation();
                w91Var.O = false;
                w91Var.I0(true);
                w91Var.G0();
                break;
            case 1:
                w91 w91Var2 = this.b;
                w91Var2.getFileLoader().d.c();
                aa1 aa1Var = new aa1(false);
                LongSparseArray longSparseArray = new LongSparseArray();
                w91Var2.s0(gk4.k(4), 6, longSparseArray, aa1Var);
                w91Var2.s0(gk4.k(0), 0, longSparseArray, aa1Var);
                w91Var2.s0(gk4.k(100), 0, longSparseArray, aa1Var);
                w91Var2.s0(gk4.k(2), 1, longSparseArray, aa1Var);
                w91Var2.s0(gk4.k(101), 1, longSparseArray, aa1Var);
                w91Var2.s0(gk4.k(1), 4, longSparseArray, aa1Var);
                w91Var2.s0(gk4.k(6), 6, longSparseArray, aa1Var);
                w91Var2.s0(gk4.k(3), 2, longSparseArray, aa1Var);
                w91Var2.s0(gk4.k(5), 2, longSparseArray, aa1Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < longSparseArray.size(); i++) {
                    p91 p91Var = (p91) longSparseArray.valueAt(i);
                    arrayList.add(p91Var);
                    if (w91Var2.getMessagesController().f2(((p91) arrayList.get(i)).a) == null) {
                        long j = p91Var.a;
                        if (j > 0) {
                            arrayList2.add(Long.valueOf(j));
                        } else {
                            arrayList3.add(Long.valueOf(j));
                        }
                    }
                }
                Collections.sort(aa1Var.d, new wa((byte) 14));
                Collections.sort(aa1Var.e, new wa((byte) 14));
                Collections.sort(aa1Var.f, new wa((byte) 14));
                Collections.sort(aa1Var.g, new wa((byte) 14));
                Collections.sort(aa1Var.h, new wa((byte) 14));
                w91Var2.getMessagesStorage().a.b(new c91(w91Var2, arrayList2, arrayList3, arrayList, aa1Var, (byte) 0));
                break;
            default:
                w91 w91Var3 = this.b;
                w91Var3.f = w91.v0(gk4.k(4), 5);
                if (!w91.l0) {
                    w91Var3.n = w91.v0(gk4.k(4), 4);
                    if (!w91.l0) {
                        long v0 = w91.v0(gk4.k(0), 0);
                        w91Var3.y = v0;
                        w91Var3.y = w91.v0(gk4.k(100), 0) + v0;
                        if (!w91.l0) {
                            long v02 = w91.v0(gk4.k(2), 0);
                            w91Var3.H = v02;
                            w91Var3.H = w91.v0(gk4.k(101), 0) + v02;
                            if (!w91.l0) {
                                w91Var3.I = w91.v0(an.R0(), 1);
                                boolean z = z31.a;
                                if (!w91.l0) {
                                    long v03 = w91.v0(gk4.k(3), 1);
                                    w91Var3.r = v03;
                                    w91Var3.r = w91.v0(gk4.k(5), 1) + v03;
                                    if (!w91.l0) {
                                        long v04 = w91.v0(gk4.k(3), 2);
                                        w91Var3.x = v04;
                                        w91Var3.x = w91.v0(gk4.k(5), 2) + v04;
                                        if (!w91.l0) {
                                            w91Var3.J = w91.v0(new File(gk4.k(4), "acache"), 0);
                                            if (!w91.l0) {
                                                w91Var3.h = w91.v0(gk4.k(4), 3);
                                                if (!w91.l0) {
                                                    w91Var3.J += w91Var3.h;
                                                    w91Var3.s = w91.v0(gk4.k(1), 0);
                                                    w91Var3.w = w91.v0(gk4.k(6), 0);
                                                    if (!w91.l0) {
                                                        long j2 = w91Var3.f + w91Var3.n + w91Var3.H + w91Var3.I + w91Var3.s + w91Var3.y + w91Var3.r + w91Var3.x + w91Var3.w + w91Var3.J;
                                                        w91.n0 = Long.valueOf(j2);
                                                        w91Var3.K = j2;
                                                        w91.m0 = System.currentTimeMillis();
                                                        ArrayList g1 = an.g1();
                                                        File file = (File) g1.get(0);
                                                        file.getAbsolutePath();
                                                        if (!TextUtils.isEmpty(pwa.c0)) {
                                                            int size = g1.size();
                                                            for (int i2 = 0; i2 < size; i2++) {
                                                                File file2 = (File) g1.get(i2);
                                                                if (file2.getAbsolutePath().startsWith(pwa.c0)) {
                                                                    file = file2;
                                                                }
                                                            }
                                                        }
                                                        try {
                                                            StatFs statFs = new StatFs(file.getPath());
                                                            long blockSizeLong = statFs.getBlockSizeLong();
                                                            long availableBlocksLong = statFs.getAvailableBlocksLong();
                                                            w91Var3.L = statFs.getBlockCountLong() * blockSizeLong;
                                                            w91Var3.M = availableBlocksLong * blockSizeLong;
                                                        } catch (Exception e) {
                                                            lk4.g(e, true);
                                                        }
                                                        an.h3(new a91(w91Var3, objArr == true ? 1 : 0));
                                                        tk4 tk4Var = w91Var3.getFileLoader().d;
                                                        tk4Var.d();
                                                        tk4Var.a.b(new a91(w91Var3, b));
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
