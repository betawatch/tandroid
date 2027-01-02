// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class clf {
    public final HashMap a = new HashMap();

    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x009f. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    public static clf a(byte[] bArr) {
        int i;
        int i2;
        int i3;
        Object f;
        clf clfVar = new clf();
        int i4 = 0;
        hl0 hl0Var = new hl0(bArr, 0, bArr.length);
        while (hl0Var.b < hl0Var.c) {
            int g = (int) hl0Var.g();
            int i5 = 3;
            if ((g >>> 3) == 3) {
                int i6 = 2;
                if ((g & 7) == 2) {
                    int g2 = (int) hl0Var.g();
                    int i7 = hl0Var.b;
                    hl0 hl0Var2 = new hl0(bArr, i7, i7 + g2);
                    blf blfVar = new blf();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        int i8 = 1;
                        int i9 = hl0Var2.b < hl0Var2.c ? 1 : i4;
                        byte[] bArr2 = hl0Var2.a;
                        if (i9 != 0) {
                            int g3 = (int) hl0Var2.g();
                            int i10 = g3 >>> 3;
                            if (i10 == 1) {
                                blfVar.a = hl0Var2.f();
                            } else if (i10 == i6) {
                                int g4 = (int) hl0Var2.g();
                                int i11 = hl0Var2.b;
                                arrayList.add(new int[]{i11, i11 + g4});
                                hl0Var2.b += g4;
                            } else if (i10 == i5) {
                                blfVar.c.add(hl0Var2.f());
                            } else {
                                if (i10 == 4) {
                                    int g5 = (int) hl0Var2.g();
                                    int i12 = hl0Var2.b;
                                    hl0 hl0Var3 = new hl0(bArr2, i12, i12 + g5);
                                    Object obj = null;
                                    while (hl0Var3.b < hl0Var3.c) {
                                        int g6 = (int) hl0Var3.g();
                                        switch (g6 >>> 3) {
                                            case 1:
                                                i3 = i4;
                                                f = hl0Var3.f();
                                                obj = f;
                                                break;
                                            case 2:
                                                i3 = i4;
                                                f = Double.valueOf(Float.intBitsToFloat(hl0Var3.b()));
                                                obj = f;
                                                break;
                                            case 3:
                                                i3 = i4;
                                                f = Double.valueOf(Double.longBitsToDouble((hl0Var3.b() & 4294967295L) | ((hl0Var3.b() & 4294967295L) << 32)));
                                                obj = f;
                                                break;
                                            case 4:
                                            case 5:
                                                obj = Double.valueOf(hl0Var3.g());
                                                i3 = i4;
                                                break;
                                            case 6:
                                                long g7 = hl0Var3.g();
                                                obj = Double.valueOf((-(g7 & 1)) ^ (g7 >>> 1));
                                                i3 = i4;
                                                break;
                                            case 7:
                                                obj = Boolean.valueOf(hl0Var3.g() != 0 ? 1 : i4);
                                                i3 = i4;
                                                break;
                                            default:
                                                hl0Var3.e(g6 & 7);
                                                i3 = i4;
                                                break;
                                        }
                                        i4 = i3;
                                    }
                                    i2 = i4;
                                    blfVar.d.add(obj);
                                    hl0Var2.b += g5;
                                } else {
                                    i2 = i4;
                                    if (i10 == 5) {
                                        blfVar.b = (int) hl0Var2.g();
                                    } else {
                                        hl0Var2.e(g3 & 7);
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
                            ArrayList arrayList2 = blfVar.e;
                            arrayList2.ensureCapacity(size);
                            int size2 = arrayList.size();
                            int i13 = i;
                            while (i13 < size2) {
                                Object obj2 = arrayList.get(i13);
                                i13++;
                                int[] iArr = (int[]) obj2;
                                hl0 hl0Var4 = new hl0(bArr2, iArr[i], iArr[i8]);
                                alf alfVar = new alf();
                                while (hl0Var4.b < hl0Var4.c) {
                                    int g8 = (int) hl0Var4.g();
                                    int i14 = g8 >>> 3;
                                    if (i14 == i8) {
                                        alfVar.b = hl0Var4.g();
                                    } else if (i14 == 2) {
                                        alfVar.d = hl0Var4.c();
                                    } else if (i14 == 3) {
                                        alfVar.c = (int) hl0Var4.g();
                                    } else if (i14 == 4) {
                                        alfVar.e = hl0Var4.c();
                                    } else {
                                        hl0Var4.e(g8 & 7);
                                    }
                                    i8 = 1;
                                }
                                alfVar.a = blfVar;
                                arrayList2.add(alfVar);
                                i8 = 1;
                            }
                            hl0Var.b += g2;
                            String str = blfVar.a;
                            if (str != null) {
                                clfVar.a.put(str, blfVar);
                            }
                            i4 = i;
                        }
                    }
                }
            }
            i = i4;
            hl0Var.e(g & 7);
            i4 = i;
        }
        return clfVar;
    }
}
