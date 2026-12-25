// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class h91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ba1 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ fa1 f;

    public /* synthetic */ h91(ba1 ba1Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, fa1 fa1Var, byte b) {
        this.a = b;
        this.b = ba1Var;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = fa1Var;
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
        v91 v91Var;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ba1 ba1Var = this.b;
                ArrayList arrayList = this.c;
                ArrayList arrayList2 = this.d;
                ArrayList arrayList3 = this.e;
                fa1 fa1Var = this.f;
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
                        ba1Var.getMessagesStorage().m0(arrayList, arrayList4, false);
                    } catch (Exception e2) {
                        e = e2;
                        rk4.g(e, true);
                        if (!arrayList2.isEmpty()) {
                        }
                        i2 = i;
                        while (i2 < arrayList3.size()) {
                        }
                        Collections.sort(arrayList3, new wa((byte) 12));
                        cn.g3(new h91(ba1Var, arrayList4, arrayList5, arrayList3, fa1Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    try {
                        ba1Var.getMessagesStorage().R(TextUtils.join(",", arrayList2), arrayList5);
                    } catch (Exception e3) {
                        rk4.g(e3, true);
                    }
                }
                i2 = i;
                while (i2 < arrayList3.size()) {
                    if (((u91) arrayList3.get(i2)).c <= 0) {
                        arrayList3.remove(i2);
                        i2--;
                    }
                    i2++;
                }
                Collections.sort(arrayList3, new wa((byte) 12));
                cn.g3(new h91(ba1Var, arrayList4, arrayList5, arrayList3, fa1Var, (byte) 1));
            default:
                ba1 ba1Var2 = this.b;
                ArrayList arrayList6 = this.c;
                ArrayList arrayList7 = this.d;
                ArrayList arrayList8 = this.e;
                fa1 fa1Var2 = this.f;
                ba1Var2.getMessagesController().p4(arrayList6, true);
                ba1Var2.getMessagesController().i4(arrayList7, true);
                boolean z3 = false;
                u91 u91Var = null;
                int i3 = 0;
                while (i3 < arrayList8.size()) {
                    u91 u91Var2 = (u91) arrayList8.get(i3);
                    if (ba1Var2.getMessagesController().f2(u91Var2.a) == null) {
                        u91Var2.a = Long.MAX_VALUE;
                        if (u91Var != null) {
                            SparseArray sparseArray = u91Var.d;
                            int i4 = 0;
                            while (true) {
                                SparseArray sparseArray2 = u91Var2.d;
                                if (i4 < sparseArray2.size()) {
                                    int keyAt = sparseArray2.keyAt(i4);
                                    v91 v91Var2 = (v91) sparseArray2.valueAt(i4);
                                    v91 v91Var3 = (v91) sparseArray.get(keyAt, z3);
                                    if (v91Var3 == null) {
                                        v91Var = new v91();
                                        sparseArray.put(keyAt, v91Var);
                                    } else {
                                        v91Var = v91Var3;
                                    }
                                    v91Var2.getClass();
                                    v91Var.a += v91Var2.a;
                                    u91Var.c += v91Var2.a;
                                    v91Var.b.addAll(v91Var2.b);
                                    i4++;
                                    z2 = z2;
                                    z3 = false;
                                } else {
                                    boolean z4 = z2;
                                    u91Var.b += u91Var2.b;
                                    arrayList8.remove(i3);
                                    i3--;
                                    z = z4 ? 1 : 0;
                                    r15 = z4;
                                }
                            }
                        } else {
                            r15 = z2;
                            u91Var = u91Var2;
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
                fa1Var2.b = arrayList8;
                LongSparseArray longSparseArray = fa1Var2.c;
                longSparseArray.clear();
                int size = arrayList8.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList8.get(i5);
                    i5++;
                    u91 u91Var3 = (u91) obj;
                    longSparseArray.put(u91Var3.a, u91Var3);
                }
                if (!ba1.l0) {
                    ba1Var2.h0 = fa1Var2;
                    m91 m91Var = ba1Var2.Q;
                    if (m91Var != null) {
                        m91Var.setCacheModel(fa1Var2);
                    }
                    ba1Var2.I0(z5);
                    ba1Var2.G0();
                    if (ba1Var2.b0 != null && !ba1Var2.O && System.currentTimeMillis() - ba1Var2.e0 > 120) {
                        o91 o91Var = ba1Var2.b0;
                        long j = ba1Var2.K;
                        boolean z6 = j > 0;
                        long j2 = ba1Var2.L;
                        float f = 0.0f;
                        float f2 = j2 <= 0 ? 0.0f : j / j2;
                        if (ba1Var2.M > 0 && j2 > 0) {
                            f = (j2 - r8) / j2;
                        }
                        o91Var.b(f2, f, z6);
                        break;
                    }
                }
                break;
        }
    }
}
