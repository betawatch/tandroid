// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x71 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ b81 f;

    public /* synthetic */ e71(x71 x71Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, b81 b81Var, byte b) {
        this.a = b;
        this.b = x71Var;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = b81Var;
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
        s71 s71Var;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                x71 x71Var = this.b;
                ArrayList arrayList = this.c;
                ArrayList arrayList2 = this.d;
                ArrayList arrayList3 = this.e;
                b81 b81Var = this.f;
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
                        x71Var.getMessagesStorage().m0(arrayList, arrayList4, false);
                    } catch (Exception e2) {
                        e = e2;
                        ve4.g(e, true);
                        if (!arrayList2.isEmpty()) {
                        }
                        i2 = i;
                        while (i2 < arrayList3.size()) {
                        }
                        Collections.sort(arrayList3, new ta((byte) 12));
                        ol.d3(new e71(x71Var, arrayList4, arrayList5, arrayList3, b81Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    try {
                        x71Var.getMessagesStorage().R(TextUtils.join(",", arrayList2), arrayList5);
                    } catch (Exception e3) {
                        ve4.g(e3, true);
                    }
                }
                i2 = i;
                while (i2 < arrayList3.size()) {
                    if (((r71) arrayList3.get(i2)).c <= 0) {
                        arrayList3.remove(i2);
                        i2--;
                    }
                    i2++;
                }
                Collections.sort(arrayList3, new ta((byte) 12));
                ol.d3(new e71(x71Var, arrayList4, arrayList5, arrayList3, b81Var, (byte) 1));
            default:
                x71 x71Var2 = this.b;
                ArrayList arrayList6 = this.c;
                ArrayList arrayList7 = this.d;
                ArrayList arrayList8 = this.e;
                b81 b81Var2 = this.f;
                x71Var2.getMessagesController().i4(arrayList6, true);
                x71Var2.getMessagesController().b4(arrayList7, true);
                boolean z3 = false;
                r71 r71Var = null;
                int i3 = 0;
                while (i3 < arrayList8.size()) {
                    r71 r71Var2 = (r71) arrayList8.get(i3);
                    if (x71Var2.getMessagesController().b2(r71Var2.a) == null) {
                        r71Var2.a = Long.MAX_VALUE;
                        if (r71Var != null) {
                            SparseArray sparseArray = r71Var.d;
                            int i4 = 0;
                            while (true) {
                                SparseArray sparseArray2 = r71Var2.d;
                                if (i4 < sparseArray2.size()) {
                                    int keyAt = sparseArray2.keyAt(i4);
                                    s71 s71Var2 = (s71) sparseArray2.valueAt(i4);
                                    s71 s71Var3 = (s71) sparseArray.get(keyAt, z3);
                                    if (s71Var3 == null) {
                                        s71Var = new s71();
                                        sparseArray.put(keyAt, s71Var);
                                    } else {
                                        s71Var = s71Var3;
                                    }
                                    s71Var2.getClass();
                                    s71Var.a += s71Var2.a;
                                    r71Var.c += s71Var2.a;
                                    s71Var.b.addAll(s71Var2.b);
                                    i4++;
                                    z2 = z2;
                                    z3 = false;
                                } else {
                                    boolean z4 = z2;
                                    r71Var.b += r71Var2.b;
                                    arrayList8.remove(i3);
                                    i3--;
                                    z = z4 ? 1 : 0;
                                    r15 = z4;
                                }
                            }
                        } else {
                            r15 = z2;
                            r71Var = r71Var2;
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
                b81Var2.b = arrayList8;
                LongSparseArray longSparseArray = b81Var2.c;
                longSparseArray.clear();
                int size = arrayList8.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList8.get(i5);
                    i5++;
                    r71 r71Var3 = (r71) obj;
                    longSparseArray.put(r71Var3.a, r71Var3);
                }
                if (!x71.i0) {
                    x71Var2.e0 = b81Var2;
                    j71 j71Var = x71Var2.N;
                    if (j71Var != null) {
                        j71Var.setCacheModel(b81Var2);
                    }
                    x71Var2.A0(z5);
                    x71Var2.y0();
                    if (x71Var2.Y != null && !x71Var2.L && System.currentTimeMillis() - x71Var2.b0 > 120) {
                        l71 l71Var = x71Var2.Y;
                        long j = x71Var2.H;
                        boolean z6 = j > 0;
                        long j2 = x71Var2.I;
                        float f = 0.0f;
                        float f2 = j2 <= 0 ? 0.0f : j / j2;
                        if (x71Var2.J > 0 && j2 > 0) {
                            f = (j2 - r8) / j2;
                        }
                        l71Var.b(f2, f, z6);
                        break;
                    }
                }
                break;
        }
    }
}
