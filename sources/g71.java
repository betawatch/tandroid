// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z71 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ d81 f;

    public /* synthetic */ g71(z71 z71Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, d81 d81Var, byte b) {
        this.a = b;
        this.b = z71Var;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = d81Var;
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
        u71 u71Var;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                z71 z71Var = this.b;
                ArrayList arrayList = this.c;
                ArrayList arrayList2 = this.d;
                ArrayList arrayList3 = this.e;
                d81 d81Var = this.f;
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
                        z71Var.getMessagesStorage().m0(arrayList, arrayList4, false);
                    } catch (Exception e2) {
                        e = e2;
                        fd4.g(e, true);
                        if (!arrayList2.isEmpty()) {
                        }
                        i2 = i;
                        while (i2 < arrayList3.size()) {
                        }
                        Collections.sort(arrayList3, new ta((byte) 12));
                        hm.c3(new g71(z71Var, arrayList4, arrayList5, arrayList3, d81Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    try {
                        z71Var.getMessagesStorage().R(TextUtils.join(",", arrayList2), arrayList5);
                    } catch (Exception e3) {
                        fd4.g(e3, true);
                    }
                }
                i2 = i;
                while (i2 < arrayList3.size()) {
                    if (((t71) arrayList3.get(i2)).c <= 0) {
                        arrayList3.remove(i2);
                        i2--;
                    }
                    i2++;
                }
                Collections.sort(arrayList3, new ta((byte) 12));
                hm.c3(new g71(z71Var, arrayList4, arrayList5, arrayList3, d81Var, (byte) 1));
            default:
                z71 z71Var2 = this.b;
                ArrayList arrayList6 = this.c;
                ArrayList arrayList7 = this.d;
                ArrayList arrayList8 = this.e;
                d81 d81Var2 = this.f;
                z71Var2.getMessagesController().k4(arrayList6, true);
                z71Var2.getMessagesController().d4(arrayList7, true);
                boolean z3 = false;
                t71 t71Var = null;
                int i3 = 0;
                while (i3 < arrayList8.size()) {
                    t71 t71Var2 = (t71) arrayList8.get(i3);
                    if (z71Var2.getMessagesController().c2(t71Var2.a) == null) {
                        t71Var2.a = Long.MAX_VALUE;
                        if (t71Var != null) {
                            SparseArray sparseArray = t71Var.d;
                            int i4 = 0;
                            while (true) {
                                SparseArray sparseArray2 = t71Var2.d;
                                if (i4 < sparseArray2.size()) {
                                    int keyAt = sparseArray2.keyAt(i4);
                                    u71 u71Var2 = (u71) sparseArray2.valueAt(i4);
                                    u71 u71Var3 = (u71) sparseArray.get(keyAt, z3);
                                    if (u71Var3 == null) {
                                        u71Var = new u71();
                                        sparseArray.put(keyAt, u71Var);
                                    } else {
                                        u71Var = u71Var3;
                                    }
                                    u71Var2.getClass();
                                    u71Var.a += u71Var2.a;
                                    t71Var.c += u71Var2.a;
                                    u71Var.b.addAll(u71Var2.b);
                                    i4++;
                                    z2 = z2;
                                    z3 = false;
                                } else {
                                    boolean z4 = z2;
                                    t71Var.b += t71Var2.b;
                                    arrayList8.remove(i3);
                                    i3--;
                                    z = z4 ? 1 : 0;
                                    r15 = z4;
                                }
                            }
                        } else {
                            r15 = z2;
                            t71Var = t71Var2;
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
                d81Var2.b = arrayList8;
                LongSparseArray longSparseArray = d81Var2.c;
                longSparseArray.clear();
                int size = arrayList8.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList8.get(i5);
                    i5++;
                    t71 t71Var3 = (t71) obj;
                    longSparseArray.put(t71Var3.a, t71Var3);
                }
                if (!z71.i0) {
                    z71Var2.e0 = d81Var2;
                    l71 l71Var = z71Var2.N;
                    if (l71Var != null) {
                        l71Var.setCacheModel(d81Var2);
                    }
                    z71Var2.A0(z5);
                    z71Var2.y0();
                    if (z71Var2.Y != null && !z71Var2.L && System.currentTimeMillis() - z71Var2.b0 > 120) {
                        n71 n71Var = z71Var2.Y;
                        long j = z71Var2.H;
                        boolean z6 = j > 0;
                        long j2 = z71Var2.I;
                        float f = 0.0f;
                        float f2 = j2 <= 0 ? 0.0f : j / j2;
                        if (z71Var2.J > 0 && j2 > 0) {
                            f = (j2 - r8) / j2;
                        }
                        n71Var.b(f2, f, z6);
                        break;
                    }
                }
                break;
        }
    }
}
