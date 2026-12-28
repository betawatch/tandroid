// default package

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.text.TextPaint;
import android.util.Log;
import android.util.SparseArray;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.firebase.components.ComponentRegistrar;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ts2 implements ms2, xmb, m59 {
    public static final rs2 n = new rs2((byte) 0);
    public static final byte[] r = {0, 7, 8, 15};
    public static final byte[] s = {0, 119, -120, -1};
    public static final byte[] w = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Object a;
    public Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public ts2(Executor executor, ArrayList arrayList, ArrayList arrayList2, qs2 qs2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        c84 c84Var = new c84(executor);
        this.e = c84Var;
        this.h = qs2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        Object[] objArr = 0;
        arrayList3.add(bs2.c(c84Var, c84.class, lmb.class, r69.class));
        arrayList3.add(bs2.c(this, ts2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            bs2 bs2Var = (bs2) obj;
            if (bs2Var != null) {
                arrayList3.add(bs2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((n59) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((qs2) this.h).b(componentRegistrar));
                        it.remove();
                    }
                } catch (ez5 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((bs2) it2.next()).b.toArray();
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
                agh.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                agh.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                bs2 bs2Var2 = (bs2) obj4;
                ((HashMap) this.a).put(bs2Var2, new d96(new ss2(this, bs2Var2, objArr == true ? 1 : 0)));
            }
            arrayList5.addAll(r(arrayList3));
            arrayList5.addAll(s());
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
            c((HashMap) this.a, bool.booleanValue());
        }
    }

    public static byte[] a(int i, int i2, of1 of1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) of1Var.f(i2);
        }
        return bArr;
    }

    public static int[] g() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = k(yv7.d4, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = i & 1;
                int i3 = yv7.K1;
                int i4 = i2 != 0 ? 127 : 0;
                int i5 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i3 = 0;
                }
                iArr[i] = k(yv7.d4, i4, i5, i3);
            }
        }
        return iArr;
    }

    public static int[] j() {
        int i;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            int i3 = yv7.d4;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = k(63, i4, i5, i3);
            } else {
                int i6 = i2 & 136;
                int i7 = yv7.z2;
                if (i6 == 0) {
                    int i8 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i9 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = k(yv7.d4, i8, i9, i + i7);
                } else if (i6 == 8) {
                    int i10 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i11 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = k(yv7.K1, i10, i11, i + i7);
                } else if (i6 == 128) {
                    iArr[i2] = k(yv7.d4, ((i2 & 1) != 0 ? 43 : 0) + yv7.K1 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + yv7.K1 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + yv7.K1 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i6 == 136) {
                    iArr[i2] = k(yv7.d4, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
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
        of1 of1Var = new of1(bArr.length, bArr);
        int i13 = i2;
        int i14 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (of1Var.b() != 0) {
            int i15 = 8;
            int f4 = of1Var.f(8);
            if (f4 != 240) {
                int i16 = 3;
                int i17 = 2;
                int i18 = 4;
                switch (f4) {
                    case 16:
                        byte[] bArr6 = i == 3 ? bArr3 == null ? s : bArr3 : i == 2 ? bArr5 == null ? r : bArr5 : null;
                        boolean z5 = false;
                        while (true) {
                            int f5 = of1Var.f(2);
                            if (f5 != 0) {
                                z = z5;
                                i4 = f5;
                                i5 = 1;
                            } else {
                                if (of1Var.e()) {
                                    f = of1Var.f(3) + 3;
                                    z = z5;
                                    i4 = of1Var.f(2);
                                } else {
                                    if (of1Var.e()) {
                                        z = z5;
                                        i5 = 1;
                                    } else {
                                        int f6 = of1Var.f(2);
                                        if (f6 == 0) {
                                            z = true;
                                        } else if (f6 == 1) {
                                            z = z5;
                                            i5 = 2;
                                        } else if (f6 == 2) {
                                            i5 = of1Var.f(4) + 12;
                                            i4 = of1Var.f(2);
                                            z = z5;
                                        } else if (f6 != 3) {
                                            z = z5;
                                        } else {
                                            f = of1Var.f(8) + 29;
                                            i4 = of1Var.f(2);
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
                                of1Var.c();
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
                            int f7 = of1Var.f(i18);
                            if (f7 != 0) {
                                z2 = z6;
                                i8 = f7;
                                i7 = 1;
                            } else if (of1Var.e()) {
                                if (of1Var.e()) {
                                    int f8 = of1Var.f(i17);
                                    if (f8 == 0) {
                                        z2 = z6;
                                        i7 = 1;
                                    } else if (f8 != 1) {
                                        if (f8 == i17) {
                                            i7 = of1Var.f(i18) + 9;
                                            f2 = of1Var.f(i18);
                                        } else if (f8 != i16) {
                                            z2 = z6;
                                            i7 = 0;
                                        } else {
                                            i7 = of1Var.f(i15) + 25;
                                            f2 = of1Var.f(i18);
                                        }
                                        i8 = f2;
                                    } else {
                                        z2 = z6;
                                        i7 = i17;
                                    }
                                    i8 = 0;
                                } else {
                                    i7 = of1Var.f(i17) + 4;
                                    i8 = of1Var.f(i18);
                                }
                                z2 = z6;
                            } else {
                                int f9 = of1Var.f(i16);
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
                                of1Var.c();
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
                            int f10 = of1Var.f(8);
                            if (f10 != 0) {
                                z4 = z3;
                                f3 = 1;
                            } else if (of1Var.e()) {
                                z4 = z3;
                                f3 = of1Var.f(7);
                                f10 = of1Var.f(8);
                            } else {
                                int f11 = of1Var.f(7);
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
                                bArr5 = a(4, 4, of1Var);
                                break;
                            case 33:
                                bArr3 = a(4, 8, of1Var);
                                break;
                            case 34:
                                bArr4 = a(16, 8, of1Var);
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

    public static vv3 n(of1 of1Var, int i) {
        int f;
        int i2;
        int f2;
        int i3;
        int i4;
        int i5 = 8;
        int f3 = of1Var.f(8);
        of1Var.n(8);
        int i6 = 2;
        int i7 = i - 2;
        int i8 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] g = g();
        int[] j = j();
        while (i7 > 0) {
            int f4 = of1Var.f(i5);
            int f5 = of1Var.f(i5);
            int[] iArr2 = (f5 & 128) != 0 ? iArr : (f5 & 64) != 0 ? g : j;
            if ((f5 & 1) != 0) {
                i3 = of1Var.f(i5);
                i4 = of1Var.f(i5);
                f = of1Var.f(i5);
                f2 = of1Var.f(i5);
                i2 = i7 - 6;
            } else {
                int f6 = of1Var.f(6) << i6;
                int f7 = of1Var.f(4) << 4;
                f = of1Var.f(4) << 4;
                i2 = i7 - 4;
                f2 = of1Var.f(i6) << 6;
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
            iArr2[f4] = k((byte) (255 - (f2 & yv7.d4)), t7f.j((int) ((1.402d * d2) + d), 0, yv7.d4), t7f.j((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, yv7.d4), t7f.j((int) ((d3 * 1.772d) + d), 0, yv7.d4));
            i7 = i2;
            i8 = 0;
            f3 = f3;
            j = j;
            i5 = 8;
            i6 = 2;
        }
        return new vv3(f3, iArr, g, j);
    }

    public static xv3 o(of1 of1Var) {
        byte[] bArr;
        int f = of1Var.f(16);
        of1Var.n(4);
        int f2 = of1Var.f(2);
        boolean e = of1Var.e();
        of1Var.n(1);
        byte[] bArr2 = t7f.b;
        if (f2 == 1) {
            of1Var.n(of1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = of1Var.f(16);
            int f4 = of1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                of1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                of1Var.i(f4, bArr);
                return new xv3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new xv3(f, e, bArr2, bArr);
    }

    public static void t(FrameLayout frameLayout) {
        u75 u75Var = u75.e;
        Context context = frameLayout.getContext();
        int c = u75Var.c(context, v75.a);
        String b = z4g.b(context, c);
        String c2 = z4g.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = u75Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new sf3(context, a));
        }
    }

    @Override // ms2
    public final Object b(Class cls) {
        return i(z89.a(cls));
    }

    public final void c(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            bs2 bs2Var = (bs2) entry.getKey();
            n59 n59Var = (n59) entry.getValue();
            byte b = bs2Var.d;
            if (b == 1 || (b == 2 && z)) {
                n59Var.get();
            }
        }
        c84 c84Var = (c84) this.e;
        synchronized (c84Var) {
            arrayDeque = c84Var.b;
            if (arrayDeque != null) {
                c84Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw ss6.l(it);
            }
        }
    }

    @Override // ms2
    public final Set d(z89 z89Var) {
        n59 n59Var;
        synchronized (this) {
            n59Var = (f96) ((HashMap) this.c).get(z89Var);
            if (n59Var == null) {
                n59Var = n;
            }
        }
        return (Set) n59Var.get();
    }

    @Override // ms2
    public final n59 e(Class cls) {
        return h(z89.a(cls));
    }

    @Override // ms2
    public final v28 f(z89 z89Var) {
        n59 h = h(z89Var);
        return h == null ? new v28(v28.c, v28.d) : h instanceof v28 ? (v28) h : new v28(null, h);
    }

    @Override // m59
    public final Object get() {
        Context context = (Context) ((t9) this.a).a;
        km7 km7Var = (km7) ((m59) this.b).get();
        h0a h0aVar = (h0a) ((m59) this.c).get();
        bl2 bl2Var = (bl2) ((wa7) this.d).get();
        Executor executor = (Executor) ((m59) this.e).get();
        h0a h0aVar2 = (h0a) ((m59) this.f).get();
        xlf xlfVar = new xlf();
        egi egiVar = new egi((byte) 29);
        h0a h0aVar3 = (h0a) ((m59) this.h).get();
        dc0 dc0Var = new dc0();
        dc0Var.a = context;
        dc0Var.b = km7Var;
        dc0Var.c = h0aVar;
        dc0Var.d = bl2Var;
        dc0Var.e = executor;
        dc0Var.f = h0aVar2;
        dc0Var.g = xlfVar;
        dc0Var.h = egiVar;
        dc0Var.i = h0aVar3;
        return dc0Var;
    }

    @Override // ms2
    public final synchronized n59 h(z89 z89Var) {
        hvh.a(z89Var, "Null interface requested.");
        return (n59) ((HashMap) this.b).get(z89Var);
    }

    @Override // ms2
    public final Object i(z89 z89Var) {
        n59 h = h(z89Var);
        if (h == null) {
            return null;
        }
        return h.get();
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
        c(hashMap, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // xmb
    public final void l0(byte[] bArr, int i, int i2, wmb wmbVar, nv2 nv2Var) {
        m63 m63Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        SparseArray sparseArray2;
        int i6;
        zv3 zv3Var;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int[] iArr2;
        SparseArray sparseArray3;
        int i10;
        Paint paint2;
        int i11;
        zv3 zv3Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        ts2 ts2Var = this;
        of1 of1Var = new of1(i + i2, bArr);
        of1Var.l(i);
        Paint paint3 = (Paint) ts2Var.b;
        Canvas canvas = (Canvas) ts2Var.c;
        bw3 bw3Var = (bw3) ts2Var.f;
        SparseArray sparseArray4 = bw3Var.f;
        SparseArray sparseArray5 = bw3Var.g;
        int i16 = bw3Var.b;
        SparseArray sparseArray6 = bw3Var.c;
        SparseArray sparseArray7 = bw3Var.d;
        SparseArray sparseArray8 = bw3Var.e;
        int i17 = bw3Var.a;
        while (of1Var.b() >= 48 && of1Var.f(8) == 15) {
            int f = of1Var.f(8);
            int f2 = of1Var.f(16);
            int f3 = of1Var.f(16);
            int d = of1Var.d() + f3;
            if ((f3 << 3) > of1Var.b()) {
                cdg.g("DvbParser", "Data field length exceeds limit");
                of1Var.n(of1Var.b());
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
                            pl0 pl0Var = bw3Var.i;
                            int i18 = 8;
                            of1Var.f(8);
                            int f4 = of1Var.f(4);
                            int f5 = of1Var.f(2);
                            of1Var.n(2);
                            int i19 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i19 > 0) {
                                int f6 = of1Var.f(i18);
                                of1Var.n(i18);
                                sparseArray9.put(f6, new yv3(of1Var.f(16), of1Var.f(16)));
                                i17 = i17;
                                i19 -= 6;
                                i18 = 8;
                            }
                            i11 = i17;
                            pl0 pl0Var2 = new pl0(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                bw3Var.i = pl0Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (pl0Var != null && pl0Var.b != f4) {
                                bw3Var.i = pl0Var2;
                                break;
                            }
                        }
                        i11 = i17;
                        break;
                    case 17:
                        pl0 pl0Var3 = bw3Var.i;
                        if (f2 == i17 && pl0Var3 != null) {
                            int f7 = of1Var.f(8);
                            of1Var.n(4);
                            boolean e = of1Var.e();
                            of1Var.n(3);
                            int f8 = of1Var.f(16);
                            int f9 = of1Var.f(16);
                            of1Var.f(3);
                            int f10 = of1Var.f(3);
                            int i20 = 2;
                            of1Var.n(2);
                            int f11 = of1Var.f(8);
                            int f12 = of1Var.f(8);
                            int f13 = of1Var.f(4);
                            int f14 = of1Var.f(2);
                            of1Var.n(2);
                            int i21 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i21 > 0) {
                                int i22 = i16;
                                int i23 = i21;
                                int f15 = of1Var.f(16);
                                int f16 = of1Var.f(i20);
                                of1Var.f(i20);
                                Paint paint4 = paint3;
                                int f17 = of1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                of1Var.n(4);
                                int f18 = of1Var.f(12);
                                int i24 = i23 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    of1Var.f(8);
                                    of1Var.f(8);
                                    i24 = i23 - 8;
                                }
                                sparseArray10.put(f15, new aw3(f17, f18));
                                i21 = i24;
                                i16 = i22;
                                paint3 = paint4;
                                sparseArray5 = sparseArray11;
                                i20 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i10 = i16;
                            paint2 = paint3;
                            zv3 zv3Var3 = new zv3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (pl0Var3.c == 0 && (zv3Var2 = (zv3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = zv3Var2.j;
                                for (int i25 = 0; i25 < sparseArray12.size(); i25++) {
                                    zv3Var3.j.put(sparseArray12.keyAt(i25), (aw3) sparseArray12.valueAt(i25));
                                }
                            }
                            sparseArray6.put(zv3Var3.a, zv3Var3);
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
                            vv3 n2 = n(of1Var, f3);
                            sparseArray7.put(n2.a, n2);
                        } else if (f2 == i16) {
                            vv3 n3 = n(of1Var, f3);
                            sparseArray4.put(n3.a, n3);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 19:
                        if (f2 == i17) {
                            xv3 o = o(of1Var);
                            sparseArray8.put(o.a, o);
                        } else if (f2 == i16) {
                            xv3 o2 = o(of1Var);
                            sparseArray5.put(o2.a, o2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 20:
                        if (f2 == i17) {
                            of1Var.n(4);
                            boolean e2 = of1Var.e();
                            of1Var.n(3);
                            int f19 = of1Var.f(16);
                            int f20 = of1Var.f(16);
                            if (e2) {
                                int f21 = of1Var.f(16);
                                int f22 = of1Var.f(16);
                                int f23 = of1Var.f(16);
                                i12 = f22;
                                i13 = of1Var.f(16);
                                i15 = f23;
                                i14 = f21;
                            } else {
                                i12 = f19;
                                i13 = f20;
                                i14 = 0;
                                i15 = 0;
                            }
                            bw3Var.h = new wv3(f19, f20, i14, i12, i15, i13);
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
                of1Var.o(d - of1Var.d());
            }
            i17 = i11;
            i16 = i10;
            paint3 = paint2;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint5 = paint3;
        pl0 pl0Var4 = bw3Var.i;
        if (pl0Var4 == null) {
            xr4 xr4Var = dv5.b;
            m63Var = new m63(-9223372036854775807L, -9223372036854775807L, oh9.e);
        } else {
            wv3 wv3Var = bw3Var.h;
            if (wv3Var == null) {
                wv3Var = (wv3) ts2Var.d;
            }
            int i26 = wv3Var.b;
            int i27 = wv3Var.a;
            Bitmap bitmap = (Bitmap) ts2Var.h;
            if (bitmap == null || i27 + 1 != bitmap.getWidth() || i26 + 1 != ((Bitmap) ts2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i27 + 1, i26 + 1, Bitmap.Config.ARGB_8888);
                ts2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) pl0Var4.d;
            int i28 = 0;
            while (i28 < sparseArray14.size()) {
                canvas.save();
                yv3 yv3Var = (yv3) sparseArray14.valueAt(i28);
                zv3 zv3Var4 = (zv3) sparseArray6.get(sparseArray14.keyAt(i28));
                int i29 = yv3Var.a + wv3Var.c;
                int i30 = yv3Var.b + wv3Var.e;
                int i31 = zv3Var4.c;
                int i32 = zv3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i33 = zv3Var4.d;
                int i34 = i26;
                int i35 = i29 + i31;
                int i36 = i27;
                SparseArray sparseArray16 = sparseArray6;
                int i37 = i30 + i33;
                int i38 = i28;
                canvas.clipRect(i29, i30, Math.min(i35, wv3Var.d), Math.min(i37, wv3Var.f));
                vv3 vv3Var = (vv3) sparseArray7.get(i32);
                if (vv3Var == null && (vv3Var = (vv3) sparseArray4.get(i32)) == null) {
                    vv3Var = (vv3) ts2Var.e;
                }
                int[] iArr3 = vv3Var.b;
                int[] iArr4 = vv3Var.c;
                int[] iArr5 = vv3Var.d;
                wv3 wv3Var2 = wv3Var;
                SparseArray sparseArray17 = zv3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i39 = 0;
                while (i39 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i39);
                    SparseArray sparseArray19 = sparseArray17;
                    aw3 aw3Var = (aw3) sparseArray17.valueAt(i39);
                    xv3 xv3Var = (xv3) sparseArray8.get(keyAt);
                    int i40 = i39;
                    SparseArray sparseArray20 = sparseArray13;
                    if (xv3Var == null) {
                        xv3Var = (xv3) sparseArray20.get(keyAt);
                    }
                    xv3 xv3Var2 = xv3Var;
                    if (xv3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        Paint paint6 = xv3Var2.b ? null : (Paint) ts2Var.a;
                        zv3 zv3Var5 = zv3Var4;
                        int i41 = zv3Var5.e;
                        int i42 = aw3Var.a + i29;
                        int i43 = aw3Var.b + i30;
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
                        zv3Var = zv3Var5;
                        iArr = iArr4;
                        i5 = i33;
                        i6 = i9;
                        m(xv3Var2.c, iArr2, i41, i42, i43, paint6, canvas);
                        m(xv3Var2.d, iArr2, i41, i42, i43 + 1, paint6, canvas);
                    } else {
                        i5 = i33;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i6 = i30;
                        zv3Var = zv3Var4;
                        i7 = i29;
                        i8 = i31;
                        iArr = iArr4;
                    }
                    ts2Var = this;
                    i29 = i7;
                    i30 = i6;
                    zv3Var4 = zv3Var;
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
                zv3 zv3Var6 = zv3Var4;
                int i46 = i29;
                int i47 = i31;
                int[] iArr6 = iArr4;
                if (zv3Var6.b) {
                    int i48 = zv3Var6.e;
                    int i49 = i48 == 3 ? iArr5[zv3Var6.g] : i48 == 2 ? iArr6[zv3Var6.h] : iArr3[zv3Var6.i];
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
                arrayList.add(new j63(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, TLObject.FLAG_31, -3.4028235E38f, i47 / f24, i44 / f27, false, -16777216, TLObject.FLAG_31, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                ts2Var = this;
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
                wv3Var = wv3Var2;
            }
            m63Var = new m63(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        nv2Var.accept(m63Var);
    }

    public final void p() {
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (bs2 bs2Var : ((HashMap) this.a).keySet()) {
            for (bi3 bi3Var : bs2Var.c) {
                boolean z = bi3Var.b == 2;
                z89 z89Var = bi3Var.a;
                if (z && !hashMap2.containsKey(z89Var)) {
                    Set set = Collections.EMPTY_SET;
                    f96 f96Var = new f96();
                    f96Var.b = null;
                    f96Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    f96Var.a.addAll(set);
                    hashMap2.put(z89Var, f96Var);
                } else if (hashMap.containsKey(z89Var)) {
                    continue;
                } else {
                    byte b = bi3Var.b;
                    if (b == 1) {
                        throw new ci3("Unsatisfied dependency for component " + bs2Var + ": " + z89Var);
                    }
                    if (b != 2) {
                        hashMap.put(z89Var, new v28(v28.c, v28.d));
                    }
                }
            }
        }
    }

    @Override // xmb
    public final /* synthetic */ nmb q(int i, int i2, byte[] bArr) {
        return emb.e(this, bArr, i2);
    }

    public final ArrayList r(ArrayList arrayList) {
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bs2 bs2Var = (bs2) obj;
            if (!bs2Var.e) {
                n59 n59Var = (n59) ((HashMap) this.a).get(bs2Var);
                for (z89 z89Var : bs2Var.b) {
                    if (hashMap.containsKey(z89Var)) {
                        arrayList2.add(new zb2((v28) ((n59) hashMap.get(z89Var)), n59Var, (byte) 23));
                    } else {
                        hashMap.put(z89Var, n59Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    @Override // xmb
    public final int r0() {
        return 2;
    }

    @Override // xmb
    public final void reset() {
        bw3 bw3Var = (bw3) this.f;
        bw3Var.c.clear();
        bw3Var.d.clear();
        bw3Var.e.clear();
        bw3Var.f.clear();
        bw3Var.g.clear();
        bw3Var.h = null;
        bw3Var.i = null;
    }

    public final ArrayList s() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            bs2 bs2Var = (bs2) entry.getKey();
            if (bs2Var.e) {
                n59 n59Var = (n59) entry.getValue();
                for (z89 z89Var : bs2Var.b) {
                    if (!hashMap2.containsKey(z89Var)) {
                        hashMap2.put(z89Var, new HashSet());
                    }
                    ((Set) hashMap2.get(z89Var)).add(n59Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (hashMap.containsKey(entry2.getKey())) {
                f96 f96Var = (f96) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new zb2(f96Var, (n59) it.next(), (byte) 24));
                }
            } else {
                z89 z89Var2 = (z89) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                f96 f96Var2 = new f96();
                f96Var2.b = null;
                f96Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                f96Var2.a.addAll(set);
                hashMap.put(z89Var2, f96Var2);
            }
        }
        return arrayList;
    }

    public final void u(n4g n4gVar) {
        if (((y7g) this.a) != null) {
            n4gVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.b;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.b = linkedList;
        }
        linkedList.add(n4gVar);
        vrf vrfVar = (vrf) this.c;
        this.f = vrfVar;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.e;
        if (vrfVar == null || ((y7g) this.a) != null) {
            return;
        }
        try {
            synchronized (or6.class) {
                or6.a(context);
            }
            lyh a0 = h4i.a(context).a0(new oz7(context));
            if (a0 != null) {
                ((vrf) this.f).a(new y7g((u6a) this.d, a0));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((y7g) this.a).a((l85) obj);
                }
                arrayList.clear();
            }
        } catch (RemoteException e) {
            i1g.i(e);
        } catch (n85 unused) {
        }
    }

    public ts2(t9 t9Var, m59 m59Var, m59 m59Var2, wa7 wa7Var, m59 m59Var3, m59 m59Var4, m59 m59Var5) {
        this.a = t9Var;
        this.b = m59Var;
        this.c = m59Var2;
        this.d = wa7Var;
        this.e = m59Var3;
        this.f = m59Var4;
        this.h = m59Var5;
    }

    public ts2(u6a u6aVar, Context context) {
        this.c = new vrf((Object) this, (byte) 2);
        this.h = new ArrayList();
        this.d = u6aVar;
        this.e = context;
    }

    public ts2(List list) {
        z68 z68Var = new z68((byte[]) list.get(0));
        int H = z68Var.H();
        int H2 = z68Var.H();
        Paint paint = new Paint();
        this.a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.c = new Canvas();
        this.d = new wv3(719, 575, 0, 719, 0, 575);
        this.e = new vv3(0, new int[]{0, -1, -16777216, -8421505}, g(), j());
        this.f = new bw3(H, H2);
    }

    public ts2(Context context, wie wieVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(nm.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(nm.o());
        Drawable mutate = context.getDrawable(org.telegram.messenger.beta.R.drawable.play_mini_video).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(org.telegram.messenger.beta.R.drawable.filled_views).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(aje.u0(aje.ui, wieVar));
    }
}
