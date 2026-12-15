// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l81 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ p81 f;

    public /* synthetic */ s71(l81 l81Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, p81 p81Var, byte b) {
        this.a = b;
        this.b = l81Var;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = p81Var;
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
        g81 g81Var;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                l81 l81Var = this.b;
                ArrayList arrayList = this.c;
                ArrayList arrayList2 = this.d;
                ArrayList arrayList3 = this.e;
                p81 p81Var = this.f;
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
                        l81Var.getMessagesStorage().m0(arrayList, arrayList4, false);
                    } catch (Exception e2) {
                        e = e2;
                        cg4.g(e, true);
                        if (!arrayList2.isEmpty()) {
                        }
                        i2 = i;
                        while (i2 < arrayList3.size()) {
                        }
                        Collections.sort(arrayList3, new wa((byte) 12));
                        bm.f3(new s71(l81Var, arrayList4, arrayList5, arrayList3, p81Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    try {
                        l81Var.getMessagesStorage().R(TextUtils.join(",", arrayList2), arrayList5);
                    } catch (Exception e3) {
                        cg4.g(e3, true);
                    }
                }
                i2 = i;
                while (i2 < arrayList3.size()) {
                    if (((f81) arrayList3.get(i2)).c <= 0) {
                        arrayList3.remove(i2);
                        i2--;
                    }
                    i2++;
                }
                Collections.sort(arrayList3, new wa((byte) 12));
                bm.f3(new s71(l81Var, arrayList4, arrayList5, arrayList3, p81Var, (byte) 1));
            default:
                l81 l81Var2 = this.b;
                ArrayList arrayList6 = this.c;
                ArrayList arrayList7 = this.d;
                ArrayList arrayList8 = this.e;
                p81 p81Var2 = this.f;
                l81Var2.getMessagesController().k4(arrayList6, true);
                l81Var2.getMessagesController().d4(arrayList7, true);
                boolean z3 = false;
                f81 f81Var = null;
                int i3 = 0;
                while (i3 < arrayList8.size()) {
                    f81 f81Var2 = (f81) arrayList8.get(i3);
                    if (l81Var2.getMessagesController().b2(f81Var2.a) == null) {
                        f81Var2.a = Long.MAX_VALUE;
                        if (f81Var != null) {
                            SparseArray sparseArray = f81Var.d;
                            int i4 = 0;
                            while (true) {
                                SparseArray sparseArray2 = f81Var2.d;
                                if (i4 < sparseArray2.size()) {
                                    int keyAt = sparseArray2.keyAt(i4);
                                    g81 g81Var2 = (g81) sparseArray2.valueAt(i4);
                                    g81 g81Var3 = (g81) sparseArray.get(keyAt, z3);
                                    if (g81Var3 == null) {
                                        g81Var = new g81();
                                        sparseArray.put(keyAt, g81Var);
                                    } else {
                                        g81Var = g81Var3;
                                    }
                                    g81Var2.getClass();
                                    g81Var.a += g81Var2.a;
                                    f81Var.c += g81Var2.a;
                                    g81Var.b.addAll(g81Var2.b);
                                    i4++;
                                    z2 = z2;
                                    z3 = false;
                                } else {
                                    boolean z4 = z2;
                                    f81Var.b += f81Var2.b;
                                    arrayList8.remove(i3);
                                    i3--;
                                    z = z4 ? 1 : 0;
                                    r15 = z4;
                                }
                            }
                        } else {
                            r15 = z2;
                            f81Var = f81Var2;
                            z = false;
                        }
                        if (z) {
                            Collections.sort(arrayList8, new wa((byte) 12));
                        }
                    } else {
                        r15 = z2;
                    }
                    i3 += r15;
                    z2 = r15;
                    z3 = false;
                }
                boolean z5 = z2;
                p81Var2.b = arrayList8;
                LongSparseArray longSparseArray = p81Var2.c;
                longSparseArray.clear();
                int size = arrayList8.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList8.get(i5);
                    i5++;
                    f81 f81Var3 = (f81) obj;
                    longSparseArray.put(f81Var3.a, f81Var3);
                }
                if (!l81.i0) {
                    l81Var2.e0 = p81Var2;
                    x71 x71Var = l81Var2.N;
                    if (x71Var != null) {
                        x71Var.setCacheModel(p81Var2);
                    }
                    l81Var2.B0(z5);
                    l81Var2.z0();
                    if (l81Var2.Y != null && !l81Var2.L && System.currentTimeMillis() - l81Var2.b0 > 120) {
                        z71 z71Var = l81Var2.Y;
                        long j = l81Var2.H;
                        boolean z6 = j > 0;
                        long j2 = l81Var2.I;
                        float f = 0.0f;
                        float f2 = j2 <= 0 ? 0.0f : j / j2;
                        if (l81Var2.J > 0 && j2 > 0) {
                            f = (j2 - r8) / j2;
                        }
                        z71Var.b(f2, f, z6);
                        break;
                    }
                }
                break;
        }
    }
}
