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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ns2 implements gs2, nkb {
    public static final ls2 n = new ls2(0);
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
    public ns2(Executor executor, ArrayList arrayList, ArrayList arrayList2, ks2 ks2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        y64 y64Var = new y64(executor);
        this.e = y64Var;
        this.h = ks2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        Object[] objArr = 0;
        arrayList3.add(vr2.c(y64Var, y64.class, bkb.class, m39.class));
        arrayList3.add(vr2.c(this, ns2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            vr2 vr2Var = (vr2) obj;
            if (vr2Var != null) {
                arrayList3.add(vr2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((e29) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((ks2) this.h).f(componentRegistrar));
                        it.remove();
                    }
                } catch (wv5 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((vr2) it2.next()).b.toArray();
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
                dne.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                dne.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                vr2 vr2Var2 = (vr2) obj4;
                ((HashMap) this.a).put(vr2Var2, new e66(new ms2(this, vr2Var2, objArr == true ? 1 : 0)));
            }
            arrayList5.addAll(q(arrayList3));
            arrayList5.addAll(r());
            p();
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

    public static byte[] a(int i, int i2, ze1 ze1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) ze1Var.f(i2);
        }
        return bArr;
    }

    public static int[] f() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = k(ds7.d4, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = i & 1;
                int i3 = ds7.K1;
                int i4 = i2 != 0 ? 127 : 0;
                int i5 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i3 = 0;
                }
                iArr[i] = k(ds7.d4, i4, i5, i3);
            }
        }
        return iArr;
    }

    public static int[] g() {
        int i;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            int i3 = ds7.d4;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = k(63, i4, i5, i3);
            } else {
                int i6 = i2 & ds7.R1;
                int i7 = ds7.z2;
                if (i6 == 0) {
                    int i8 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i9 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = k(ds7.d4, i8, i9, i + i7);
                } else if (i6 == 8) {
                    int i10 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i11 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = k(ds7.K1, i10, i11, i + i7);
                } else if (i6 == 128) {
                    iArr[i2] = k(ds7.d4, ((i2 & 1) != 0 ? 43 : 0) + ds7.K1 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ds7.K1 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ds7.K1 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i6 == 136) {
                    iArr[i2] = k(ds7.d4, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int k(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public static void m(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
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
        ze1 ze1Var = new ze1(bArr.length, bArr);
        int i13 = i2;
        int i14 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (ze1Var.b() != 0) {
            int i15 = 8;
            int f4 = ze1Var.f(8);
            if (f4 != 240) {
                int i16 = 3;
                int i17 = 2;
                int i18 = 4;
                switch (f4) {
                    case 16:
                        byte[] bArr6 = i == 3 ? bArr3 == null ? s : bArr3 : i == 2 ? bArr5 == null ? r : bArr5 : null;
                        boolean z5 = false;
                        while (true) {
                            int f5 = ze1Var.f(2);
                            if (f5 != 0) {
                                z = z5;
                                i4 = f5;
                                i5 = 1;
                            } else {
                                if (ze1Var.e()) {
                                    f = ze1Var.f(3) + 3;
                                    z = z5;
                                    i4 = ze1Var.f(2);
                                } else {
                                    if (ze1Var.e()) {
                                        z = z5;
                                        i5 = 1;
                                    } else {
                                        int f6 = ze1Var.f(2);
                                        if (f6 == 0) {
                                            z = true;
                                        } else if (f6 == 1) {
                                            z = z5;
                                            i5 = 2;
                                        } else if (f6 == 2) {
                                            i5 = ze1Var.f(4) + 12;
                                            i4 = ze1Var.f(2);
                                            z = z5;
                                        } else if (f6 != 3) {
                                            z = z5;
                                        } else {
                                            f = ze1Var.f(8) + 29;
                                            i4 = ze1Var.f(2);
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
                                ze1Var.c();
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
                            int f7 = ze1Var.f(i18);
                            if (f7 != 0) {
                                z2 = z6;
                                i8 = f7;
                                i7 = 1;
                            } else if (ze1Var.e()) {
                                if (ze1Var.e()) {
                                    int f8 = ze1Var.f(i17);
                                    if (f8 == 0) {
                                        z2 = z6;
                                        i7 = 1;
                                    } else if (f8 != 1) {
                                        if (f8 == i17) {
                                            i7 = ze1Var.f(i18) + 9;
                                            f2 = ze1Var.f(i18);
                                        } else if (f8 != i16) {
                                            z2 = z6;
                                            i7 = 0;
                                        } else {
                                            i7 = ze1Var.f(i15) + 25;
                                            f2 = ze1Var.f(i18);
                                        }
                                        i8 = f2;
                                    } else {
                                        z2 = z6;
                                        i7 = i17;
                                    }
                                    i8 = 0;
                                } else {
                                    i7 = ze1Var.f(i17) + 4;
                                    i8 = ze1Var.f(i18);
                                }
                                z2 = z6;
                            } else {
                                int f9 = ze1Var.f(i16);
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
                                ze1Var.c();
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
                            int f10 = ze1Var.f(8);
                            if (f10 != 0) {
                                z4 = z3;
                                f3 = 1;
                            } else if (ze1Var.e()) {
                                z4 = z3;
                                f3 = ze1Var.f(7);
                                f10 = ze1Var.f(8);
                            } else {
                                int f11 = ze1Var.f(7);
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
                                bArr5 = a(4, 4, ze1Var);
                                break;
                            case 33:
                                bArr3 = a(4, 8, ze1Var);
                                break;
                            case 34:
                                bArr4 = a(16, 8, ze1Var);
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

    public static iu3 n(ze1 ze1Var, int i) {
        int f;
        int i2;
        int f2;
        int i3;
        int i4;
        int i5 = 8;
        int f3 = ze1Var.f(8);
        ze1Var.n(8);
        int i6 = 2;
        int i7 = i - 2;
        int i8 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] f4 = f();
        int[] g = g();
        while (i7 > 0) {
            int f5 = ze1Var.f(i5);
            int f6 = ze1Var.f(i5);
            int[] iArr2 = (f6 & 128) != 0 ? iArr : (f6 & 64) != 0 ? f4 : g;
            if ((f6 & 1) != 0) {
                i3 = ze1Var.f(i5);
                i4 = ze1Var.f(i5);
                f = ze1Var.f(i5);
                f2 = ze1Var.f(i5);
                i2 = i7 - 6;
            } else {
                int f7 = ze1Var.f(6) << i6;
                int f8 = ze1Var.f(4) << 4;
                f = ze1Var.f(4) << 4;
                i2 = i7 - 4;
                f2 = ze1Var.f(i6) << 6;
                i3 = f7;
                i4 = f8;
            }
            if (i3 == 0) {
                i4 = i8;
                f = i4;
                f2 = 255;
            }
            double d = i3;
            double d2 = i4 - 128;
            double d3 = f - 128;
            iArr2[f5] = k((byte) (255 - (f2 & ds7.d4)), gic.i((int) ((1.402d * d2) + d), 0, ds7.d4), gic.i((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, ds7.d4), gic.i((int) ((d3 * 1.772d) + d), 0, ds7.d4));
            i7 = i2;
            i8 = 0;
            f3 = f3;
            g = g;
            i5 = 8;
            i6 = 2;
        }
        return new iu3(f3, iArr, f4, g);
    }

    public static ku3 o(ze1 ze1Var) {
        byte[] bArr;
        int f = ze1Var.f(16);
        ze1Var.n(4);
        int f2 = ze1Var.f(2);
        boolean e = ze1Var.e();
        ze1Var.n(1);
        byte[] bArr2 = gic.b;
        if (f2 == 1) {
            ze1Var.n(ze1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = ze1Var.f(16);
            int f4 = ze1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                ze1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                ze1Var.i(f4, bArr);
                return new ku3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new ku3(f, e, bArr2, bArr);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // nkb
    public final void E(byte[] bArr, int i, int i2, mkb mkbVar, kv2 kv2Var) {
        o63 o63Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        SparseArray sparseArray2;
        int i6;
        mu3 mu3Var;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int[] iArr2;
        SparseArray sparseArray3;
        int i10;
        Paint paint2;
        int i11;
        mu3 mu3Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        ns2 ns2Var = this;
        ze1 ze1Var = new ze1(i + i2, bArr);
        ze1Var.l(i);
        Paint paint3 = (Paint) ns2Var.b;
        Canvas canvas = (Canvas) ns2Var.c;
        ou3 ou3Var = (ou3) ns2Var.f;
        SparseArray sparseArray4 = ou3Var.f;
        SparseArray sparseArray5 = ou3Var.g;
        int i16 = ou3Var.b;
        SparseArray sparseArray6 = ou3Var.c;
        SparseArray sparseArray7 = ou3Var.d;
        SparseArray sparseArray8 = ou3Var.e;
        int i17 = ou3Var.a;
        while (ze1Var.b() >= 48 && ze1Var.f(8) == 15) {
            int f = ze1Var.f(8);
            int f2 = ze1Var.f(16);
            int f3 = ze1Var.f(16);
            int d = ze1Var.d() + f3;
            if ((f3 << 3) > ze1Var.b()) {
                amd.f("DvbParser", "Data field length exceeds limit");
                ze1Var.n(ze1Var.b());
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
                            qk0 qk0Var = ou3Var.i;
                            int i18 = 8;
                            ze1Var.f(8);
                            int f4 = ze1Var.f(4);
                            int f5 = ze1Var.f(2);
                            ze1Var.n(2);
                            int i19 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i19 > 0) {
                                int f6 = ze1Var.f(i18);
                                ze1Var.n(i18);
                                sparseArray9.put(f6, new lu3(ze1Var.f(16), ze1Var.f(16)));
                                i17 = i17;
                                i19 -= 6;
                                i18 = 8;
                            }
                            i11 = i17;
                            qk0 qk0Var2 = new qk0(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                ou3Var.i = qk0Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (qk0Var != null && qk0Var.b != f4) {
                                ou3Var.i = qk0Var2;
                                break;
                            }
                        }
                        i11 = i17;
                        break;
                    case 17:
                        qk0 qk0Var3 = ou3Var.i;
                        if (f2 == i17 && qk0Var3 != null) {
                            int f7 = ze1Var.f(8);
                            ze1Var.n(4);
                            boolean e = ze1Var.e();
                            ze1Var.n(3);
                            int f8 = ze1Var.f(16);
                            int f9 = ze1Var.f(16);
                            ze1Var.f(3);
                            int f10 = ze1Var.f(3);
                            int i20 = 2;
                            ze1Var.n(2);
                            int f11 = ze1Var.f(8);
                            int f12 = ze1Var.f(8);
                            int f13 = ze1Var.f(4);
                            int f14 = ze1Var.f(2);
                            ze1Var.n(2);
                            int i21 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i21 > 0) {
                                int i22 = i16;
                                int i23 = i21;
                                int f15 = ze1Var.f(16);
                                int f16 = ze1Var.f(i20);
                                ze1Var.f(i20);
                                Paint paint4 = paint3;
                                int f17 = ze1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                ze1Var.n(4);
                                int f18 = ze1Var.f(12);
                                int i24 = i23 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    ze1Var.f(8);
                                    ze1Var.f(8);
                                    i24 = i23 - 8;
                                }
                                sparseArray10.put(f15, new nu3(f17, f18));
                                i21 = i24;
                                i16 = i22;
                                paint3 = paint4;
                                sparseArray5 = sparseArray11;
                                i20 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i10 = i16;
                            paint2 = paint3;
                            mu3 mu3Var3 = new mu3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (qk0Var3.c == 0 && (mu3Var2 = (mu3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = mu3Var2.j;
                                for (int i25 = 0; i25 < sparseArray12.size(); i25++) {
                                    mu3Var3.j.put(sparseArray12.keyAt(i25), (nu3) sparseArray12.valueAt(i25));
                                }
                            }
                            sparseArray6.put(mu3Var3.a, mu3Var3);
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
                            iu3 n2 = n(ze1Var, f3);
                            sparseArray7.put(n2.a, n2);
                        } else if (f2 == i16) {
                            iu3 n3 = n(ze1Var, f3);
                            sparseArray4.put(n3.a, n3);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 19:
                        if (f2 == i17) {
                            ku3 o = o(ze1Var);
                            sparseArray8.put(o.a, o);
                        } else if (f2 == i16) {
                            ku3 o2 = o(ze1Var);
                            sparseArray5.put(o2.a, o2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 20:
                        if (f2 == i17) {
                            ze1Var.n(4);
                            boolean e2 = ze1Var.e();
                            ze1Var.n(3);
                            int f19 = ze1Var.f(16);
                            int f20 = ze1Var.f(16);
                            if (e2) {
                                int f21 = ze1Var.f(16);
                                int f22 = ze1Var.f(16);
                                int f23 = ze1Var.f(16);
                                i12 = f22;
                                i13 = ze1Var.f(16);
                                i15 = f23;
                                i14 = f21;
                            } else {
                                i12 = f19;
                                i13 = f20;
                                i14 = 0;
                                i15 = 0;
                            }
                            ou3Var.h = new ju3(f19, f20, i14, i12, i15, i13);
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
                ze1Var.o(d - ze1Var.d());
            }
            i17 = i11;
            i16 = i10;
            paint3 = paint2;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint5 = paint3;
        qk0 qk0Var4 = ou3Var.i;
        if (qk0Var4 == null) {
            gs5 gs5Var = is5.b;
            o63Var = new o63(-9223372036854775807L, -9223372036854775807L, se9.e);
        } else {
            ju3 ju3Var = ou3Var.h;
            if (ju3Var == null) {
                ju3Var = (ju3) ns2Var.d;
            }
            int i26 = ju3Var.b;
            int i27 = ju3Var.a;
            Bitmap bitmap = (Bitmap) ns2Var.h;
            if (bitmap == null || i27 + 1 != bitmap.getWidth() || i26 + 1 != ((Bitmap) ns2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i27 + 1, i26 + 1, Bitmap.Config.ARGB_8888);
                ns2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) qk0Var4.d;
            int i28 = 0;
            while (i28 < sparseArray14.size()) {
                canvas.save();
                lu3 lu3Var = (lu3) sparseArray14.valueAt(i28);
                mu3 mu3Var4 = (mu3) sparseArray6.get(sparseArray14.keyAt(i28));
                int i29 = lu3Var.a + ju3Var.c;
                int i30 = lu3Var.b + ju3Var.e;
                int i31 = mu3Var4.c;
                int i32 = mu3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i33 = mu3Var4.d;
                int i34 = i26;
                int i35 = i29 + i31;
                int i36 = i27;
                SparseArray sparseArray16 = sparseArray6;
                int i37 = i30 + i33;
                int i38 = i28;
                canvas.clipRect(i29, i30, Math.min(i35, ju3Var.d), Math.min(i37, ju3Var.f));
                iu3 iu3Var = (iu3) sparseArray7.get(i32);
                if (iu3Var == null && (iu3Var = (iu3) sparseArray4.get(i32)) == null) {
                    iu3Var = (iu3) ns2Var.e;
                }
                int[] iArr3 = iu3Var.b;
                int[] iArr4 = iu3Var.c;
                int[] iArr5 = iu3Var.d;
                ju3 ju3Var2 = ju3Var;
                SparseArray sparseArray17 = mu3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i39 = 0;
                while (i39 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i39);
                    SparseArray sparseArray19 = sparseArray17;
                    nu3 nu3Var = (nu3) sparseArray17.valueAt(i39);
                    ku3 ku3Var = (ku3) sparseArray8.get(keyAt);
                    int i40 = i39;
                    SparseArray sparseArray20 = sparseArray13;
                    if (ku3Var == null) {
                        ku3Var = (ku3) sparseArray20.get(keyAt);
                    }
                    ku3 ku3Var2 = ku3Var;
                    if (ku3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        Paint paint6 = ku3Var2.b ? null : (Paint) ns2Var.a;
                        mu3 mu3Var5 = mu3Var4;
                        int i41 = mu3Var5.e;
                        int i42 = nu3Var.a + i29;
                        int i43 = nu3Var.b + i30;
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
                        mu3Var = mu3Var5;
                        iArr = iArr4;
                        i5 = i33;
                        i6 = i9;
                        m(ku3Var2.c, iArr2, i41, i42, i43, paint6, canvas);
                        m(ku3Var2.d, iArr2, i41, i42, i43 + 1, paint6, canvas);
                    } else {
                        i5 = i33;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i6 = i30;
                        mu3Var = mu3Var4;
                        i7 = i29;
                        i8 = i31;
                        iArr = iArr4;
                    }
                    ns2Var = this;
                    i29 = i7;
                    i30 = i6;
                    mu3Var4 = mu3Var;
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
                mu3 mu3Var6 = mu3Var4;
                int i46 = i29;
                int i47 = i31;
                int[] iArr6 = iArr4;
                if (mu3Var6.b) {
                    int i48 = mu3Var6.e;
                    int i49 = i48 == 3 ? iArr5[mu3Var6.g] : i48 == 2 ? iArr6[mu3Var6.h] : iArr3[mu3Var6.i];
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
                arrayList.add(new l63(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, TLObject.FLAG_31, -3.4028235E38f, i47 / f24, i44 / f27, false, -16777216, TLObject.FLAG_31, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                ns2Var = this;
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
                ju3Var = ju3Var2;
            }
            o63Var = new o63(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        kv2Var.accept(o63Var);
    }

    @Override // nkb
    public final int K() {
        return 2;
    }

    @Override // gs2
    public final Object b(Class cls) {
        return j(s59.a(cls));
    }

    @Override // gs2
    public final Set c(s59 s59Var) {
        e29 e29Var;
        synchronized (this) {
            e29Var = (g66) ((HashMap) this.c).get(s59Var);
            if (e29Var == null) {
                e29Var = n;
            }
        }
        return (Set) e29Var.get();
    }

    public final void d(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            vr2 vr2Var = (vr2) entry.getKey();
            e29 e29Var = (e29) entry.getValue();
            byte b = vr2Var.d;
            if (b == 1 || (b == 2 && z)) {
                e29Var.get();
            }
        }
        y64 y64Var = (y64) this.e;
        synchronized (y64Var) {
            arrayDeque = y64Var.b;
            if (arrayDeque != null) {
                y64Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw my6.l(it);
            }
        }
    }

    @Override // gs2
    public final e29 e(Class cls) {
        return i(s59.a(cls));
    }

    @Override // gs2
    public final xy7 h(s59 s59Var) {
        e29 i = i(s59Var);
        return i == null ? new xy7(xy7.c, xy7.d) : i instanceof xy7 ? (xy7) i : new xy7(null, i);
    }

    @Override // gs2
    public final synchronized e29 i(s59 s59Var) {
        w2f.a(s59Var, "Null interface requested.");
        return (e29) ((HashMap) this.b).get(s59Var);
    }

    @Override // gs2
    public final Object j(s59 s59Var) {
        e29 i = i(s59Var);
        if (i == null) {
            return null;
        }
        return i.get();
    }

    public final void l(boolean z) {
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

    public final void p() {
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (vr2 vr2Var : ((HashMap) this.a).keySet()) {
            for (pg3 pg3Var : vr2Var.c) {
                boolean z = pg3Var.b == 2;
                s59 s59Var = pg3Var.a;
                if (z && !hashMap2.containsKey(s59Var)) {
                    Set set = Collections.EMPTY_SET;
                    g66 g66Var = new g66();
                    g66Var.b = null;
                    g66Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    g66Var.a.addAll(set);
                    hashMap2.put(s59Var, g66Var);
                } else if (hashMap.containsKey(s59Var)) {
                    continue;
                } else {
                    byte b = pg3Var.b;
                    if (b == 1) {
                        throw new qg3("Unsatisfied dependency for component " + vr2Var + ": " + s59Var);
                    }
                    if (b != 2) {
                        hashMap.put(s59Var, new xy7(xy7.c, xy7.d));
                    }
                }
            }
        }
    }

    public final ArrayList q(ArrayList arrayList) {
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vr2 vr2Var = (vr2) obj;
            if (!vr2Var.e) {
                e29 e29Var = (e29) ((HashMap) this.a).get(vr2Var);
                for (s59 s59Var : vr2Var.b) {
                    if (hashMap.containsKey(s59Var)) {
                        arrayList2.add(new xb2((xy7) ((e29) hashMap.get(s59Var)), e29Var, (byte) 22));
                    } else {
                        hashMap.put(s59Var, e29Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList r() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            vr2 vr2Var = (vr2) entry.getKey();
            if (vr2Var.e) {
                e29 e29Var = (e29) entry.getValue();
                for (s59 s59Var : vr2Var.b) {
                    if (!hashMap2.containsKey(s59Var)) {
                        hashMap2.put(s59Var, new HashSet());
                    }
                    ((Set) hashMap2.get(s59Var)).add(e29Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (hashMap.containsKey(entry2.getKey())) {
                g66 g66Var = (g66) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new xb2(g66Var, (e29) it.next(), (byte) 23));
                }
            } else {
                s59 s59Var2 = (s59) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                g66 g66Var2 = new g66();
                g66Var2.b = null;
                g66Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                g66Var2.a.addAll(set);
                hashMap.put(s59Var2, g66Var2);
            }
        }
        return arrayList;
    }

    @Override // nkb
    public final void reset() {
        ou3 ou3Var = (ou3) this.f;
        ou3Var.c.clear();
        ou3Var.d.clear();
        ou3Var.e.clear();
        ou3Var.f.clear();
        ou3Var.g.clear();
        ou3Var.h = null;
        ou3Var.i = null;
    }

    @Override // nkb
    public final /* synthetic */ dkb s(int i, int i2, byte[] bArr) {
        return cn9.c(this, bArr, i2);
    }

    public ns2(String str, yf4 yf4Var, n17 n17Var) {
        this.d = new pk4(this, false);
        this.e = new pk4(this, true);
        this.f = new fj2((byte) 4);
        this.h = new AtomicMarkableReference(null, false);
        this.c = str;
        this.a = new vj7(yf4Var);
        this.b = n17Var;
    }

    public ns2(Context context, rtb rtbVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(ol.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(ol.o());
        Drawable mutate = context.getDrawable(R.drawable.play_mini_video).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(R.drawable.filled_views).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(wtb.v0(wtb.Ci, rtbVar));
    }
}
