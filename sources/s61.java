// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l71 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ p71 f;

    public /* synthetic */ s61(l71 l71Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, p71 p71Var, byte b) {
        this.a = b;
        this.b = l71Var;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = p71Var;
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
        g71 g71Var;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                l71 l71Var = this.b;
                ArrayList arrayList = this.c;
                ArrayList arrayList2 = this.d;
                ArrayList arrayList3 = this.e;
                p71 p71Var = this.f;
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
                        l71Var.getMessagesStorage().m0(arrayList, arrayList4, false);
                    } catch (Exception e2) {
                        e = e2;
                        ae4.g(e, true);
                        if (!arrayList2.isEmpty()) {
                        }
                        i2 = i;
                        while (i2 < arrayList3.size()) {
                        }
                        Collections.sort(arrayList3, new sa((byte) 12));
                        gl.d3(new s61(l71Var, arrayList4, arrayList5, arrayList3, p71Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    try {
                        l71Var.getMessagesStorage().R(TextUtils.join(",", arrayList2), arrayList5);
                    } catch (Exception e3) {
                        ae4.g(e3, true);
                    }
                }
                i2 = i;
                while (i2 < arrayList3.size()) {
                    if (((f71) arrayList3.get(i2)).c <= 0) {
                        arrayList3.remove(i2);
                        i2--;
                    }
                    i2++;
                }
                Collections.sort(arrayList3, new sa((byte) 12));
                gl.d3(new s61(l71Var, arrayList4, arrayList5, arrayList3, p71Var, (byte) 1));
            default:
                l71 l71Var2 = this.b;
                ArrayList arrayList6 = this.c;
                ArrayList arrayList7 = this.d;
                ArrayList arrayList8 = this.e;
                p71 p71Var2 = this.f;
                l71Var2.getMessagesController().j4(arrayList6, true);
                l71Var2.getMessagesController().c4(arrayList7, true);
                boolean z3 = false;
                f71 f71Var = null;
                int i3 = 0;
                while (i3 < arrayList8.size()) {
                    f71 f71Var2 = (f71) arrayList8.get(i3);
                    if (l71Var2.getMessagesController().b2(f71Var2.a) == null) {
                        f71Var2.a = Long.MAX_VALUE;
                        if (f71Var != null) {
                            SparseArray sparseArray = f71Var.d;
                            int i4 = 0;
                            while (true) {
                                SparseArray sparseArray2 = f71Var2.d;
                                if (i4 < sparseArray2.size()) {
                                    int keyAt = sparseArray2.keyAt(i4);
                                    g71 g71Var2 = (g71) sparseArray2.valueAt(i4);
                                    g71 g71Var3 = (g71) sparseArray.get(keyAt, z3);
                                    if (g71Var3 == null) {
                                        g71Var = new g71();
                                        sparseArray.put(keyAt, g71Var);
                                    } else {
                                        g71Var = g71Var3;
                                    }
                                    g71Var2.getClass();
                                    g71Var.a += g71Var2.a;
                                    f71Var.c += g71Var2.a;
                                    g71Var.b.addAll(g71Var2.b);
                                    i4++;
                                    z2 = z2;
                                    z3 = false;
                                } else {
                                    boolean z4 = z2;
                                    f71Var.b += f71Var2.b;
                                    arrayList8.remove(i3);
                                    i3--;
                                    z = z4 ? 1 : 0;
                                    r15 = z4;
                                }
                            }
                        } else {
                            r15 = z2;
                            f71Var = f71Var2;
                            z = false;
                        }
                        if (z) {
                            Collections.sort(arrayList8, new sa((byte) 12));
                        }
                    } else {
                        r15 = z2;
                    }
                    i3 += r15;
                    z2 = r15;
                    z3 = false;
                }
                boolean z5 = z2;
                p71Var2.b = arrayList8;
                LongSparseArray longSparseArray = p71Var2.c;
                longSparseArray.clear();
                int size = arrayList8.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList8.get(i5);
                    i5++;
                    f71 f71Var3 = (f71) obj;
                    longSparseArray.put(f71Var3.a, f71Var3);
                }
                if (!l71.i0) {
                    l71Var2.e0 = p71Var2;
                    x61 x61Var = l71Var2.N;
                    if (x61Var != null) {
                        x61Var.setCacheModel(p71Var2);
                    }
                    l71Var2.z0(z5);
                    l71Var2.x0();
                    if (l71Var2.Y != null && !l71Var2.L && System.currentTimeMillis() - l71Var2.b0 > 120) {
                        z61 z61Var = l71Var2.Y;
                        long j = l71Var2.H;
                        boolean z6 = j > 0;
                        long j2 = l71Var2.I;
                        float f = 0.0f;
                        float f2 = j2 <= 0 ? 0.0f : j / j2;
                        if (l71Var2.J > 0 && j2 > 0) {
                            f = (j2 - r8) / j2;
                        }
                        z61Var.b(f2, f, z6);
                        break;
                    }
                }
                break;
        }
    }
}
