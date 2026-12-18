// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j81 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c91 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ g91 f;

    public /* synthetic */ j81(c91 c91Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, g91 g91Var, byte b) {
        this.a = b;
        this.b = c91Var;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = g91Var;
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
        x81 x81Var;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                c91 c91Var = this.b;
                ArrayList arrayList = this.c;
                ArrayList arrayList2 = this.d;
                ArrayList arrayList3 = this.e;
                g91 g91Var = this.f;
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
                        c91Var.getMessagesStorage().m0(arrayList, arrayList4, false);
                    } catch (Exception e2) {
                        e = e2;
                        pj4.g(e, true);
                        if (!arrayList2.isEmpty()) {
                        }
                        i2 = i;
                        while (i2 < arrayList3.size()) {
                        }
                        Collections.sort(arrayList3, new wa((byte) 12));
                        cm.f3(new j81(c91Var, arrayList4, arrayList5, arrayList3, g91Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    try {
                        c91Var.getMessagesStorage().R(TextUtils.join(",", arrayList2), arrayList5);
                    } catch (Exception e3) {
                        pj4.g(e3, true);
                    }
                }
                i2 = i;
                while (i2 < arrayList3.size()) {
                    if (((w81) arrayList3.get(i2)).c <= 0) {
                        arrayList3.remove(i2);
                        i2--;
                    }
                    i2++;
                }
                Collections.sort(arrayList3, new wa((byte) 12));
                cm.f3(new j81(c91Var, arrayList4, arrayList5, arrayList3, g91Var, (byte) 1));
            default:
                c91 c91Var2 = this.b;
                ArrayList arrayList6 = this.c;
                ArrayList arrayList7 = this.d;
                ArrayList arrayList8 = this.e;
                g91 g91Var2 = this.f;
                c91Var2.getMessagesController().k4(arrayList6, true);
                c91Var2.getMessagesController().d4(arrayList7, true);
                boolean z3 = false;
                w81 w81Var = null;
                int i3 = 0;
                while (i3 < arrayList8.size()) {
                    w81 w81Var2 = (w81) arrayList8.get(i3);
                    if (c91Var2.getMessagesController().b2(w81Var2.a) == null) {
                        w81Var2.a = Long.MAX_VALUE;
                        if (w81Var != null) {
                            SparseArray sparseArray = w81Var.d;
                            int i4 = 0;
                            while (true) {
                                SparseArray sparseArray2 = w81Var2.d;
                                if (i4 < sparseArray2.size()) {
                                    int keyAt = sparseArray2.keyAt(i4);
                                    x81 x81Var2 = (x81) sparseArray2.valueAt(i4);
                                    x81 x81Var3 = (x81) sparseArray.get(keyAt, z3);
                                    if (x81Var3 == null) {
                                        x81Var = new x81();
                                        sparseArray.put(keyAt, x81Var);
                                    } else {
                                        x81Var = x81Var3;
                                    }
                                    x81Var2.getClass();
                                    x81Var.a += x81Var2.a;
                                    w81Var.c += x81Var2.a;
                                    x81Var.b.addAll(x81Var2.b);
                                    i4++;
                                    z2 = z2;
                                    z3 = false;
                                } else {
                                    boolean z4 = z2;
                                    w81Var.b += w81Var2.b;
                                    arrayList8.remove(i3);
                                    i3--;
                                    z = z4 ? 1 : 0;
                                    r15 = z4;
                                }
                            }
                        } else {
                            r15 = z2;
                            w81Var = w81Var2;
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
                g91Var2.b = arrayList8;
                LongSparseArray longSparseArray = g91Var2.c;
                longSparseArray.clear();
                int size = arrayList8.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList8.get(i5);
                    i5++;
                    w81 w81Var3 = (w81) obj;
                    longSparseArray.put(w81Var3.a, w81Var3);
                }
                if (!c91.l0) {
                    c91Var2.h0 = g91Var2;
                    o81 o81Var = c91Var2.Q;
                    if (o81Var != null) {
                        o81Var.setCacheModel(g91Var2);
                    }
                    c91Var2.I0(z5);
                    c91Var2.G0();
                    if (c91Var2.b0 != null && !c91Var2.O && System.currentTimeMillis() - c91Var2.e0 > 120) {
                        q81 q81Var = c91Var2.b0;
                        long j = c91Var2.K;
                        boolean z6 = j > 0;
                        long j2 = c91Var2.L;
                        float f = 0.0f;
                        float f2 = j2 <= 0 ? 0.0f : j / j2;
                        if (c91Var2.M > 0 && j2 > 0) {
                            f = (j2 - r8) / j2;
                        }
                        q81Var.b(f2, f, z6);
                        break;
                    }
                }
                break;
        }
    }
}
