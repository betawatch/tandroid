// default package

import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ke3 {
    public static final Object[] a = new Object[0];

    public static void a(pe peVar, pe peVar2) {
        boolean u0;
        int[] iArr = {0};
        do {
            u0 = peVar.u0(iArr[0]);
            iArr[0] = iArr[0] + 1;
            int O0 = peVar.O0(iArr, 2);
            if (O0 == 0) {
                int i = ((iArr[0] + 7) & (-8)) / 8;
                int h0 = (peVar.h0(i) & 255) + ((peVar.h0(i + 1) & 255) << 8);
                int i2 = i + 4;
                peVar2.getClass();
                byte[] array = ((ByteBuffer) peVar.c).array();
                int capacity = ((ByteBuffer) peVar2.c).capacity();
                int i3 = peVar2.b + h0;
                if (capacity < i3) {
                    peVar2.I(i3 + 1024);
                }
                ((ByteBuffer) peVar2.c).put(array, i2, h0);
                peVar2.b += h0;
                iArr[0] = (i2 + h0) << 3;
            } else if (O0 == 1) {
                b(peVar, iArr, peVar2, ok4.e, jk4.e);
            } else {
                if (O0 != 2) {
                    throw new s50(String.format("[%s] Bad compression type '11' at the bit index '%d'.", ke3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                wr[] wrVarArr = new wr[2];
                le3.d(peVar, iArr, wrVarArr);
                b(peVar, iArr, peVar2, wrVarArr[0], wrVarArr[1]);
            }
            if (peVar.b <= iArr[0] / 8) {
                u0 = true;
            }
        } while (!u0);
    }

    public static void b(pe peVar, int[] iArr, pe peVar2, wr wrVar, wr wrVar2) {
        while (true) {
            int r = wrVar.r(peVar, iArr);
            if (r == 256) {
                return;
            }
            if (r < 0 || r > 255) {
                int e = le3.e(peVar, iArr, r);
                int c = le3.c(peVar, iArr, wrVar2);
                int i = peVar2.b;
                byte[] bArr = new byte[e];
                int i2 = i - c;
                int i3 = 0;
                int i4 = i2;
                while (i3 < e) {
                    if (i <= i4) {
                        i4 = i2;
                    }
                    bArr[i3] = peVar2.h0(i4);
                    i3++;
                    i4++;
                }
                peVar2.K0(bArr);
            } else {
                peVar2.J0(r);
            }
        }
    }

    public static final Object[] c(Collection collection) {
        int size = collection.size();
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                Object[] objArr = new Object[size];
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    objArr[i] = it.next();
                    if (i2 >= objArr.length) {
                        if (!it.hasNext()) {
                            return objArr;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArr = Arrays.copyOf(objArr, i3);
                    } else if (!it.hasNext()) {
                        return Arrays.copyOf(objArr, i2);
                    }
                    i = i2;
                }
            }
        }
        return a;
    }

    public static final Object[] d(Collection collection, Object[] objArr) {
        Object[] objArr2;
        int size = collection.size();
        int i = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArr2 = objArr;
                } else {
                    Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    newInstance.getClass();
                    objArr2 = (Object[]) newInstance;
                }
                while (true) {
                    int i2 = i + 1;
                    objArr2[i] = it.next();
                    if (i2 >= objArr2.length) {
                        if (!it.hasNext()) {
                            return objArr2;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArr2 = Arrays.copyOf(objArr2, i3);
                    } else if (!it.hasNext()) {
                        if (objArr2 != objArr) {
                            return Arrays.copyOf(objArr2, i2);
                        }
                        objArr[i2] = null;
                        return objArr;
                    }
                    i = i2;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }
}
