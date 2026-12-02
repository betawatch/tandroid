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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class as2 implements tr2, vjb {
    public static final yr2 n = new yr2(0);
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
    public as2(Executor executor, ArrayList arrayList, ArrayList arrayList2, xr2 xr2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        d64 d64Var = new d64(executor);
        this.e = d64Var;
        this.h = xr2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        Object[] objArr = 0;
        arrayList3.add(ir2.c(d64Var, d64.class, jjb.class, w29.class));
        arrayList3.add(ir2.c(this, as2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ir2 ir2Var = (ir2) obj;
            if (ir2Var != null) {
                arrayList3.add(ir2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((o19) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((xr2) this.h).f(componentRegistrar));
                        it.remove();
                    }
                } catch (cv5 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((ir2) it2.next()).b.toArray();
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
                fme.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                fme.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                ir2 ir2Var2 = (ir2) obj4;
                ((HashMap) this.a).put(ir2Var2, new k56(new zr2(this, ir2Var2, objArr == true ? 1 : 0)));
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
            h((HashMap) this.a, bool.booleanValue());
        }
    }

    public static byte[] g(int i, int i2, ne1 ne1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) ne1Var.f(i2);
        }
        return bArr;
    }

    public static int[] i() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = k(or7.d4, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = i & 1;
                int i3 = or7.K1;
                int i4 = i2 != 0 ? 127 : 0;
                int i5 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i3 = 0;
                }
                iArr[i] = k(or7.d4, i4, i5, i3);
            }
        }
        return iArr;
    }

    public static int[] j() {
        int i;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            int i3 = or7.d4;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = k(63, i4, i5, i3);
            } else {
                int i6 = i2 & or7.R1;
                int i7 = or7.z2;
                if (i6 == 0) {
                    int i8 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i9 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = k(or7.d4, i8, i9, i + i7);
                } else if (i6 == 8) {
                    int i10 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i11 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = k(or7.K1, i10, i11, i + i7);
                } else if (i6 == 128) {
                    iArr[i2] = k(or7.d4, ((i2 & 1) != 0 ? 43 : 0) + or7.K1 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + or7.K1 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + or7.K1 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i6 == 136) {
                    iArr[i2] = k(or7.d4, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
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
        ne1 ne1Var = new ne1(bArr.length, bArr);
        int i13 = i2;
        int i14 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (ne1Var.b() != 0) {
            int i15 = 8;
            int f4 = ne1Var.f(8);
            if (f4 != 240) {
                int i16 = 3;
                int i17 = 2;
                int i18 = 4;
                switch (f4) {
                    case 16:
                        byte[] bArr6 = i == 3 ? bArr3 == null ? s : bArr3 : i == 2 ? bArr5 == null ? r : bArr5 : null;
                        boolean z5 = false;
                        while (true) {
                            int f5 = ne1Var.f(2);
                            if (f5 != 0) {
                                z = z5;
                                i4 = f5;
                                i5 = 1;
                            } else {
                                if (ne1Var.e()) {
                                    f = ne1Var.f(3) + 3;
                                    z = z5;
                                    i4 = ne1Var.f(2);
                                } else {
                                    if (ne1Var.e()) {
                                        z = z5;
                                        i5 = 1;
                                    } else {
                                        int f6 = ne1Var.f(2);
                                        if (f6 == 0) {
                                            z = true;
                                        } else if (f6 == 1) {
                                            z = z5;
                                            i5 = 2;
                                        } else if (f6 == 2) {
                                            i5 = ne1Var.f(4) + 12;
                                            i4 = ne1Var.f(2);
                                            z = z5;
                                        } else if (f6 != 3) {
                                            z = z5;
                                        } else {
                                            f = ne1Var.f(8) + 29;
                                            i4 = ne1Var.f(2);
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
                                ne1Var.c();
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
                            int f7 = ne1Var.f(i18);
                            if (f7 != 0) {
                                z2 = z6;
                                i8 = f7;
                                i7 = 1;
                            } else if (ne1Var.e()) {
                                if (ne1Var.e()) {
                                    int f8 = ne1Var.f(i17);
                                    if (f8 == 0) {
                                        z2 = z6;
                                        i7 = 1;
                                    } else if (f8 != 1) {
                                        if (f8 == i17) {
                                            i7 = ne1Var.f(i18) + 9;
                                            f2 = ne1Var.f(i18);
                                        } else if (f8 != i16) {
                                            z2 = z6;
                                            i7 = 0;
                                        } else {
                                            i7 = ne1Var.f(i15) + 25;
                                            f2 = ne1Var.f(i18);
                                        }
                                        i8 = f2;
                                    } else {
                                        z2 = z6;
                                        i7 = i17;
                                    }
                                    i8 = 0;
                                } else {
                                    i7 = ne1Var.f(i17) + 4;
                                    i8 = ne1Var.f(i18);
                                }
                                z2 = z6;
                            } else {
                                int f9 = ne1Var.f(i16);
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
                                ne1Var.c();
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
                            int f10 = ne1Var.f(8);
                            if (f10 != 0) {
                                z4 = z3;
                                f3 = 1;
                            } else if (ne1Var.e()) {
                                z4 = z3;
                                f3 = ne1Var.f(7);
                                f10 = ne1Var.f(8);
                            } else {
                                int f11 = ne1Var.f(7);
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
                                bArr5 = g(4, 4, ne1Var);
                                break;
                            case 33:
                                bArr3 = g(4, 8, ne1Var);
                                break;
                            case 34:
                                bArr4 = g(16, 8, ne1Var);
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

    public static ot3 n(ne1 ne1Var, int i) {
        int f;
        int i2;
        int f2;
        int i3;
        int i4;
        int i5 = 8;
        int f3 = ne1Var.f(8);
        ne1Var.n(8);
        int i6 = 2;
        int i7 = i - 2;
        int i8 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] i9 = i();
        int[] j = j();
        while (i7 > 0) {
            int f4 = ne1Var.f(i5);
            int f5 = ne1Var.f(i5);
            int[] iArr2 = (f5 & 128) != 0 ? iArr : (f5 & 64) != 0 ? i9 : j;
            if ((f5 & 1) != 0) {
                i3 = ne1Var.f(i5);
                i4 = ne1Var.f(i5);
                f = ne1Var.f(i5);
                f2 = ne1Var.f(i5);
                i2 = i7 - 6;
            } else {
                int f6 = ne1Var.f(6) << i6;
                int f7 = ne1Var.f(4) << 4;
                f = ne1Var.f(4) << 4;
                i2 = i7 - 4;
                f2 = ne1Var.f(i6) << 6;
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
            iArr2[f4] = k((byte) (255 - (f2 & or7.d4)), mhc.i((int) ((1.402d * d2) + d), 0, or7.d4), mhc.i((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, or7.d4), mhc.i((int) ((d3 * 1.772d) + d), 0, or7.d4));
            i7 = i2;
            i8 = 0;
            f3 = f3;
            j = j;
            i5 = 8;
            i6 = 2;
        }
        return new ot3(f3, iArr, i9, j);
    }

    public static qt3 o(ne1 ne1Var) {
        byte[] bArr;
        int f = ne1Var.f(16);
        ne1Var.n(4);
        int f2 = ne1Var.f(2);
        boolean e = ne1Var.e();
        ne1Var.n(1);
        byte[] bArr2 = mhc.b;
        if (f2 == 1) {
            ne1Var.n(ne1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = ne1Var.f(16);
            int f4 = ne1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                ne1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                ne1Var.i(f4, bArr);
                return new qt3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new qt3(f, e, bArr2, bArr);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // vjb
    public final void B(byte[] bArr, int i, int i2, ujb ujbVar, ru2 ru2Var) {
        v53 v53Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        SparseArray sparseArray2;
        int i6;
        st3 st3Var;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int[] iArr2;
        SparseArray sparseArray3;
        int i10;
        Paint paint2;
        int i11;
        st3 st3Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        as2 as2Var = this;
        ne1 ne1Var = new ne1(i + i2, bArr);
        ne1Var.l(i);
        Paint paint3 = (Paint) as2Var.b;
        Canvas canvas = (Canvas) as2Var.c;
        ut3 ut3Var = (ut3) as2Var.f;
        SparseArray sparseArray4 = ut3Var.f;
        SparseArray sparseArray5 = ut3Var.g;
        int i16 = ut3Var.b;
        SparseArray sparseArray6 = ut3Var.c;
        SparseArray sparseArray7 = ut3Var.d;
        SparseArray sparseArray8 = ut3Var.e;
        int i17 = ut3Var.a;
        while (ne1Var.b() >= 48 && ne1Var.f(8) == 15) {
            int f = ne1Var.f(8);
            int f2 = ne1Var.f(16);
            int f3 = ne1Var.f(16);
            int d = ne1Var.d() + f3;
            if ((f3 << 3) > ne1Var.b()) {
                bld.f("DvbParser", "Data field length exceeds limit");
                ne1Var.n(ne1Var.b());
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
                            dk0 dk0Var = ut3Var.i;
                            int i18 = 8;
                            ne1Var.f(8);
                            int f4 = ne1Var.f(4);
                            int f5 = ne1Var.f(2);
                            ne1Var.n(2);
                            int i19 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i19 > 0) {
                                int f6 = ne1Var.f(i18);
                                ne1Var.n(i18);
                                sparseArray9.put(f6, new rt3(ne1Var.f(16), ne1Var.f(16)));
                                i17 = i17;
                                i19 -= 6;
                                i18 = 8;
                            }
                            i11 = i17;
                            dk0 dk0Var2 = new dk0(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                ut3Var.i = dk0Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (dk0Var != null && dk0Var.b != f4) {
                                ut3Var.i = dk0Var2;
                                break;
                            }
                        }
                        i11 = i17;
                        break;
                    case 17:
                        dk0 dk0Var3 = ut3Var.i;
                        if (f2 == i17 && dk0Var3 != null) {
                            int f7 = ne1Var.f(8);
                            ne1Var.n(4);
                            boolean e = ne1Var.e();
                            ne1Var.n(3);
                            int f8 = ne1Var.f(16);
                            int f9 = ne1Var.f(16);
                            ne1Var.f(3);
                            int f10 = ne1Var.f(3);
                            int i20 = 2;
                            ne1Var.n(2);
                            int f11 = ne1Var.f(8);
                            int f12 = ne1Var.f(8);
                            int f13 = ne1Var.f(4);
                            int f14 = ne1Var.f(2);
                            ne1Var.n(2);
                            int i21 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i21 > 0) {
                                int i22 = i16;
                                int i23 = i21;
                                int f15 = ne1Var.f(16);
                                int f16 = ne1Var.f(i20);
                                ne1Var.f(i20);
                                Paint paint4 = paint3;
                                int f17 = ne1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                ne1Var.n(4);
                                int f18 = ne1Var.f(12);
                                int i24 = i23 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    ne1Var.f(8);
                                    ne1Var.f(8);
                                    i24 = i23 - 8;
                                }
                                sparseArray10.put(f15, new tt3(f17, f18));
                                i21 = i24;
                                i16 = i22;
                                paint3 = paint4;
                                sparseArray5 = sparseArray11;
                                i20 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i10 = i16;
                            paint2 = paint3;
                            st3 st3Var3 = new st3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (dk0Var3.c == 0 && (st3Var2 = (st3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = st3Var2.j;
                                for (int i25 = 0; i25 < sparseArray12.size(); i25++) {
                                    st3Var3.j.put(sparseArray12.keyAt(i25), (tt3) sparseArray12.valueAt(i25));
                                }
                            }
                            sparseArray6.put(st3Var3.a, st3Var3);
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
                            ot3 n2 = n(ne1Var, f3);
                            sparseArray7.put(n2.a, n2);
                        } else if (f2 == i16) {
                            ot3 n3 = n(ne1Var, f3);
                            sparseArray4.put(n3.a, n3);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 19:
                        if (f2 == i17) {
                            qt3 o = o(ne1Var);
                            sparseArray8.put(o.a, o);
                        } else if (f2 == i16) {
                            qt3 o2 = o(ne1Var);
                            sparseArray5.put(o2.a, o2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 20:
                        if (f2 == i17) {
                            ne1Var.n(4);
                            boolean e2 = ne1Var.e();
                            ne1Var.n(3);
                            int f19 = ne1Var.f(16);
                            int f20 = ne1Var.f(16);
                            if (e2) {
                                int f21 = ne1Var.f(16);
                                int f22 = ne1Var.f(16);
                                int f23 = ne1Var.f(16);
                                i12 = f22;
                                i13 = ne1Var.f(16);
                                i15 = f23;
                                i14 = f21;
                            } else {
                                i12 = f19;
                                i13 = f20;
                                i14 = 0;
                                i15 = 0;
                            }
                            ut3Var.h = new pt3(f19, f20, i14, i12, i15, i13);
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
                ne1Var.o(d - ne1Var.d());
            }
            i17 = i11;
            i16 = i10;
            paint3 = paint2;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint5 = paint3;
        dk0 dk0Var4 = ut3Var.i;
        if (dk0Var4 == null) {
            mr5 mr5Var = or5.b;
            v53Var = new v53(-9223372036854775807L, -9223372036854775807L, de9.e);
        } else {
            pt3 pt3Var = ut3Var.h;
            if (pt3Var == null) {
                pt3Var = (pt3) as2Var.d;
            }
            int i26 = pt3Var.b;
            int i27 = pt3Var.a;
            Bitmap bitmap = (Bitmap) as2Var.h;
            if (bitmap == null || i27 + 1 != bitmap.getWidth() || i26 + 1 != ((Bitmap) as2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i27 + 1, i26 + 1, Bitmap.Config.ARGB_8888);
                as2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) dk0Var4.d;
            int i28 = 0;
            while (i28 < sparseArray14.size()) {
                canvas.save();
                rt3 rt3Var = (rt3) sparseArray14.valueAt(i28);
                st3 st3Var4 = (st3) sparseArray6.get(sparseArray14.keyAt(i28));
                int i29 = rt3Var.a + pt3Var.c;
                int i30 = rt3Var.b + pt3Var.e;
                int i31 = st3Var4.c;
                int i32 = st3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i33 = st3Var4.d;
                int i34 = i26;
                int i35 = i29 + i31;
                int i36 = i27;
                SparseArray sparseArray16 = sparseArray6;
                int i37 = i30 + i33;
                int i38 = i28;
                canvas.clipRect(i29, i30, Math.min(i35, pt3Var.d), Math.min(i37, pt3Var.f));
                ot3 ot3Var = (ot3) sparseArray7.get(i32);
                if (ot3Var == null && (ot3Var = (ot3) sparseArray4.get(i32)) == null) {
                    ot3Var = (ot3) as2Var.e;
                }
                int[] iArr3 = ot3Var.b;
                int[] iArr4 = ot3Var.c;
                int[] iArr5 = ot3Var.d;
                pt3 pt3Var2 = pt3Var;
                SparseArray sparseArray17 = st3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i39 = 0;
                while (i39 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i39);
                    SparseArray sparseArray19 = sparseArray17;
                    tt3 tt3Var = (tt3) sparseArray17.valueAt(i39);
                    qt3 qt3Var = (qt3) sparseArray8.get(keyAt);
                    int i40 = i39;
                    SparseArray sparseArray20 = sparseArray13;
                    if (qt3Var == null) {
                        qt3Var = (qt3) sparseArray20.get(keyAt);
                    }
                    qt3 qt3Var2 = qt3Var;
                    if (qt3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        Paint paint6 = qt3Var2.b ? null : (Paint) as2Var.a;
                        st3 st3Var5 = st3Var4;
                        int i41 = st3Var5.e;
                        int i42 = tt3Var.a + i29;
                        int i43 = tt3Var.b + i30;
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
                        st3Var = st3Var5;
                        iArr = iArr4;
                        i5 = i33;
                        i6 = i9;
                        m(qt3Var2.c, iArr2, i41, i42, i43, paint6, canvas);
                        m(qt3Var2.d, iArr2, i41, i42, i43 + 1, paint6, canvas);
                    } else {
                        i5 = i33;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i6 = i30;
                        st3Var = st3Var4;
                        i7 = i29;
                        i8 = i31;
                        iArr = iArr4;
                    }
                    as2Var = this;
                    i29 = i7;
                    i30 = i6;
                    st3Var4 = st3Var;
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
                st3 st3Var6 = st3Var4;
                int i46 = i29;
                int i47 = i31;
                int[] iArr6 = iArr4;
                if (st3Var6.b) {
                    int i48 = st3Var6.e;
                    int i49 = i48 == 3 ? iArr5[st3Var6.g] : i48 == 2 ? iArr6[st3Var6.h] : iArr3[st3Var6.i];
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
                arrayList.add(new s53(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, TLObject.FLAG_31, -3.4028235E38f, i47 / f24, i44 / f27, false, -16777216, TLObject.FLAG_31, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                as2Var = this;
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
                pt3Var = pt3Var2;
            }
            v53Var = new v53(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        ru2Var.accept(v53Var);
    }

    @Override // vjb
    public final int L() {
        return 2;
    }

    @Override // tr2
    public final Object a(Class cls) {
        return f(c59.a(cls));
    }

    @Override // tr2
    public final Set b(c59 c59Var) {
        o19 o19Var;
        synchronized (this) {
            o19Var = (m56) ((HashMap) this.c).get(c59Var);
            if (o19Var == null) {
                o19Var = n;
            }
        }
        return (Set) o19Var.get();
    }

    @Override // tr2
    public final o19 c(Class cls) {
        return e(c59.a(cls));
    }

    @Override // tr2
    public final iy7 d(c59 c59Var) {
        o19 e = e(c59Var);
        return e == null ? new iy7(iy7.c, iy7.d) : e instanceof iy7 ? (iy7) e : new iy7(null, e);
    }

    @Override // tr2
    public final synchronized o19 e(c59 c59Var) {
        z1f.a(c59Var, "Null interface requested.");
        return (o19) ((HashMap) this.b).get(c59Var);
    }

    @Override // tr2
    public final Object f(c59 c59Var) {
        o19 e = e(c59Var);
        if (e == null) {
            return null;
        }
        return e.get();
    }

    public final void h(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            ir2 ir2Var = (ir2) entry.getKey();
            o19 o19Var = (o19) entry.getValue();
            byte b = ir2Var.d;
            if (b == 1 || (b == 2 && z)) {
                o19Var.get();
            }
        }
        d64 d64Var = (d64) this.e;
        synchronized (d64Var) {
            arrayDeque = d64Var.b;
            if (arrayDeque != null) {
                d64Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw rw6.l(it);
            }
        }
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
        h(hashMap, z);
    }

    public final void p() {
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (ir2 ir2Var : ((HashMap) this.a).keySet()) {
            for (wf3 wf3Var : ir2Var.c) {
                boolean z = wf3Var.b == 2;
                c59 c59Var = wf3Var.a;
                if (z && !hashMap2.containsKey(c59Var)) {
                    Set set = Collections.EMPTY_SET;
                    m56 m56Var = new m56();
                    m56Var.b = null;
                    m56Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    m56Var.a.addAll(set);
                    hashMap2.put(c59Var, m56Var);
                } else if (hashMap.containsKey(c59Var)) {
                    continue;
                } else {
                    byte b = wf3Var.b;
                    if (b == 1) {
                        throw new xf3("Unsatisfied dependency for component " + ir2Var + ": " + c59Var);
                    }
                    if (b != 2) {
                        hashMap.put(c59Var, new iy7(iy7.c, iy7.d));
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
            ir2 ir2Var = (ir2) obj;
            if (!ir2Var.e) {
                o19 o19Var = (o19) ((HashMap) this.a).get(ir2Var);
                for (c59 c59Var : ir2Var.b) {
                    if (hashMap.containsKey(c59Var)) {
                        arrayList2.add(new kb2((iy7) ((o19) hashMap.get(c59Var)), o19Var, (byte) 22));
                    } else {
                        hashMap.put(c59Var, o19Var);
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
            ir2 ir2Var = (ir2) entry.getKey();
            if (ir2Var.e) {
                o19 o19Var = (o19) entry.getValue();
                for (c59 c59Var : ir2Var.b) {
                    if (!hashMap2.containsKey(c59Var)) {
                        hashMap2.put(c59Var, new HashSet());
                    }
                    ((Set) hashMap2.get(c59Var)).add(o19Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (hashMap.containsKey(entry2.getKey())) {
                m56 m56Var = (m56) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new kb2(m56Var, (o19) it.next(), (byte) 23));
                }
            } else {
                c59 c59Var2 = (c59) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                m56 m56Var2 = new m56();
                m56Var2.b = null;
                m56Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                m56Var2.a.addAll(set);
                hashMap.put(c59Var2, m56Var2);
            }
        }
        return arrayList;
    }

    @Override // vjb
    public final void reset() {
        ut3 ut3Var = (ut3) this.f;
        ut3Var.c.clear();
        ut3Var.d.clear();
        ut3Var.e.clear();
        ut3Var.f.clear();
        ut3Var.g.clear();
        ut3Var.h = null;
        ut3Var.i = null;
    }

    @Override // vjb
    public final /* synthetic */ ljb s(int i, int i2, byte[] bArr) {
        return nm9.c(this, bArr, i2);
    }

    public as2(String str, df4 df4Var, u07 u07Var) {
        this.d = new wj4(this, false);
        this.e = new wj4(this, true);
        this.f = new hm4((byte) 2);
        this.h = new AtomicMarkableReference(null, false);
        this.c = str;
        this.a = new cj7(df4Var);
        this.b = u07Var;
    }

    public as2(Context context, atb atbVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(gl.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(gl.o());
        Drawable mutate = context.getDrawable(R.drawable.play_mini_video).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(R.drawable.filled_views).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(etb.v0(etb.Ci, atbVar));
    }
}
