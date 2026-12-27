// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x91 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ ba1 f;

    public /* synthetic */ d91(x91 x91Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ba1 ba1Var, byte b) {
        this.a = b;
        this.b = x91Var;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = ba1Var;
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
        r91 r91Var;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                x91 x91Var = this.b;
                ArrayList arrayList = this.c;
                ArrayList arrayList2 = this.d;
                ArrayList arrayList3 = this.e;
                ba1 ba1Var = this.f;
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
                        x91Var.getMessagesStorage().n0(arrayList, arrayList4, false);
                    } catch (Exception e2) {
                        e = e2;
                        mk4.g(e, true);
                        if (!arrayList2.isEmpty()) {
                        }
                        i2 = i;
                        while (i2 < arrayList3.size()) {
                        }
                        Collections.sort(arrayList3, new wa((byte) 12));
                        an.h3(new d91(x91Var, arrayList4, arrayList5, arrayList3, ba1Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    try {
                        x91Var.getMessagesStorage().S(TextUtils.join(",", arrayList2), arrayList5);
                    } catch (Exception e3) {
                        mk4.g(e3, true);
                    }
                }
                i2 = i;
                while (i2 < arrayList3.size()) {
                    if (((q91) arrayList3.get(i2)).c <= 0) {
                        arrayList3.remove(i2);
                        i2--;
                    }
                    i2++;
                }
                Collections.sort(arrayList3, new wa((byte) 12));
                an.h3(new d91(x91Var, arrayList4, arrayList5, arrayList3, ba1Var, (byte) 1));
            default:
                x91 x91Var2 = this.b;
                ArrayList arrayList6 = this.c;
                ArrayList arrayList7 = this.d;
                ArrayList arrayList8 = this.e;
                ba1 ba1Var2 = this.f;
                x91Var2.getMessagesController().q4(arrayList6, true);
                x91Var2.getMessagesController().j4(arrayList7, true);
                boolean z3 = false;
                q91 q91Var = null;
                int i3 = 0;
                while (i3 < arrayList8.size()) {
                    q91 q91Var2 = (q91) arrayList8.get(i3);
                    if (x91Var2.getMessagesController().f2(q91Var2.a) == null) {
                        q91Var2.a = Long.MAX_VALUE;
                        if (q91Var != null) {
                            SparseArray sparseArray = q91Var.d;
                            int i4 = 0;
                            while (true) {
                                SparseArray sparseArray2 = q91Var2.d;
                                if (i4 < sparseArray2.size()) {
                                    int keyAt = sparseArray2.keyAt(i4);
                                    r91 r91Var2 = (r91) sparseArray2.valueAt(i4);
                                    r91 r91Var3 = (r91) sparseArray.get(keyAt, z3);
                                    if (r91Var3 == null) {
                                        r91Var = new r91();
                                        sparseArray.put(keyAt, r91Var);
                                    } else {
                                        r91Var = r91Var3;
                                    }
                                    r91Var2.getClass();
                                    r91Var.a += r91Var2.a;
                                    q91Var.c += r91Var2.a;
                                    r91Var.b.addAll(r91Var2.b);
                                    i4++;
                                    z2 = z2;
                                    z3 = false;
                                } else {
                                    boolean z4 = z2;
                                    q91Var.b += q91Var2.b;
                                    arrayList8.remove(i3);
                                    i3--;
                                    z = z4 ? 1 : 0;
                                    r15 = z4;
                                }
                            }
                        } else {
                            r15 = z2;
                            q91Var = q91Var2;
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
                ba1Var2.b = arrayList8;
                LongSparseArray longSparseArray = ba1Var2.c;
                longSparseArray.clear();
                int size = arrayList8.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList8.get(i5);
                    i5++;
                    q91 q91Var3 = (q91) obj;
                    longSparseArray.put(q91Var3.a, q91Var3);
                }
                if (!x91.l0) {
                    x91Var2.h0 = ba1Var2;
                    i91 i91Var = x91Var2.Q;
                    if (i91Var != null) {
                        i91Var.setCacheModel(ba1Var2);
                    }
                    x91Var2.I0(z5);
                    x91Var2.G0();
                    if (x91Var2.b0 != null && !x91Var2.O && System.currentTimeMillis() - x91Var2.e0 > 120) {
                        k91 k91Var = x91Var2.b0;
                        long j = x91Var2.K;
                        boolean z6 = j > 0;
                        long j2 = x91Var2.L;
                        float f = 0.0f;
                        float f2 = j2 <= 0 ? 0.0f : j / j2;
                        if (x91Var2.M > 0 && j2 > 0) {
                            f = (j2 - r8) / j2;
                        }
                        k91Var.b(f2, f, z6);
                        break;
                    }
                }
                break;
        }
    }
}
