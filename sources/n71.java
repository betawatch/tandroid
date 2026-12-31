// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class n71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h81 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ l81 f;

    public /* synthetic */ n71(h81 h81Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, l81 l81Var, byte b) {
        this.a = b;
        this.b = h81Var;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = l81Var;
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
        b81 b81Var;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                h81 h81Var = this.b;
                ArrayList arrayList = this.c;
                ArrayList arrayList2 = this.d;
                ArrayList arrayList3 = this.e;
                l81 l81Var = this.f;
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
                        h81Var.getMessagesStorage().o0(arrayList, arrayList4, false);
                    } catch (Exception e2) {
                        e = e2;
                        qe4.g(e, true);
                        if (!arrayList2.isEmpty()) {
                        }
                        i2 = i;
                        while (i2 < arrayList3.size()) {
                        }
                        Collections.sort(arrayList3, new wa((byte) 12));
                        pm.h3(new n71(h81Var, arrayList4, arrayList5, arrayList3, l81Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    try {
                        h81Var.getMessagesStorage().T(TextUtils.join(",", arrayList2), arrayList5);
                    } catch (Exception e3) {
                        qe4.g(e3, true);
                    }
                }
                i2 = i;
                while (i2 < arrayList3.size()) {
                    if (((a81) arrayList3.get(i2)).c <= 0) {
                        arrayList3.remove(i2);
                        i2--;
                    }
                    i2++;
                }
                Collections.sort(arrayList3, new wa((byte) 12));
                pm.h3(new n71(h81Var, arrayList4, arrayList5, arrayList3, l81Var, (byte) 1));
            default:
                h81 h81Var2 = this.b;
                ArrayList arrayList6 = this.c;
                ArrayList arrayList7 = this.d;
                ArrayList arrayList8 = this.e;
                l81 l81Var2 = this.f;
                h81Var2.getMessagesController().o4(arrayList6, true);
                h81Var2.getMessagesController().h4(arrayList7, true);
                boolean z3 = false;
                a81 a81Var = null;
                int i3 = 0;
                while (i3 < arrayList8.size()) {
                    a81 a81Var2 = (a81) arrayList8.get(i3);
                    if (h81Var2.getMessagesController().f2(a81Var2.a) == null) {
                        a81Var2.a = Long.MAX_VALUE;
                        if (a81Var != null) {
                            SparseArray sparseArray = a81Var.d;
                            int i4 = 0;
                            while (true) {
                                SparseArray sparseArray2 = a81Var2.d;
                                if (i4 < sparseArray2.size()) {
                                    int keyAt = sparseArray2.keyAt(i4);
                                    b81 b81Var2 = (b81) sparseArray2.valueAt(i4);
                                    b81 b81Var3 = (b81) sparseArray.get(keyAt, z3);
                                    if (b81Var3 == null) {
                                        b81Var = new b81();
                                        sparseArray.put(keyAt, b81Var);
                                    } else {
                                        b81Var = b81Var3;
                                    }
                                    b81Var2.getClass();
                                    b81Var.a += b81Var2.a;
                                    a81Var.c += b81Var2.a;
                                    b81Var.b.addAll(b81Var2.b);
                                    i4++;
                                    z2 = z2;
                                    z3 = false;
                                } else {
                                    boolean z4 = z2;
                                    a81Var.b += a81Var2.b;
                                    arrayList8.remove(i3);
                                    i3--;
                                    z = z4 ? 1 : 0;
                                    r15 = z4;
                                }
                            }
                        } else {
                            r15 = z2;
                            a81Var = a81Var2;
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
                l81Var2.b = arrayList8;
                LongSparseArray longSparseArray = l81Var2.c;
                longSparseArray.clear();
                int size = arrayList8.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList8.get(i5);
                    i5++;
                    a81 a81Var3 = (a81) obj;
                    longSparseArray.put(a81Var3.a, a81Var3);
                }
                if (!h81.l0) {
                    h81Var2.h0 = l81Var2;
                    s71 s71Var = h81Var2.Q;
                    if (s71Var != null) {
                        s71Var.setCacheModel(l81Var2);
                    }
                    h81Var2.I0(z5);
                    h81Var2.F0();
                    if (h81Var2.b0 != null && !h81Var2.O && System.currentTimeMillis() - h81Var2.e0 > 120) {
                        u71 u71Var = h81Var2.b0;
                        long j = h81Var2.K;
                        boolean z6 = j > 0;
                        long j2 = h81Var2.L;
                        float f = 0.0f;
                        float f2 = j2 <= 0 ? 0.0f : j / j2;
                        if (h81Var2.M > 0 && j2 > 0) {
                            f = (j2 - r8) / j2;
                        }
                        u71Var.b(f2, f, z6);
                        break;
                    }
                }
                break;
        }
    }
}
