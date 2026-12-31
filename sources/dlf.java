// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class dlf {
    public final HashMap a = new HashMap();

    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x009f. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    public static dlf a(byte[] bArr) {
        int i;
        int i2;
        int i3;
        Object f;
        dlf dlfVar = new dlf();
        int i4 = 0;
        jl0 jl0Var = new jl0(bArr, 0, bArr.length);
        while (jl0Var.b < jl0Var.c) {
            int g = (int) jl0Var.g();
            int i5 = 3;
            if ((g >>> 3) == 3) {
                int i6 = 2;
                if ((g & 7) == 2) {
                    int g2 = (int) jl0Var.g();
                    int i7 = jl0Var.b;
                    jl0 jl0Var2 = new jl0(bArr, i7, i7 + g2);
                    clf clfVar = new clf();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        int i8 = 1;
                        int i9 = jl0Var2.b < jl0Var2.c ? 1 : i4;
                        byte[] bArr2 = jl0Var2.a;
                        if (i9 != 0) {
                            int g3 = (int) jl0Var2.g();
                            int i10 = g3 >>> 3;
                            if (i10 == 1) {
                                clfVar.a = jl0Var2.f();
                            } else if (i10 == i6) {
                                int g4 = (int) jl0Var2.g();
                                int i11 = jl0Var2.b;
                                arrayList.add(new int[]{i11, i11 + g4});
                                jl0Var2.b += g4;
                            } else if (i10 == i5) {
                                clfVar.c.add(jl0Var2.f());
                            } else {
                                if (i10 == 4) {
                                    int g5 = (int) jl0Var2.g();
                                    int i12 = jl0Var2.b;
                                    jl0 jl0Var3 = new jl0(bArr2, i12, i12 + g5);
                                    Object obj = null;
                                    while (jl0Var3.b < jl0Var3.c) {
                                        int g6 = (int) jl0Var3.g();
                                        switch (g6 >>> 3) {
                                            case 1:
                                                i3 = i4;
                                                f = jl0Var3.f();
                                                obj = f;
                                                break;
                                            case 2:
                                                i3 = i4;
                                                f = Double.valueOf(Float.intBitsToFloat(jl0Var3.b()));
                                                obj = f;
                                                break;
                                            case 3:
                                                i3 = i4;
                                                f = Double.valueOf(Double.longBitsToDouble((jl0Var3.b() & 4294967295L) | ((jl0Var3.b() & 4294967295L) << 32)));
                                                obj = f;
                                                break;
                                            case 4:
                                            case 5:
                                                obj = Double.valueOf(jl0Var3.g());
                                                i3 = i4;
                                                break;
                                            case 6:
                                                long g7 = jl0Var3.g();
                                                obj = Double.valueOf((-(g7 & 1)) ^ (g7 >>> 1));
                                                i3 = i4;
                                                break;
                                            case 7:
                                                obj = Boolean.valueOf(jl0Var3.g() != 0 ? 1 : i4);
                                                i3 = i4;
                                                break;
                                            default:
                                                jl0Var3.e(g6 & 7);
                                                i3 = i4;
                                                break;
                                        }
                                        i4 = i3;
                                    }
                                    i2 = i4;
                                    clfVar.d.add(obj);
                                    jl0Var2.b += g5;
                                } else {
                                    i2 = i4;
                                    if (i10 == 5) {
                                        clfVar.b = (int) jl0Var2.g();
                                    } else {
                                        jl0Var2.e(g3 & 7);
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
                            ArrayList arrayList2 = clfVar.e;
                            arrayList2.ensureCapacity(size);
                            int size2 = arrayList.size();
                            int i13 = i;
                            while (i13 < size2) {
                                Object obj2 = arrayList.get(i13);
                                i13++;
                                int[] iArr = (int[]) obj2;
                                jl0 jl0Var4 = new jl0(bArr2, iArr[i], iArr[i8]);
                                blf blfVar = new blf();
                                while (jl0Var4.b < jl0Var4.c) {
                                    int g8 = (int) jl0Var4.g();
                                    int i14 = g8 >>> 3;
                                    if (i14 == i8) {
                                        blfVar.b = jl0Var4.g();
                                    } else if (i14 == 2) {
                                        blfVar.d = jl0Var4.c();
                                    } else if (i14 == 3) {
                                        blfVar.c = (int) jl0Var4.g();
                                    } else if (i14 == 4) {
                                        blfVar.e = jl0Var4.c();
                                    } else {
                                        jl0Var4.e(g8 & 7);
                                    }
                                    i8 = 1;
                                }
                                blfVar.a = clfVar;
                                arrayList2.add(blfVar);
                                i8 = 1;
                            }
                            jl0Var.b += g2;
                            String str = clfVar.a;
                            if (str != null) {
                                dlfVar.a.put(str, clfVar);
                            }
                            i4 = i;
                        }
                    }
                }
            }
            i = i4;
            jl0Var.e(g & 7);
            i4 = i;
        }
        return dlfVar;
    }
}
