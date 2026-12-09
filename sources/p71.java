// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i81 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ m81 f;

    public /* synthetic */ p71(i81 i81Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, m81 m81Var, byte b) {
        this.a = b;
        this.b = i81Var;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = m81Var;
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
        d81 d81Var;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                i81 i81Var = this.b;
                ArrayList arrayList = this.c;
                ArrayList arrayList2 = this.d;
                ArrayList arrayList3 = this.e;
                m81 m81Var = this.f;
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
                        i81Var.getMessagesStorage().m0(arrayList, arrayList4, false);
                    } catch (Exception e2) {
                        e = e2;
                        mf4.g(e, true);
                        if (!arrayList2.isEmpty()) {
                        }
                        i2 = i;
                        while (i2 < arrayList3.size()) {
                        }
                        Collections.sort(arrayList3, new wa((byte) 12));
                        bm.f3(new p71(i81Var, arrayList4, arrayList5, arrayList3, m81Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    try {
                        i81Var.getMessagesStorage().R(TextUtils.join(",", arrayList2), arrayList5);
                    } catch (Exception e3) {
                        mf4.g(e3, true);
                    }
                }
                i2 = i;
                while (i2 < arrayList3.size()) {
                    if (((c81) arrayList3.get(i2)).c <= 0) {
                        arrayList3.remove(i2);
                        i2--;
                    }
                    i2++;
                }
                Collections.sort(arrayList3, new wa((byte) 12));
                bm.f3(new p71(i81Var, arrayList4, arrayList5, arrayList3, m81Var, (byte) 1));
            default:
                i81 i81Var2 = this.b;
                ArrayList arrayList6 = this.c;
                ArrayList arrayList7 = this.d;
                ArrayList arrayList8 = this.e;
                m81 m81Var2 = this.f;
                i81Var2.getMessagesController().k4(arrayList6, true);
                i81Var2.getMessagesController().d4(arrayList7, true);
                boolean z3 = false;
                c81 c81Var = null;
                int i3 = 0;
                while (i3 < arrayList8.size()) {
                    c81 c81Var2 = (c81) arrayList8.get(i3);
                    if (i81Var2.getMessagesController().b2(c81Var2.a) == null) {
                        c81Var2.a = Long.MAX_VALUE;
                        if (c81Var != null) {
                            SparseArray sparseArray = c81Var.d;
                            int i4 = 0;
                            while (true) {
                                SparseArray sparseArray2 = c81Var2.d;
                                if (i4 < sparseArray2.size()) {
                                    int keyAt = sparseArray2.keyAt(i4);
                                    d81 d81Var2 = (d81) sparseArray2.valueAt(i4);
                                    d81 d81Var3 = (d81) sparseArray.get(keyAt, z3);
                                    if (d81Var3 == null) {
                                        d81Var = new d81();
                                        sparseArray.put(keyAt, d81Var);
                                    } else {
                                        d81Var = d81Var3;
                                    }
                                    d81Var2.getClass();
                                    d81Var.a += d81Var2.a;
                                    c81Var.c += d81Var2.a;
                                    d81Var.b.addAll(d81Var2.b);
                                    i4++;
                                    z2 = z2;
                                    z3 = false;
                                } else {
                                    boolean z4 = z2;
                                    c81Var.b += c81Var2.b;
                                    arrayList8.remove(i3);
                                    i3--;
                                    z = z4 ? 1 : 0;
                                    r15 = z4;
                                }
                            }
                        } else {
                            r15 = z2;
                            c81Var = c81Var2;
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
                m81Var2.b = arrayList8;
                LongSparseArray longSparseArray = m81Var2.c;
                longSparseArray.clear();
                int size = arrayList8.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList8.get(i5);
                    i5++;
                    c81 c81Var3 = (c81) obj;
                    longSparseArray.put(c81Var3.a, c81Var3);
                }
                if (!i81.i0) {
                    i81Var2.e0 = m81Var2;
                    u71 u71Var = i81Var2.N;
                    if (u71Var != null) {
                        u71Var.setCacheModel(m81Var2);
                    }
                    i81Var2.A0(z5);
                    i81Var2.y0();
                    if (i81Var2.Y != null && !i81Var2.L && System.currentTimeMillis() - i81Var2.b0 > 120) {
                        w71 w71Var = i81Var2.Y;
                        long j = i81Var2.H;
                        boolean z6 = j > 0;
                        long j2 = i81Var2.I;
                        float f = 0.0f;
                        float f2 = j2 <= 0 ? 0.0f : j / j2;
                        if (i81Var2.J > 0 && j2 > 0) {
                            f = (j2 - r8) / j2;
                        }
                        w71Var.b(f2, f, z6);
                        break;
                    }
                }
                break;
        }
    }
}
