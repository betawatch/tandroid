// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class k71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d81 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ h81 f;

    public /* synthetic */ k71(d81 d81Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, h81 h81Var, byte b) {
        this.a = b;
        this.b = d81Var;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = h81Var;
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
        y71 y71Var;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                d81 d81Var = this.b;
                ArrayList arrayList = this.c;
                ArrayList arrayList2 = this.d;
                ArrayList arrayList3 = this.e;
                h81 h81Var = this.f;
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
                        d81Var.getMessagesStorage().m0(arrayList, arrayList4, false);
                    } catch (Exception e2) {
                        e = e2;
                        if4.g(e, true);
                        if (!arrayList2.isEmpty()) {
                        }
                        i2 = i;
                        while (i2 < arrayList3.size()) {
                        }
                        Collections.sort(arrayList3, new va((byte) 12));
                        ul.e3(new k71(d81Var, arrayList4, arrayList5, arrayList3, h81Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    try {
                        d81Var.getMessagesStorage().R(TextUtils.join(",", arrayList2), arrayList5);
                    } catch (Exception e3) {
                        if4.g(e3, true);
                    }
                }
                i2 = i;
                while (i2 < arrayList3.size()) {
                    if (((x71) arrayList3.get(i2)).c <= 0) {
                        arrayList3.remove(i2);
                        i2--;
                    }
                    i2++;
                }
                Collections.sort(arrayList3, new va((byte) 12));
                ul.e3(new k71(d81Var, arrayList4, arrayList5, arrayList3, h81Var, (byte) 1));
            default:
                d81 d81Var2 = this.b;
                ArrayList arrayList6 = this.c;
                ArrayList arrayList7 = this.d;
                ArrayList arrayList8 = this.e;
                h81 h81Var2 = this.f;
                d81Var2.getMessagesController().k4(arrayList6, true);
                d81Var2.getMessagesController().d4(arrayList7, true);
                boolean z3 = false;
                x71 x71Var = null;
                int i3 = 0;
                while (i3 < arrayList8.size()) {
                    x71 x71Var2 = (x71) arrayList8.get(i3);
                    if (d81Var2.getMessagesController().b2(x71Var2.a) == null) {
                        x71Var2.a = Long.MAX_VALUE;
                        if (x71Var != null) {
                            SparseArray sparseArray = x71Var.d;
                            int i4 = 0;
                            while (true) {
                                SparseArray sparseArray2 = x71Var2.d;
                                if (i4 < sparseArray2.size()) {
                                    int keyAt = sparseArray2.keyAt(i4);
                                    y71 y71Var2 = (y71) sparseArray2.valueAt(i4);
                                    y71 y71Var3 = (y71) sparseArray.get(keyAt, z3);
                                    if (y71Var3 == null) {
                                        y71Var = new y71();
                                        sparseArray.put(keyAt, y71Var);
                                    } else {
                                        y71Var = y71Var3;
                                    }
                                    y71Var2.getClass();
                                    y71Var.a += y71Var2.a;
                                    x71Var.c += y71Var2.a;
                                    y71Var.b.addAll(y71Var2.b);
                                    i4++;
                                    z2 = z2;
                                    z3 = false;
                                } else {
                                    boolean z4 = z2;
                                    x71Var.b += x71Var2.b;
                                    arrayList8.remove(i3);
                                    i3--;
                                    z = z4 ? 1 : 0;
                                    r15 = z4;
                                }
                            }
                        } else {
                            r15 = z2;
                            x71Var = x71Var2;
                            z = false;
                        }
                        if (z) {
                            Collections.sort(arrayList8, new va((byte) 12));
                        }
                    } else {
                        r15 = z2;
                    }
                    i3 += r15;
                    z2 = r15;
                    z3 = false;
                }
                boolean z5 = z2;
                h81Var2.b = arrayList8;
                LongSparseArray longSparseArray = h81Var2.c;
                longSparseArray.clear();
                int size = arrayList8.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList8.get(i5);
                    i5++;
                    x71 x71Var3 = (x71) obj;
                    longSparseArray.put(x71Var3.a, x71Var3);
                }
                if (!d81.i0) {
                    d81Var2.e0 = h81Var2;
                    p71 p71Var = d81Var2.N;
                    if (p71Var != null) {
                        p71Var.setCacheModel(h81Var2);
                    }
                    d81Var2.A0(z5);
                    d81Var2.y0();
                    if (d81Var2.Y != null && !d81Var2.L && System.currentTimeMillis() - d81Var2.b0 > 120) {
                        r71 r71Var = d81Var2.Y;
                        long j = d81Var2.H;
                        boolean z6 = j > 0;
                        long j2 = d81Var2.I;
                        float f = 0.0f;
                        float f2 = j2 <= 0 ? 0.0f : j / j2;
                        if (d81Var2.J > 0 && j2 > 0) {
                            f = (j2 - r8) / j2;
                        }
                        r71Var.b(f2, f, z6);
                        break;
                    }
                }
                break;
        }
    }
}
