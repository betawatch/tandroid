// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.Log;
import android.util.SparseArray;
import com.google.firebase.components.ComponentRegistrar;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nu2 implements gu2, ywb {
    public static final lu2 n = new lu2(0);
    public static final byte[] r = {0, 7, 8, 15};
    public static final byte[] s = {0, 119, -120, -1};
    public static final byte[] w = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public nu2(Executor executor, ArrayList arrayList, ArrayList arrayList2, ku2 ku2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        ra4 ra4Var = new ra4(executor);
        this.e = ra4Var;
        this.h = ku2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        Object[] objArr = 0;
        arrayList3.add(vt2.c(ra4Var, ra4.class, mwb.class, ce9.class));
        arrayList3.add(vt2.c(this, nu2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            vt2 vt2Var = (vt2) obj;
            if (vt2Var != null) {
                arrayList3.add(vt2Var);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            arrayList4.add(obj2);
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((vc9) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((ku2) this.h).d(componentRegistrar));
                        it.remove();
                    }
                } catch (s36 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((vt2) it2.next()).b.toArray();
                int length = array.length;
                int i4 = 0;
                while (true) {
                    if (i4 < length) {
                        Object obj3 = array[i4];
                        if (obj3.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (((HashSet) this.d).contains(obj3.toString())) {
                                it2.remove();
                                break;
                            }
                            ((HashSet) this.d).add(obj3.toString());
                        }
                        i4++;
                    }
                }
            }
            if (((HashMap) this.a).isEmpty()) {
                k3f.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                k3f.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                vt2 vt2Var2 = (vt2) obj4;
                ((HashMap) this.a).put(vt2Var2, new ee6(new mu2(this, vt2Var2, objArr == true ? 1 : 0)));
            }
            arrayList5.addAll(t(arrayList3));
            arrayList5.addAll(u());
            s();
        }
        int size4 = arrayList5.size();
        while (i < size4) {
            Object obj5 = arrayList5.get(i);
            i++;
            ((Runnable) obj5).run();
        }
        Boolean bool = (Boolean) ((AtomicReference) this.f).get();
        if (bool != null) {
            d((HashMap) this.a, bool.booleanValue());
        }
    }

    public static byte[] a(int i, int i2, eg1 eg1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) eg1Var.f(i2);
        }
        return bArr;
    }

    public static int[] h() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = l(v18.d4, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = i & 1;
                int i3 = v18.K1;
                int i4 = i2 != 0 ? 127 : 0;
                int i5 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i3 = 0;
                }
                iArr[i] = l(v18.d4, i4, i5, i3);
            }
        }
        return iArr;
    }

    public static int[] j() {
        int i;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            int i3 = v18.d4;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = l(63, i4, i5, i3);
            } else {
                int i6 = i2 & 136;
                int i7 = v18.z2;
                if (i6 == 0) {
                    int i8 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i9 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = l(v18.d4, i8, i9, i + i7);
                } else if (i6 == 8) {
                    int i10 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i11 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = l(v18.K1, i10, i11, i + i7);
                } else if (i6 == 128) {
                    iArr[i2] = l(v18.d4, ((i2 & 1) != 0 ? 43 : 0) + v18.K1 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + v18.K1 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + v18.K1 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i6 == 136) {
                    iArr[i2] = l(v18.d4, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int l(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public static void n(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        boolean z;
        int i4;
        int i5;
        int f;
        int i6;
        byte[] bArr2;
        boolean z2;
        int i7;
        int f2;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z3;
        boolean z4;
        int f3;
        int i12;
        Paint paint2 = paint;
        eg1 eg1Var = new eg1(bArr.length, bArr);
        int i13 = i2;
        int i14 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (eg1Var.b() != 0) {
            int i15 = 8;
            int f4 = eg1Var.f(8);
            if (f4 != 240) {
                int i16 = 3;
                int i17 = 2;
                int i18 = 4;
                switch (f4) {
                    case 16:
                        byte[] bArr6 = i == 3 ? bArr3 == null ? s : bArr3 : i == 2 ? bArr5 == null ? r : bArr5 : null;
                        boolean z5 = false;
                        while (true) {
                            int f5 = eg1Var.f(2);
                            if (f5 != 0) {
                                z = z5;
                                i4 = f5;
                                i5 = 1;
                            } else {
                                if (eg1Var.e()) {
                                    f = eg1Var.f(3) + 3;
                                    z = z5;
                                    i4 = eg1Var.f(2);
                                } else {
                                    if (eg1Var.e()) {
                                        z = z5;
                                        i5 = 1;
                                    } else {
                                        int f6 = eg1Var.f(2);
                                        if (f6 == 0) {
                                            z = true;
                                        } else if (f6 == 1) {
                                            z = z5;
                                            i5 = 2;
                                        } else if (f6 == 2) {
                                            i5 = eg1Var.f(4) + 12;
                                            i4 = eg1Var.f(2);
                                            z = z5;
                                        } else if (f6 != 3) {
                                            z = z5;
                                        } else {
                                            f = eg1Var.f(8) + 29;
                                            i4 = eg1Var.f(2);
                                            z = z5;
                                        }
                                        i4 = 0;
                                        i5 = 0;
                                    }
                                    i4 = 0;
                                }
                                i5 = f;
                            }
                            if (i5 == 0 || paint2 == null) {
                                i6 = i13;
                            } else {
                                if (bArr6 != 0) {
                                    i4 = bArr6[i4];
                                }
                                paint2.setColor(iArr[i4]);
                                i6 = i13;
                                canvas.drawRect(i13, i14, i13 + i5, i14 + 1, paint2);
                            }
                            i13 = i6 + i5;
                            if (z) {
                                eg1Var.c();
                                break;
                            } else {
                                paint2 = paint;
                                z5 = z;
                            }
                        }
                    case 17:
                        if (i == 3) {
                            bArr2 = bArr4 == null ? w : bArr4;
                        } else {
                            bArr2 = null;
                        }
                        boolean z6 = false;
                        while (true) {
                            int f7 = eg1Var.f(i18);
                            if (f7 != 0) {
                                z2 = z6;
                                i8 = f7;
                                i7 = 1;
                            } else if (eg1Var.e()) {
                                if (eg1Var.e()) {
                                    int f8 = eg1Var.f(i17);
                                    if (f8 == 0) {
                                        z2 = z6;
                                        i7 = 1;
                                    } else if (f8 != 1) {
                                        if (f8 == i17) {
                                            i7 = eg1Var.f(i18) + 9;
                                            f2 = eg1Var.f(i18);
                                        } else if (f8 != i16) {
                                            z2 = z6;
                                            i7 = 0;
                                        } else {
                                            i7 = eg1Var.f(i15) + 25;
                                            f2 = eg1Var.f(i18);
                                        }
                                        i8 = f2;
                                    } else {
                                        z2 = z6;
                                        i7 = i17;
                                    }
                                    i8 = 0;
                                } else {
                                    i7 = eg1Var.f(i17) + 4;
                                    i8 = eg1Var.f(i18);
                                }
                                z2 = z6;
                            } else {
                                int f9 = eg1Var.f(i16);
                                if (f9 != 0) {
                                    i7 = f9 + 2;
                                    z2 = z6;
                                    i8 = 0;
                                } else {
                                    z2 = true;
                                    i7 = 0;
                                    i8 = 0;
                                }
                            }
                            if (i7 == 0 || paint2 == null) {
                                i9 = i13;
                                i10 = i16;
                                i11 = i17;
                            } else {
                                if (bArr2 != 0) {
                                    i8 = bArr2[i8];
                                }
                                paint2.setColor(iArr[i8]);
                                i10 = i16;
                                i11 = 2;
                                i9 = i13;
                                canvas.drawRect(i13, i14, i13 + i7, i14 + 1, paint2);
                            }
                            i13 = i9 + i7;
                            if (z2) {
                                eg1Var.c();
                                break;
                            } else {
                                z6 = z2;
                                i16 = i10;
                                i17 = i11;
                                i18 = 4;
                                i15 = 8;
                            }
                        }
                    case 18:
                        while (true) {
                            int f10 = eg1Var.f(8);
                            if (f10 != 0) {
                                z4 = z3;
                                f3 = 1;
                            } else if (eg1Var.e()) {
                                z4 = z3;
                                f3 = eg1Var.f(7);
                                f10 = eg1Var.f(8);
                            } else {
                                int f11 = eg1Var.f(7);
                                if (f11 != 0) {
                                    z4 = z3;
                                    f3 = f11;
                                    f10 = 0;
                                } else {
                                    z4 = true;
                                    f10 = 0;
                                    f3 = 0;
                                }
                            }
                            if (f3 == 0 || paint2 == null) {
                                i12 = i13;
                            } else {
                                paint2.setColor(iArr[f10]);
                                i12 = i13;
                                canvas.drawRect(i13, i14, i13 + f3, i14 + 1, paint2);
                            }
                            i13 = i12 + f3;
                            z3 = z4 ? false : z4;
                        }
                        break;
                    default:
                        switch (f4) {
                            case 32:
                                bArr5 = a(4, 4, eg1Var);
                                break;
                            case 33:
                                bArr3 = a(4, 8, eg1Var);
                                break;
                            case 34:
                                bArr4 = a(16, 8, eg1Var);
                                break;
                        }
                }
            } else {
                i14 += 2;
                i13 = i2;
            }
            paint2 = paint;
        }
    }

    public static ux3 o(eg1 eg1Var, int i) {
        int f;
        int i2;
        int f2;
        int i3;
        int i4;
        int i5 = 8;
        int f3 = eg1Var.f(8);
        eg1Var.n(8);
        int i6 = 2;
        int i7 = i - 2;
        int i8 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] h = h();
        int[] j = j();
        while (i7 > 0) {
            int f4 = eg1Var.f(i5);
            int f5 = eg1Var.f(i5);
            int[] iArr2 = (f5 & 128) != 0 ? iArr : (f5 & 64) != 0 ? h : j;
            if ((f5 & 1) != 0) {
                i3 = eg1Var.f(i5);
                i4 = eg1Var.f(i5);
                f = eg1Var.f(i5);
                f2 = eg1Var.f(i5);
                i2 = i7 - 6;
            } else {
                int f6 = eg1Var.f(6) << i6;
                int f7 = eg1Var.f(4) << 4;
                f = eg1Var.f(4) << 4;
                i2 = i7 - 4;
                f2 = eg1Var.f(i6) << 6;
                i3 = f6;
                i4 = f7;
            }
            if (i3 == 0) {
                i4 = i8;
                f = i4;
                f2 = 255;
            }
            double d = i3;
            double d2 = i4 - 128;
            double d3 = f - 128;
            iArr2[f4] = l((byte) (255 - (f2 & v18.d4)), ovc.j((int) ((1.402d * d2) + d), 0, v18.d4), ovc.j((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, v18.d4), ovc.j((int) ((d3 * 1.772d) + d), 0, v18.d4));
            i7 = i2;
            i8 = 0;
            f3 = f3;
            j = j;
            i5 = 8;
            i6 = 2;
        }
        return new ux3(f3, iArr, h, j);
    }

    public static wx3 p(eg1 eg1Var) {
        byte[] bArr;
        int f = eg1Var.f(16);
        eg1Var.n(4);
        int f2 = eg1Var.f(2);
        boolean e = eg1Var.e();
        eg1Var.n(1);
        byte[] bArr2 = ovc.b;
        if (f2 == 1) {
            eg1Var.n(eg1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = eg1Var.f(16);
            int f4 = eg1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                eg1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                eg1Var.i(f4, bArr);
                return new wx3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new wx3(f, e, bArr2, bArr);
    }

    @Override // gu2
    public final Object b(Class cls) {
        return i(kg9.a(cls));
    }

    @Override // gu2
    public final Set c(kg9 kg9Var) {
        vc9 vc9Var;
        synchronized (this) {
            vc9Var = (ge6) ((HashMap) this.c).get(kg9Var);
            if (vc9Var == null) {
                vc9Var = n;
            }
        }
        return (Set) vc9Var.get();
    }

    public final void d(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            vt2 vt2Var = (vt2) entry.getKey();
            vc9 vc9Var = (vc9) entry.getValue();
            byte b = vt2Var.d;
            if (b == 1 || (b == 2 && z)) {
                vc9Var.get();
            }
        }
        ra4 ra4Var = (ra4) this.e;
        synchronized (ra4Var) {
            arrayDeque = ra4Var.b;
            if (arrayDeque != null) {
                ra4Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw ny6.j(it);
            }
        }
    }

    @Override // gu2
    public final vc9 e(Class cls) {
        return g(kg9.a(cls));
    }

    @Override // gu2
    public final b98 f(kg9 kg9Var) {
        vc9 g = g(kg9Var);
        return g == null ? new b98(b98.c, b98.d) : g instanceof b98 ? (b98) g : new b98(null, g);
    }

    @Override // gu2
    public final synchronized vc9 g(kg9 kg9Var) {
        pif.a(kg9Var, "Null interface requested.");
        return (vc9) ((HashMap) this.b).get(kg9Var);
    }

    @Override // gu2
    public final Object i(kg9 kg9Var) {
        vc9 g = g(kg9Var);
        if (g == null) {
            return null;
        }
        return g.get();
    }

    @Override // ywb
    public final /* synthetic */ owb k(int i, int i2, byte[] bArr) {
        return le9.a(this, bArr, i2);
    }

    public final void m(boolean z) {
        HashMap hashMap;
        AtomicReference atomicReference = (AtomicReference) this.f;
        Boolean valueOf = Boolean.valueOf(z);
        while (!atomicReference.compareAndSet(null, valueOf)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        synchronized (this) {
            hashMap = new HashMap((HashMap) this.a);
        }
        d(hashMap, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // ywb
    public final void q(byte[] bArr, int i, int i2, xwb xwbVar, kx2 kx2Var) {
        n83 n83Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        SparseArray sparseArray2;
        int i6;
        yx3 yx3Var;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int[] iArr2;
        SparseArray sparseArray3;
        int i10;
        Paint paint2;
        int i11;
        yx3 yx3Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        nu2 nu2Var = this;
        eg1 eg1Var = new eg1(i + i2, bArr);
        eg1Var.l(i);
        Paint paint3 = (Paint) nu2Var.b;
        Canvas canvas = (Canvas) nu2Var.c;
        ay3 ay3Var = (ay3) nu2Var.f;
        SparseArray sparseArray4 = ay3Var.f;
        SparseArray sparseArray5 = ay3Var.g;
        int i16 = ay3Var.b;
        SparseArray sparseArray6 = ay3Var.c;
        SparseArray sparseArray7 = ay3Var.d;
        SparseArray sparseArray8 = ay3Var.e;
        int i17 = ay3Var.a;
        while (eg1Var.b() >= 48 && eg1Var.f(8) == 15) {
            int f = eg1Var.f(8);
            int f2 = eg1Var.f(16);
            int f3 = eg1Var.f(16);
            int d = eg1Var.d() + f3;
            if ((f3 << 3) > eg1Var.b()) {
                v0e.g("DvbParser", "Data field length exceeds limit");
                eg1Var.n(eg1Var.b());
                sparseArray3 = sparseArray5;
                i10 = i16;
                paint2 = paint3;
                i11 = i17;
            } else {
                switch (f) {
                    case 16:
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        if (f2 == i17) {
                            t01 t01Var = ay3Var.i;
                            int i18 = 8;
                            eg1Var.f(8);
                            int f4 = eg1Var.f(4);
                            int f5 = eg1Var.f(2);
                            eg1Var.n(2);
                            int i19 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i19 > 0) {
                                int f6 = eg1Var.f(i18);
                                eg1Var.n(i18);
                                sparseArray9.put(f6, new xx3(eg1Var.f(16), eg1Var.f(16)));
                                i17 = i17;
                                i19 -= 6;
                                i18 = 8;
                            }
                            i11 = i17;
                            t01 t01Var2 = new t01(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                ay3Var.i = t01Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (t01Var != null && t01Var.b != f4) {
                                ay3Var.i = t01Var2;
                                break;
                            }
                        }
                        i11 = i17;
                        break;
                    case 17:
                        t01 t01Var3 = ay3Var.i;
                        if (f2 == i17 && t01Var3 != null) {
                            int f7 = eg1Var.f(8);
                            eg1Var.n(4);
                            boolean e = eg1Var.e();
                            eg1Var.n(3);
                            int f8 = eg1Var.f(16);
                            int f9 = eg1Var.f(16);
                            eg1Var.f(3);
                            int f10 = eg1Var.f(3);
                            int i20 = 2;
                            eg1Var.n(2);
                            int f11 = eg1Var.f(8);
                            int f12 = eg1Var.f(8);
                            int f13 = eg1Var.f(4);
                            int f14 = eg1Var.f(2);
                            eg1Var.n(2);
                            int i21 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i21 > 0) {
                                int i22 = i16;
                                int i23 = i21;
                                int f15 = eg1Var.f(16);
                                int f16 = eg1Var.f(i20);
                                eg1Var.f(i20);
                                Paint paint4 = paint3;
                                int f17 = eg1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                eg1Var.n(4);
                                int f18 = eg1Var.f(12);
                                int i24 = i23 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    eg1Var.f(8);
                                    eg1Var.f(8);
                                    i24 = i23 - 8;
                                }
                                sparseArray10.put(f15, new zx3(f17, f18));
                                i21 = i24;
                                i16 = i22;
                                paint3 = paint4;
                                sparseArray5 = sparseArray11;
                                i20 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i10 = i16;
                            paint2 = paint3;
                            yx3 yx3Var3 = new yx3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (t01Var3.c == 0 && (yx3Var2 = (yx3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = yx3Var2.j;
                                for (int i25 = 0; i25 < sparseArray12.size(); i25++) {
                                    yx3Var3.j.put(sparseArray12.keyAt(i25), (zx3) sparseArray12.valueAt(i25));
                                }
                            }
                            sparseArray6.put(yx3Var3.a, yx3Var3);
                            i11 = i17;
                            break;
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 18:
                        if (f2 == i17) {
                            ux3 o = o(eg1Var, f3);
                            sparseArray7.put(o.a, o);
                        } else if (f2 == i16) {
                            ux3 o2 = o(eg1Var, f3);
                            sparseArray4.put(o2.a, o2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 19:
                        if (f2 == i17) {
                            wx3 p = p(eg1Var);
                            sparseArray8.put(p.a, p);
                        } else if (f2 == i16) {
                            wx3 p2 = p(eg1Var);
                            sparseArray5.put(p2.a, p2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 20:
                        if (f2 == i17) {
                            eg1Var.n(4);
                            boolean e2 = eg1Var.e();
                            eg1Var.n(3);
                            int f19 = eg1Var.f(16);
                            int f20 = eg1Var.f(16);
                            if (e2) {
                                int f21 = eg1Var.f(16);
                                int f22 = eg1Var.f(16);
                                int f23 = eg1Var.f(16);
                                i12 = f22;
                                i13 = eg1Var.f(16);
                                i15 = f23;
                                i14 = f21;
                            } else {
                                i12 = f19;
                                i13 = f20;
                                i14 = 0;
                                i15 = 0;
                            }
                            ay3Var.h = new vx3(f19, f20, i14, i12, i15, i13);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    default:
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                }
                eg1Var.o(d - eg1Var.d());
            }
            i17 = i11;
            i16 = i10;
            paint3 = paint2;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint5 = paint3;
        t01 t01Var4 = ay3Var.i;
        if (t01Var4 == null) {
            xu4 xu4Var = uz5.b;
            n83Var = new n83(-9223372036854775807L, -9223372036854775807L, hp9.e);
        } else {
            vx3 vx3Var = ay3Var.h;
            if (vx3Var == null) {
                vx3Var = (vx3) nu2Var.d;
            }
            int i26 = vx3Var.b;
            int i27 = vx3Var.a;
            Bitmap bitmap = (Bitmap) nu2Var.h;
            if (bitmap == null || i27 + 1 != bitmap.getWidth() || i26 + 1 != ((Bitmap) nu2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i27 + 1, i26 + 1, Bitmap.Config.ARGB_8888);
                nu2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) t01Var4.d;
            int i28 = 0;
            while (i28 < sparseArray14.size()) {
                canvas.save();
                xx3 xx3Var = (xx3) sparseArray14.valueAt(i28);
                yx3 yx3Var4 = (yx3) sparseArray6.get(sparseArray14.keyAt(i28));
                int i29 = xx3Var.a + vx3Var.c;
                int i30 = xx3Var.b + vx3Var.e;
                int i31 = yx3Var4.c;
                int i32 = yx3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i33 = yx3Var4.d;
                int i34 = i26;
                int i35 = i29 + i31;
                int i36 = i27;
                SparseArray sparseArray16 = sparseArray6;
                int i37 = i30 + i33;
                int i38 = i28;
                canvas.clipRect(i29, i30, Math.min(i35, vx3Var.d), Math.min(i37, vx3Var.f));
                ux3 ux3Var = (ux3) sparseArray7.get(i32);
                if (ux3Var == null && (ux3Var = (ux3) sparseArray4.get(i32)) == null) {
                    ux3Var = (ux3) nu2Var.e;
                }
                int[] iArr3 = ux3Var.b;
                int[] iArr4 = ux3Var.c;
                int[] iArr5 = ux3Var.d;
                vx3 vx3Var2 = vx3Var;
                SparseArray sparseArray17 = yx3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i39 = 0;
                while (i39 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i39);
                    SparseArray sparseArray19 = sparseArray17;
                    zx3 zx3Var = (zx3) sparseArray17.valueAt(i39);
                    wx3 wx3Var = (wx3) sparseArray8.get(keyAt);
                    int i40 = i39;
                    SparseArray sparseArray20 = sparseArray13;
                    if (wx3Var == null) {
                        wx3Var = (wx3) sparseArray20.get(keyAt);
                    }
                    wx3 wx3Var2 = wx3Var;
                    if (wx3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        Paint paint6 = wx3Var2.b ? null : (Paint) nu2Var.a;
                        yx3 yx3Var5 = yx3Var4;
                        int i41 = yx3Var5.e;
                        int i42 = zx3Var.a + i29;
                        int i43 = zx3Var.b + i30;
                        if (i41 == 3) {
                            sparseArray2 = sparseArray8;
                            i9 = i30;
                            iArr2 = iArr5;
                        } else {
                            sparseArray2 = sparseArray8;
                            i9 = i30;
                            iArr2 = i41 == 2 ? iArr4 : iArr3;
                        }
                        i7 = i29;
                        i8 = i31;
                        yx3Var = yx3Var5;
                        iArr = iArr4;
                        i5 = i33;
                        i6 = i9;
                        n(wx3Var2.c, iArr2, i41, i42, i43, paint6, canvas);
                        n(wx3Var2.d, iArr2, i41, i42, i43 + 1, paint6, canvas);
                    } else {
                        i5 = i33;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i6 = i30;
                        yx3Var = yx3Var4;
                        i7 = i29;
                        i8 = i31;
                        iArr = iArr4;
                    }
                    nu2Var = this;
                    i29 = i7;
                    i30 = i6;
                    yx3Var4 = yx3Var;
                    i39 = i40 + 1;
                    i33 = i5;
                    sparseArray17 = sparseArray19;
                    iArr4 = iArr;
                    sparseArray8 = sparseArray2;
                    i31 = i8;
                }
                int i44 = i33;
                SparseArray sparseArray21 = sparseArray8;
                int i45 = i30;
                yx3 yx3Var6 = yx3Var4;
                int i46 = i29;
                int i47 = i31;
                int[] iArr6 = iArr4;
                if (yx3Var6.b) {
                    int i48 = yx3Var6.e;
                    int i49 = i48 == 3 ? iArr5[yx3Var6.g] : i48 == 2 ? iArr6[yx3Var6.h] : iArr3[yx3Var6.i];
                    paint = paint5;
                    paint.setColor(i49);
                    sparseArray = sparseArray7;
                    i3 = i34;
                    i4 = i36;
                    arrayList = arrayList2;
                    canvas.drawRect(i46, i45, i35, i37, paint);
                } else {
                    sparseArray = sparseArray7;
                    i3 = i34;
                    i4 = i36;
                    arrayList = arrayList2;
                    paint = paint5;
                }
                Bitmap createBitmap2 = Bitmap.createBitmap((Bitmap) this.h, i46, i45, i47, i44);
                float f24 = i4;
                float f25 = i46 / f24;
                float f26 = i45;
                float f27 = i3;
                arrayList.add(new k83(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, TLObject.FLAG_31, -3.4028235E38f, i47 / f24, i44 / f27, false, -16777216, TLObject.FLAG_31, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                nu2Var = this;
                paint5 = paint;
                sparseArray7 = sparseArray;
                i26 = i3;
                i27 = i4;
                arrayList2 = arrayList;
                sparseArray14 = sparseArray15;
                sparseArray6 = sparseArray16;
                sparseArray4 = sparseArray18;
                sparseArray8 = sparseArray21;
                i28 = i38 + 1;
                vx3Var = vx3Var2;
            }
            n83Var = new n83(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        kx2Var.accept(n83Var);
    }

    @Override // ywb
    public final int r() {
        return 2;
    }

    @Override // ywb
    public final void reset() {
        ay3 ay3Var = (ay3) this.f;
        ay3Var.c.clear();
        ay3Var.d.clear();
        ay3Var.e.clear();
        ay3Var.f.clear();
        ay3Var.g.clear();
        ay3Var.h = null;
        ay3Var.i = null;
    }

    public final void s() {
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (vt2 vt2Var : ((HashMap) this.a).keySet()) {
            for (ak3 ak3Var : vt2Var.c) {
                boolean z = ak3Var.b == 2;
                kg9 kg9Var = ak3Var.a;
                if (z && !hashMap2.containsKey(kg9Var)) {
                    Set set = Collections.EMPTY_SET;
                    ge6 ge6Var = new ge6();
                    ge6Var.b = null;
                    ge6Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    ge6Var.a.addAll(set);
                    hashMap2.put(kg9Var, ge6Var);
                } else if (hashMap.containsKey(kg9Var)) {
                    continue;
                } else {
                    byte b = ak3Var.b;
                    if (b == 1) {
                        throw new bk3("Unsatisfied dependency for component " + vt2Var + ": " + kg9Var);
                    }
                    if (b != 2) {
                        hashMap.put(kg9Var, new b98(b98.c, b98.d));
                    }
                }
            }
        }
    }

    public final ArrayList t(ArrayList arrayList) {
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vt2 vt2Var = (vt2) obj;
            if (!vt2Var.e) {
                vc9 vc9Var = (vc9) ((HashMap) this.a).get(vt2Var);
                for (kg9 kg9Var : vt2Var.b) {
                    if (hashMap.containsKey(kg9Var)) {
                        arrayList2.add(new nd2((b98) ((vc9) hashMap.get(kg9Var)), vc9Var, (byte) 22));
                    } else {
                        hashMap.put(kg9Var, vc9Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList u() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            vt2 vt2Var = (vt2) entry.getKey();
            if (vt2Var.e) {
                vc9 vc9Var = (vc9) entry.getValue();
                for (kg9 kg9Var : vt2Var.b) {
                    if (!hashMap2.containsKey(kg9Var)) {
                        hashMap2.put(kg9Var, new HashSet());
                    }
                    ((Set) hashMap2.get(kg9Var)).add(vc9Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (hashMap.containsKey(entry2.getKey())) {
                ge6 ge6Var = (ge6) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new nd2(ge6Var, (vc9) it.next(), (byte) 23));
                }
            } else {
                kg9 kg9Var2 = (kg9) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                ge6 ge6Var2 = new ge6();
                ge6Var2.b = null;
                ge6Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                ge6Var2.a.addAll(set);
                hashMap.put(kg9Var2, ge6Var2);
            }
        }
        return arrayList;
    }

    public nu2(String str, wk4 wk4Var, p97 p97Var) {
        this.d = new pp4(this, false);
        this.e = new pp4(this, true);
        this.f = new l49((byte) 2);
        this.h = new AtomicMarkableReference(null, false);
        this.c = str;
        this.a = new as7(wk4Var);
        this.b = p97Var;
    }

    public nu2(Context context, f6c f6cVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(cm.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(cm.o());
        Drawable mutate = context.getDrawable(R.drawable.play_mini_video).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(R.drawable.filled_views).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(j6c.u0(j6c.ui, f6cVar));
    }
}
