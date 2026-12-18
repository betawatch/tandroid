// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class cxc {
    public dxc a;
    public long b;
    public int c;
    public int[] d;
    public int[] e;
    public ArrayList f;

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        if (this.e != null) {
            float[] fArr = null;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                int[] iArr = this.e;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = i + 1;
                int i6 = iArr[i];
                int i7 = i6 & 7;
                int i8 = i6 >>> 3;
                if (i7 == 1) {
                    for (int i9 = 0; i9 < i8; i9++) {
                        int i10 = i5 + 1;
                        int[] iArr2 = this.e;
                        if (i10 < iArr2.length) {
                            int i11 = iArr2[i5];
                            i3 += (i11 >>> 1) ^ (-(i11 & 1));
                            i5 += 2;
                            int i12 = iArr2[i10];
                            i4 += (i12 >>> 1) ^ (-(i12 & 1));
                            if (this.c == 1) {
                                arrayList.add(new float[]{i3, i4});
                            } else {
                                if (fArr != null && i2 > 0) {
                                    if (fArr.length != i2) {
                                        float[] fArr2 = new float[i2];
                                        System.arraycopy(fArr, 0, fArr2, 0, i2);
                                        fArr = fArr2;
                                    }
                                    arrayList.add(fArr);
                                }
                                fArr = new float[16];
                                fArr[0] = i3;
                                fArr[1] = i4;
                                i2 = 2;
                            }
                        }
                    }
                } else if (i7 != 2) {
                    if (i7 != 7) {
                        break;
                    }
                    if (fArr != null && i2 >= 2) {
                        int i13 = i2 + 2;
                        if (i13 > fArr.length) {
                            float[] fArr3 = new float[fArr.length + 2];
                            System.arraycopy(fArr, 0, fArr3, 0, i2);
                            fArr = fArr3;
                        }
                        fArr[i2] = fArr[0];
                        fArr[i2 + 1] = fArr[1];
                        i2 = i13;
                    }
                } else {
                    for (int i14 = 0; i14 < i8; i14++) {
                        int i15 = i5 + 1;
                        int[] iArr3 = this.e;
                        if (i15 < iArr3.length) {
                            int i16 = iArr3[i5];
                            i3 += (i16 >>> 1) ^ (-(i16 & 1));
                            i5 += 2;
                            int i17 = iArr3[i15];
                            i4 += (i17 >>> 1) ^ (-(i17 & 1));
                            if (fArr != null) {
                                int i18 = i2 + 2;
                                if (i18 > fArr.length) {
                                    float[] fArr4 = new float[fArr.length << 1];
                                    System.arraycopy(fArr, 0, fArr4, 0, i2);
                                    fArr = fArr4;
                                }
                                fArr[i2] = i3;
                                fArr[i2 + 1] = i4;
                                i2 = i18;
                            }
                        }
                    }
                }
                i = i5;
            }
            if (fArr != null && i2 > 0) {
                if (fArr.length != i2) {
                    float[] fArr5 = new float[i2];
                    System.arraycopy(fArr, 0, fArr5, 0, i2);
                    fArr = fArr5;
                }
                arrayList.add(fArr);
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList b() {
        ArrayList arrayList;
        arrayList = this.f;
        if (arrayList == null) {
            arrayList = a();
            this.f = arrayList;
        }
        return arrayList;
    }

    public final Object c(String str) {
        dxc dxcVar = this.a;
        ArrayList arrayList = dxcVar.c;
        int i = 0;
        if (dxcVar.f == null) {
            dxcVar.f = new HashMap(arrayList.size() << 1);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                dxcVar.f.put((String) arrayList.get(i2), Integer.valueOf(i2));
            }
        }
        Integer num = (Integer) dxcVar.f.get(str);
        int intValue = num == null ? -1 : num.intValue();
        if (intValue < 0 || this.d == null) {
            return null;
        }
        while (true) {
            int i3 = i + 1;
            int[] iArr = this.d;
            if (i3 >= iArr.length) {
                return null;
            }
            if (iArr[i] == intValue) {
                int i4 = iArr[i3];
                if (i4 < 0 || i4 >= this.a.d.size()) {
                    return null;
                }
                return this.a.d.get(i4);
            }
            i += 2;
        }
    }
}
