// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class exc {
    public final HashMap a = new HashMap();

    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x009f. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    public static exc a(byte[] bArr) {
        int i;
        int i2;
        int i3;
        Object f;
        exc excVar = new exc();
        int i4 = 0;
        nl0 nl0Var = new nl0(bArr, 0, bArr.length);
        while (nl0Var.b < nl0Var.c) {
            int g = (int) nl0Var.g();
            int i5 = 3;
            if ((g >>> 3) == 3) {
                int i6 = 2;
                if ((g & 7) == 2) {
                    int g2 = (int) nl0Var.g();
                    int i7 = nl0Var.b;
                    nl0 nl0Var2 = new nl0(bArr, i7, i7 + g2);
                    dxc dxcVar = new dxc();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        int i8 = 1;
                        int i9 = nl0Var2.b < nl0Var2.c ? 1 : i4;
                        byte[] bArr2 = nl0Var2.a;
                        if (i9 != 0) {
                            int g3 = (int) nl0Var2.g();
                            int i10 = g3 >>> 3;
                            if (i10 == 1) {
                                dxcVar.a = nl0Var2.f();
                            } else if (i10 == i6) {
                                int g4 = (int) nl0Var2.g();
                                int i11 = nl0Var2.b;
                                arrayList.add(new int[]{i11, i11 + g4});
                                nl0Var2.b += g4;
                            } else if (i10 == i5) {
                                dxcVar.c.add(nl0Var2.f());
                            } else {
                                if (i10 == 4) {
                                    int g5 = (int) nl0Var2.g();
                                    int i12 = nl0Var2.b;
                                    nl0 nl0Var3 = new nl0(bArr2, i12, i12 + g5);
                                    Object obj = null;
                                    while (nl0Var3.b < nl0Var3.c) {
                                        int g6 = (int) nl0Var3.g();
                                        switch (g6 >>> 3) {
                                            case 1:
                                                i3 = i4;
                                                f = nl0Var3.f();
                                                obj = f;
                                                break;
                                            case 2:
                                                i3 = i4;
                                                f = Double.valueOf(Float.intBitsToFloat(nl0Var3.b()));
                                                obj = f;
                                                break;
                                            case 3:
                                                i3 = i4;
                                                f = Double.valueOf(Double.longBitsToDouble((nl0Var3.b() & 4294967295L) | ((nl0Var3.b() & 4294967295L) << 32)));
                                                obj = f;
                                                break;
                                            case 4:
                                            case 5:
                                                obj = Double.valueOf(nl0Var3.g());
                                                i3 = i4;
                                                break;
                                            case 6:
                                                long g7 = nl0Var3.g();
                                                obj = Double.valueOf((-(g7 & 1)) ^ (g7 >>> 1));
                                                i3 = i4;
                                                break;
                                            case 7:
                                                obj = Boolean.valueOf(nl0Var3.g() != 0 ? 1 : i4);
                                                i3 = i4;
                                                break;
                                            default:
                                                nl0Var3.e(g6 & 7);
                                                i3 = i4;
                                                break;
                                        }
                                        i4 = i3;
                                    }
                                    i2 = i4;
                                    dxcVar.d.add(obj);
                                    nl0Var2.b += g5;
                                } else {
                                    i2 = i4;
                                    if (i10 == 5) {
                                        dxcVar.b = (int) nl0Var2.g();
                                    } else {
                                        nl0Var2.e(g3 & 7);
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
                            ArrayList arrayList2 = dxcVar.e;
                            arrayList2.ensureCapacity(size);
                            int size2 = arrayList.size();
                            int i13 = i;
                            while (i13 < size2) {
                                Object obj2 = arrayList.get(i13);
                                i13++;
                                int[] iArr = (int[]) obj2;
                                nl0 nl0Var4 = new nl0(bArr2, iArr[i], iArr[i8]);
                                cxc cxcVar = new cxc();
                                while (nl0Var4.b < nl0Var4.c) {
                                    int g8 = (int) nl0Var4.g();
                                    int i14 = g8 >>> 3;
                                    if (i14 == i8) {
                                        cxcVar.b = nl0Var4.g();
                                    } else if (i14 == 2) {
                                        cxcVar.d = nl0Var4.c();
                                    } else if (i14 == 3) {
                                        cxcVar.c = (int) nl0Var4.g();
                                    } else if (i14 == 4) {
                                        cxcVar.e = nl0Var4.c();
                                    } else {
                                        nl0Var4.e(g8 & 7);
                                    }
                                    i8 = 1;
                                }
                                cxcVar.a = dxcVar;
                                arrayList2.add(cxcVar);
                                i8 = 1;
                            }
                            nl0Var.b += g2;
                            String str = dxcVar.a;
                            if (str != null) {
                                excVar.a.put(str, dxcVar);
                            }
                            i4 = i;
                        }
                    }
                }
            }
            i = i4;
            nl0Var.e(g & 7);
            i4 = i;
        }
        return excVar;
    }
}
