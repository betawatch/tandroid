// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class adf {
    public final HashMap a = new HashMap();

    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x009f. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    public static adf a(byte[] bArr) {
        int i;
        int i2;
        int i3;
        Object f;
        adf adfVar = new adf();
        int i4 = 0;
        pl0 pl0Var = new pl0(bArr, 0, bArr.length);
        while (pl0Var.b < pl0Var.c) {
            int g = (int) pl0Var.g();
            int i5 = 3;
            if ((g >>> 3) == 3) {
                int i6 = 2;
                if ((g & 7) == 2) {
                    int g2 = (int) pl0Var.g();
                    int i7 = pl0Var.b;
                    pl0 pl0Var2 = new pl0(bArr, i7, i7 + g2);
                    zcf zcfVar = new zcf();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        int i8 = 1;
                        int i9 = pl0Var2.b < pl0Var2.c ? 1 : i4;
                        byte[] bArr2 = pl0Var2.a;
                        if (i9 != 0) {
                            int g3 = (int) pl0Var2.g();
                            int i10 = g3 >>> 3;
                            if (i10 == 1) {
                                zcfVar.a = pl0Var2.f();
                            } else if (i10 == i6) {
                                int g4 = (int) pl0Var2.g();
                                int i11 = pl0Var2.b;
                                arrayList.add(new int[]{i11, i11 + g4});
                                pl0Var2.b += g4;
                            } else if (i10 == i5) {
                                zcfVar.c.add(pl0Var2.f());
                            } else {
                                if (i10 == 4) {
                                    int g5 = (int) pl0Var2.g();
                                    int i12 = pl0Var2.b;
                                    pl0 pl0Var3 = new pl0(bArr2, i12, i12 + g5);
                                    Object obj = null;
                                    while (pl0Var3.b < pl0Var3.c) {
                                        int g6 = (int) pl0Var3.g();
                                        switch (g6 >>> 3) {
                                            case 1:
                                                i3 = i4;
                                                f = pl0Var3.f();
                                                obj = f;
                                                break;
                                            case 2:
                                                i3 = i4;
                                                f = Double.valueOf(Float.intBitsToFloat(pl0Var3.b()));
                                                obj = f;
                                                break;
                                            case 3:
                                                i3 = i4;
                                                f = Double.valueOf(Double.longBitsToDouble((pl0Var3.b() & 4294967295L) | ((pl0Var3.b() & 4294967295L) << 32)));
                                                obj = f;
                                                break;
                                            case 4:
                                            case 5:
                                                obj = Double.valueOf(pl0Var3.g());
                                                i3 = i4;
                                                break;
                                            case 6:
                                                long g7 = pl0Var3.g();
                                                obj = Double.valueOf((-(g7 & 1)) ^ (g7 >>> 1));
                                                i3 = i4;
                                                break;
                                            case 7:
                                                obj = Boolean.valueOf(pl0Var3.g() != 0 ? 1 : i4);
                                                i3 = i4;
                                                break;
                                            default:
                                                pl0Var3.e(g6 & 7);
                                                i3 = i4;
                                                break;
                                        }
                                        i4 = i3;
                                    }
                                    i2 = i4;
                                    zcfVar.d.add(obj);
                                    pl0Var2.b += g5;
                                } else {
                                    i2 = i4;
                                    if (i10 == 5) {
                                        zcfVar.b = (int) pl0Var2.g();
                                    } else {
                                        pl0Var2.e(g3 & 7);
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
                            ArrayList arrayList2 = zcfVar.e;
                            arrayList2.ensureCapacity(size);
                            int size2 = arrayList.size();
                            int i13 = i;
                            while (i13 < size2) {
                                Object obj2 = arrayList.get(i13);
                                i13++;
                                int[] iArr = (int[]) obj2;
                                pl0 pl0Var4 = new pl0(bArr2, iArr[i], iArr[i8]);
                                ycf ycfVar = new ycf();
                                while (pl0Var4.b < pl0Var4.c) {
                                    int g8 = (int) pl0Var4.g();
                                    int i14 = g8 >>> 3;
                                    if (i14 == i8) {
                                        ycfVar.b = pl0Var4.g();
                                    } else if (i14 == 2) {
                                        ycfVar.d = pl0Var4.c();
                                    } else if (i14 == 3) {
                                        ycfVar.c = (int) pl0Var4.g();
                                    } else if (i14 == 4) {
                                        ycfVar.e = pl0Var4.c();
                                    } else {
                                        pl0Var4.e(g8 & 7);
                                    }
                                    i8 = 1;
                                }
                                ycfVar.a = zcfVar;
                                arrayList2.add(ycfVar);
                                i8 = 1;
                            }
                            pl0Var.b += g2;
                            String str = zcfVar.a;
                            if (str != null) {
                                adfVar.a.put(str, zcfVar);
                            }
                            i4 = i;
                        }
                    }
                }
            }
            i = i4;
            pl0Var.e(g & 7);
            i4 = i;
        }
        return adfVar;
    }
}
