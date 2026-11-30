// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a71 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ e71 f;

    public /* synthetic */ h61(a71 a71Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, e71 e71Var, byte b) {
        this.a = b;
        this.b = a71Var;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = e71Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [int] */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        ?? r15;
        boolean z;
        v61 v61Var;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                a71 a71Var = this.b;
                ArrayList arrayList = this.c;
                ArrayList arrayList2 = this.d;
                ArrayList arrayList3 = this.e;
                e71 e71Var = this.f;
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                if (arrayList.isEmpty()) {
                    i = 0;
                } else {
                    try {
                        i = 0;
                    } catch (Exception e) {
                        e = e;
                        i = 0;
                    }
                    try {
                        a71Var.getMessagesStorage().m0(arrayList, arrayList4, false);
                    } catch (Exception e2) {
                        e = e2;
                        ed4.g(e, true);
                        if (!arrayList2.isEmpty()) {
                        }
                        i2 = i;
                        while (i2 < arrayList3.size()) {
                        }
                        Collections.sort(arrayList3, new ta((byte) 12));
                        hl.d3(new h61(a71Var, arrayList4, arrayList5, arrayList3, e71Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    try {
                        a71Var.getMessagesStorage().R(TextUtils.join(",", arrayList2), arrayList5);
                    } catch (Exception e3) {
                        ed4.g(e3, true);
                    }
                }
                i2 = i;
                while (i2 < arrayList3.size()) {
                    if (((u61) arrayList3.get(i2)).c <= 0) {
                        arrayList3.remove(i2);
                        i2--;
                    }
                    i2++;
                }
                Collections.sort(arrayList3, new ta((byte) 12));
                hl.d3(new h61(a71Var, arrayList4, arrayList5, arrayList3, e71Var, (byte) 1));
            default:
                a71 a71Var2 = this.b;
                ArrayList arrayList6 = this.c;
                ArrayList arrayList7 = this.d;
                ArrayList arrayList8 = this.e;
                e71 e71Var2 = this.f;
                a71Var2.getMessagesController().j4(arrayList6, true);
                a71Var2.getMessagesController().c4(arrayList7, true);
                boolean z3 = false;
                u61 u61Var = null;
                int i3 = 0;
                while (i3 < arrayList8.size()) {
                    u61 u61Var2 = (u61) arrayList8.get(i3);
                    if (a71Var2.getMessagesController().b2(u61Var2.a) == null) {
                        u61Var2.a = Long.MAX_VALUE;
                        if (u61Var != null) {
                            SparseArray sparseArray = u61Var.d;
                            int i4 = 0;
                            while (true) {
                                SparseArray sparseArray2 = u61Var2.d;
                                if (i4 < sparseArray2.size()) {
                                    int keyAt = sparseArray2.keyAt(i4);
                                    v61 v61Var2 = (v61) sparseArray2.valueAt(i4);
                                    v61 v61Var3 = (v61) sparseArray.get(keyAt, z3);
                                    if (v61Var3 == null) {
                                        v61Var = new v61();
                                        sparseArray.put(keyAt, v61Var);
                                    } else {
                                        v61Var = v61Var3;
                                    }
                                    v61Var2.getClass();
                                    v61Var.a += v61Var2.a;
                                    u61Var.c += v61Var2.a;
                                    v61Var.b.addAll(v61Var2.b);
                                    i4++;
                                    z2 = z2;
                                    z3 = false;
                                } else {
                                    boolean z4 = z2;
                                    u61Var.b += u61Var2.b;
                                    arrayList8.remove(i3);
                                    i3--;
                                    z = z4 ? 1 : 0;
                                    r15 = z4;
                                }
                            }
                        } else {
                            r15 = z2;
                            u61Var = u61Var2;
                            z = false;
                        }
                        if (z) {
                            Collections.sort(arrayList8, new ta((byte) 12));
                        }
                    } else {
                        r15 = z2;
                    }
                    i3 += r15;
                    z2 = r15;
                    z3 = false;
                }
                boolean z5 = z2;
                e71Var2.b = arrayList8;
                LongSparseArray longSparseArray = e71Var2.c;
                longSparseArray.clear();
                int size = arrayList8.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList8.get(i5);
                    i5++;
                    u61 u61Var3 = (u61) obj;
                    longSparseArray.put(u61Var3.a, u61Var3);
                }
                if (!a71.i0) {
                    a71Var2.e0 = e71Var2;
                    m61 m61Var = a71Var2.N;
                    if (m61Var != null) {
                        m61Var.setCacheModel(e71Var2);
                    }
                    a71Var2.z0(z5);
                    a71Var2.x0();
                    if (a71Var2.Y != null && !a71Var2.L && System.currentTimeMillis() - a71Var2.b0 > 120) {
                        o61 o61Var = a71Var2.Y;
                        long j = a71Var2.H;
                        boolean z6 = j > 0;
                        long j2 = a71Var2.I;
                        float f = 0.0f;
                        float f2 = j2 <= 0 ? 0.0f : j / j2;
                        if (a71Var2.J > 0 && j2 > 0) {
                            f = (j2 - r8) / j2;
                        }
                        o61Var.b(f2, f, z6);
                        break;
                    }
                }
                break;
        }
    }
}
