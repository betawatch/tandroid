// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class qzc {
    public final HashMap a = new HashMap();

    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x009f. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    public static qzc a(byte[] bArr) {
        int i;
        int i2;
        int i3;
        Object f;
        qzc qzcVar = new qzc();
        int i4 = 0;
        nm0 nm0Var = new nm0(bArr, 0, bArr.length);
        while (nm0Var.b < nm0Var.c) {
            int g = (int) nm0Var.g();
            int i5 = 3;
            if ((g >>> 3) == 3) {
                int i6 = 2;
                if ((g & 7) == 2) {
                    int g2 = (int) nm0Var.g();
                    int i7 = nm0Var.b;
                    nm0 nm0Var2 = new nm0(bArr, i7, i7 + g2);
                    pzc pzcVar = new pzc();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        int i8 = 1;
                        int i9 = nm0Var2.b < nm0Var2.c ? 1 : i4;
                        byte[] bArr2 = nm0Var2.a;
                        if (i9 != 0) {
                            int g3 = (int) nm0Var2.g();
                            int i10 = g3 >>> 3;
                            if (i10 == 1) {
                                pzcVar.a = nm0Var2.f();
                            } else if (i10 == i6) {
                                int g4 = (int) nm0Var2.g();
                                int i11 = nm0Var2.b;
                                arrayList.add(new int[]{i11, i11 + g4});
                                nm0Var2.b += g4;
                            } else if (i10 == i5) {
                                pzcVar.c.add(nm0Var2.f());
                            } else {
                                if (i10 == 4) {
                                    int g5 = (int) nm0Var2.g();
                                    int i12 = nm0Var2.b;
                                    nm0 nm0Var3 = new nm0(bArr2, i12, i12 + g5);
                                    Object obj = null;
                                    while (nm0Var3.b < nm0Var3.c) {
                                        int g6 = (int) nm0Var3.g();
                                        switch (g6 >>> 3) {
                                            case 1:
                                                i3 = i4;
                                                f = nm0Var3.f();
                                                obj = f;
                                                break;
                                            case 2:
                                                i3 = i4;
                                                f = Double.valueOf(Float.intBitsToFloat(nm0Var3.b()));
                                                obj = f;
                                                break;
                                            case 3:
                                                i3 = i4;
                                                f = Double.valueOf(Double.longBitsToDouble((nm0Var3.b() & 4294967295L) | ((nm0Var3.b() & 4294967295L) << 32)));
                                                obj = f;
                                                break;
                                            case 4:
                                            case 5:
                                                obj = Double.valueOf(nm0Var3.g());
                                                i3 = i4;
                                                break;
                                            case 6:
                                                long g7 = nm0Var3.g();
                                                obj = Double.valueOf((-(g7 & 1)) ^ (g7 >>> 1));
                                                i3 = i4;
                                                break;
                                            case 7:
                                                obj = Boolean.valueOf(nm0Var3.g() != 0 ? 1 : i4);
                                                i3 = i4;
                                                break;
                                            default:
                                                nm0Var3.e(g6 & 7);
                                                i3 = i4;
                                                break;
                                        }
                                        i4 = i3;
                                    }
                                    i2 = i4;
                                    pzcVar.d.add(obj);
                                    nm0Var2.b += g5;
                                } else {
                                    i2 = i4;
                                    if (i10 == 5) {
                                        pzcVar.b = (int) nm0Var2.g();
                                    } else {
                                        nm0Var2.e(g3 & 7);
                                    }
                                }
                                i4 = i2;
                                i5 = 3;
                                i6 = 2;
                            }
                            i2 = i4;
                            i4 = i2;
                            i5 = 3;
                            i6 = 2;
                        } else {
                            i = i4;
                            int size = arrayList.size();
                            ArrayList arrayList2 = pzcVar.e;
                            arrayList2.ensureCapacity(size);
                            int size2 = arrayList.size();
                            int i13 = i;
                            while (i13 < size2) {
                                Object obj2 = arrayList.get(i13);
                                i13++;
                                int[] iArr = (int[]) obj2;
                                nm0 nm0Var4 = new nm0(bArr2, iArr[i], iArr[i8]);
                                ozc ozcVar = new ozc();
                                while (nm0Var4.b < nm0Var4.c) {
                                    int g8 = (int) nm0Var4.g();
                                    int i14 = g8 >>> 3;
                                    if (i14 == i8) {
                                        ozcVar.b = nm0Var4.g();
                                    } else if (i14 == 2) {
                                        ozcVar.d = nm0Var4.c();
                                    } else if (i14 == 3) {
                                        ozcVar.c = (int) nm0Var4.g();
                                    } else if (i14 == 4) {
                                        ozcVar.e = nm0Var4.c();
                                    } else {
                                        nm0Var4.e(g8 & 7);
                                    }
                                    i8 = 1;
                                }
                                ozcVar.a = pzcVar;
                                arrayList2.add(ozcVar);
                                i8 = 1;
                            }
                            nm0Var.b += g2;
                            String str = pzcVar.a;
                            if (str != null) {
                                qzcVar.a.put(str, pzcVar);
                            }
                            i4 = i;
                        }
                    }
                }
            }
            i = i4;
            nm0Var.e(g & 7);
            i4 = i;
        }
        return qzcVar;
    }
}
