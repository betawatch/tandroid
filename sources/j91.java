// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ da1 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ ha1 f;

    public /* synthetic */ j91(da1 da1Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ha1 ha1Var, byte b) {
        this.a = b;
        this.b = da1Var;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = ha1Var;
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
        x91 x91Var;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                da1 da1Var = this.b;
                ArrayList arrayList = this.c;
                ArrayList arrayList2 = this.d;
                ArrayList arrayList3 = this.e;
                ha1 ha1Var = this.f;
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
                        da1Var.getMessagesStorage().m0(arrayList, arrayList4, false);
                    } catch (Exception e2) {
                        e = e2;
                        tk4.g(e, true);
                        if (!arrayList2.isEmpty()) {
                        }
                        i2 = i;
                        while (i2 < arrayList3.size()) {
                        }
                        Collections.sort(arrayList3, new wa((byte) 12));
                        cn.g3(new j91(da1Var, arrayList4, arrayList5, arrayList3, ha1Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    try {
                        da1Var.getMessagesStorage().R(TextUtils.join(",", arrayList2), arrayList5);
                    } catch (Exception e3) {
                        tk4.g(e3, true);
                    }
                }
                i2 = i;
                while (i2 < arrayList3.size()) {
                    if (((w91) arrayList3.get(i2)).c <= 0) {
                        arrayList3.remove(i2);
                        i2--;
                    }
                    i2++;
                }
                Collections.sort(arrayList3, new wa((byte) 12));
                cn.g3(new j91(da1Var, arrayList4, arrayList5, arrayList3, ha1Var, (byte) 1));
            default:
                da1 da1Var2 = this.b;
                ArrayList arrayList6 = this.c;
                ArrayList arrayList7 = this.d;
                ArrayList arrayList8 = this.e;
                ha1 ha1Var2 = this.f;
                da1Var2.getMessagesController().o4(arrayList6, true);
                da1Var2.getMessagesController().h4(arrayList7, true);
                boolean z3 = false;
                w91 w91Var = null;
                int i3 = 0;
                while (i3 < arrayList8.size()) {
                    w91 w91Var2 = (w91) arrayList8.get(i3);
                    if (da1Var2.getMessagesController().e2(w91Var2.a) == null) {
                        w91Var2.a = Long.MAX_VALUE;
                        if (w91Var != null) {
                            SparseArray sparseArray = w91Var.d;
                            int i4 = 0;
                            while (true) {
                                SparseArray sparseArray2 = w91Var2.d;
                                if (i4 < sparseArray2.size()) {
                                    int keyAt = sparseArray2.keyAt(i4);
                                    x91 x91Var2 = (x91) sparseArray2.valueAt(i4);
                                    x91 x91Var3 = (x91) sparseArray.get(keyAt, z3);
                                    if (x91Var3 == null) {
                                        x91Var = new x91();
                                        sparseArray.put(keyAt, x91Var);
                                    } else {
                                        x91Var = x91Var3;
                                    }
                                    x91Var2.getClass();
                                    x91Var.a += x91Var2.a;
                                    w91Var.c += x91Var2.a;
                                    x91Var.b.addAll(x91Var2.b);
                                    i4++;
                                    z2 = z2;
                                    z3 = false;
                                } else {
                                    boolean z4 = z2;
                                    w91Var.b += w91Var2.b;
                                    arrayList8.remove(i3);
                                    i3--;
                                    z = z4 ? 1 : 0;
                                    r15 = z4;
                                }
                            }
                        } else {
                            r15 = z2;
                            w91Var = w91Var2;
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
                ha1Var2.b = arrayList8;
                LongSparseArray longSparseArray = ha1Var2.c;
                longSparseArray.clear();
                int size = arrayList8.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList8.get(i5);
                    i5++;
                    w91 w91Var3 = (w91) obj;
                    longSparseArray.put(w91Var3.a, w91Var3);
                }
                if (!da1.l0) {
                    da1Var2.h0 = ha1Var2;
                    o91 o91Var = da1Var2.Q;
                    if (o91Var != null) {
                        o91Var.setCacheModel(ha1Var2);
                    }
                    da1Var2.I0(z5);
                    da1Var2.G0();
                    if (da1Var2.b0 != null && !da1Var2.O && System.currentTimeMillis() - da1Var2.e0 > 120) {
                        q91 q91Var = da1Var2.b0;
                        long j = da1Var2.K;
                        boolean z6 = j > 0;
                        long j2 = da1Var2.L;
                        float f = 0.0f;
                        float f2 = j2 <= 0 ? 0.0f : j / j2;
                        if (da1Var2.M > 0 && j2 > 0) {
                            f = (j2 - r8) / j2;
                        }
                        q91Var.b(f2, f, z6);
                        break;
                    }
                }
                break;
        }
    }
}
