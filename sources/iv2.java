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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class iv2 implements bv2, uyb, je9 {
    public static final gv2 n = new gv2((byte) 0);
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
    public iv2(Executor executor, ArrayList arrayList, ArrayList arrayList2, fv2 fv2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        sb4 sb4Var = new sb4(executor);
        this.e = sb4Var;
        this.h = fv2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        Object[] objArr = 0;
        arrayList3.add(qu2.c(sb4Var, sb4.class, hyb.class, rf9.class));
        arrayList3.add(qu2.c(this, iv2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            qu2 qu2Var = (qu2) obj;
            if (qu2Var != null) {
                arrayList3.add(qu2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((ke9) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((fv2) this.h).d(componentRegistrar));
                        it.remove();
                    }
                } catch (s46 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((qu2) it2.next()).b.toArray();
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
                gpg.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                gpg.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                qu2 qu2Var2 = (qu2) obj4;
                ((HashMap) this.a).put(qu2Var2, new ff6(new hv2(this, qu2Var2, objArr == true ? 1 : 0)));
            }
            arrayList5.addAll(r(arrayList3));
            arrayList5.addAll(s());
            q();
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

    public static byte[] d(int i, int i2, xg1 xg1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) xg1Var.f(i2);
        }
        return bArr;
    }

    public static int[] i() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = k(e38.d4, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = i & 1;
                int i3 = e38.K1;
                int i4 = i2 != 0 ? 127 : 0;
                int i5 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i3 = 0;
                }
                iArr[i] = k(e38.d4, i4, i5, i3);
            }
        }
        return iArr;
    }

    public static int[] j() {
        int i;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            int i3 = e38.d4;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = k(63, i4, i5, i3);
            } else {
                int i6 = i2 & 136;
                int i7 = e38.z2;
                if (i6 == 0) {
                    int i8 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i9 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = k(e38.d4, i8, i9, i + i7);
                } else if (i6 == 8) {
                    int i10 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i11 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = k(e38.K1, i10, i11, i + i7);
                } else if (i6 == 128) {
                    iArr[i2] = k(e38.d4, ((i2 & 1) != 0 ? 43 : 0) + e38.K1 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + e38.K1 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + e38.K1 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i6 == 136) {
                    iArr[i2] = k(e38.d4, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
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
        xg1 xg1Var = new xg1(bArr.length, bArr);
        int i13 = i2;
        int i14 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (xg1Var.b() != 0) {
            int i15 = 8;
            int f4 = xg1Var.f(8);
            if (f4 != 240) {
                int i16 = 3;
                int i17 = 2;
                int i18 = 4;
                switch (f4) {
                    case 16:
                        byte[] bArr6 = i == 3 ? bArr3 == null ? s : bArr3 : i == 2 ? bArr5 == null ? r : bArr5 : null;
                        boolean z5 = false;
                        while (true) {
                            int f5 = xg1Var.f(2);
                            if (f5 != 0) {
                                z = z5;
                                i4 = f5;
                                i5 = 1;
                            } else {
                                if (xg1Var.e()) {
                                    f = xg1Var.f(3) + 3;
                                    z = z5;
                                    i4 = xg1Var.f(2);
                                } else {
                                    if (xg1Var.e()) {
                                        z = z5;
                                        i5 = 1;
                                    } else {
                                        int f6 = xg1Var.f(2);
                                        if (f6 == 0) {
                                            z = true;
                                        } else if (f6 == 1) {
                                            z = z5;
                                            i5 = 2;
                                        } else if (f6 == 2) {
                                            i5 = xg1Var.f(4) + 12;
                                            i4 = xg1Var.f(2);
                                            z = z5;
                                        } else if (f6 != 3) {
                                            z = z5;
                                        } else {
                                            f = xg1Var.f(8) + 29;
                                            i4 = xg1Var.f(2);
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
                                xg1Var.c();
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
                            int f7 = xg1Var.f(i18);
                            if (f7 != 0) {
                                z2 = z6;
                                i8 = f7;
                                i7 = 1;
                            } else if (xg1Var.e()) {
                                if (xg1Var.e()) {
                                    int f8 = xg1Var.f(i17);
                                    if (f8 == 0) {
                                        z2 = z6;
                                        i7 = 1;
                                    } else if (f8 != 1) {
                                        if (f8 == i17) {
                                            i7 = xg1Var.f(i18) + 9;
                                            f2 = xg1Var.f(i18);
                                        } else if (f8 != i16) {
                                            z2 = z6;
                                            i7 = 0;
                                        } else {
                                            i7 = xg1Var.f(i15) + 25;
                                            f2 = xg1Var.f(i18);
                                        }
                                        i8 = f2;
                                    } else {
                                        z2 = z6;
                                        i7 = i17;
                                    }
                                    i8 = 0;
                                } else {
                                    i7 = xg1Var.f(i17) + 4;
                                    i8 = xg1Var.f(i18);
                                }
                                z2 = z6;
                            } else {
                                int f9 = xg1Var.f(i16);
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
                                xg1Var.c();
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
                            int f10 = xg1Var.f(8);
                            if (f10 != 0) {
                                z4 = z3;
                                f3 = 1;
                            } else if (xg1Var.e()) {
                                z4 = z3;
                                f3 = xg1Var.f(7);
                                f10 = xg1Var.f(8);
                            } else {
                                int f11 = xg1Var.f(7);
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
                                bArr5 = d(4, 4, xg1Var);
                                break;
                            case 33:
                                bArr3 = d(4, 8, xg1Var);
                                break;
                            case 34:
                                bArr4 = d(16, 8, xg1Var);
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

    public static wy3 n(xg1 xg1Var, int i) {
        int f;
        int i2;
        int f2;
        int i3;
        int i4;
        int i5 = 8;
        int f3 = xg1Var.f(8);
        xg1Var.n(8);
        int i6 = 2;
        int i7 = i - 2;
        int i8 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] i9 = i();
        int[] j = j();
        while (i7 > 0) {
            int f4 = xg1Var.f(i5);
            int f5 = xg1Var.f(i5);
            int[] iArr2 = (f5 & 128) != 0 ? iArr : (f5 & 64) != 0 ? i9 : j;
            if ((f5 & 1) != 0) {
                i3 = xg1Var.f(i5);
                i4 = xg1Var.f(i5);
                f = xg1Var.f(i5);
                f2 = xg1Var.f(i5);
                i2 = i7 - 6;
            } else {
                int f6 = xg1Var.f(6) << i6;
                int f7 = xg1Var.f(4) << 4;
                f = xg1Var.f(4) << 4;
                i2 = i7 - 4;
                f2 = xg1Var.f(i6) << 6;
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
            iArr2[f4] = k((byte) (255 - (f2 & e38.d4)), ghe.j((int) ((1.402d * d2) + d), 0, e38.d4), ghe.j((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, e38.d4), ghe.j((int) ((d3 * 1.772d) + d), 0, e38.d4));
            i7 = i2;
            i8 = 0;
            f3 = f3;
            j = j;
            i5 = 8;
            i6 = 2;
        }
        return new wy3(f3, iArr, i9, j);
    }

    public static yy3 o(xg1 xg1Var) {
        byte[] bArr;
        int f = xg1Var.f(16);
        xg1Var.n(4);
        int f2 = xg1Var.f(2);
        boolean e = xg1Var.e();
        xg1Var.n(1);
        byte[] bArr2 = ghe.b;
        if (f2 == 1) {
            xg1Var.n(xg1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = xg1Var.f(16);
            int f4 = xg1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                xg1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                xg1Var.i(f4, bArr);
                return new yy3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new yy3(f, e, bArr2, bArr);
    }

    public static void t(FrameLayout frameLayout) {
        wb5 wb5Var = wb5.e;
        Context context = frameLayout.getContext();
        int c = wb5Var.c(context, xb5.a);
        String b = pef.b(context, c);
        String c2 = pef.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = wb5Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new ni3(context, a));
        }
    }

    @Override // bv2
    public final Object a(Class cls) {
        return g(yh9.a(cls));
    }

    @Override // bv2
    public final Set b(yh9 yh9Var) {
        ke9 ke9Var;
        synchronized (this) {
            ke9Var = (hf6) ((HashMap) this.c).get(yh9Var);
            if (ke9Var == null) {
                ke9Var = n;
            }
        }
        return (Set) ke9Var.get();
    }

    @Override // bv2
    public final ke9 c(Class cls) {
        return f(yh9.a(cls));
    }

    @Override // bv2
    public final ma8 e(yh9 yh9Var) {
        ke9 f = f(yh9Var);
        return f == null ? new ma8(ma8.c, ma8.d) : f instanceof ma8 ? (ma8) f : new ma8(null, f);
    }

    @Override // bv2
    public final synchronized ke9 f(yh9 yh9Var) {
        k4h.a(yh9Var, "Null interface requested.");
        return (ke9) ((HashMap) this.b).get(yh9Var);
    }

    @Override // bv2
    public final Object g(yh9 yh9Var) {
        ke9 f = f(yh9Var);
        if (f == null) {
            return null;
        }
        return f.get();
    }

    @Override // je9
    public final Object get() {
        Context context = (Context) ((v9) this.a).a;
        nt7 nt7Var = (nt7) ((je9) this.b).get();
        w9a w9aVar = (w9a) ((je9) this.c).get();
        t63 t63Var = (t63) ((sh8) this.d).get();
        Executor executor = (Executor) ((je9) this.e).get();
        w9a w9aVar2 = (w9a) ((je9) this.f).get();
        kve kveVar = new kve();
        bbh bbhVar = new bbh((byte) 29);
        w9a w9aVar3 = (w9a) ((je9) this.h).get();
        tc0 tc0Var = new tc0();
        tc0Var.a = context;
        tc0Var.b = nt7Var;
        tc0Var.c = w9aVar;
        tc0Var.d = t63Var;
        tc0Var.e = executor;
        tc0Var.f = w9aVar2;
        tc0Var.g = kveVar;
        tc0Var.h = bbhVar;
        tc0Var.i = w9aVar3;
        return tc0Var;
    }

    public final void h(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            qu2 qu2Var = (qu2) entry.getKey();
            ke9 ke9Var = (ke9) entry.getValue();
            byte b = qu2Var.d;
            if (b == 1 || (b == 2 && z)) {
                ke9Var.get();
            }
        }
        sb4 sb4Var = (sb4) this.e;
        synchronized (sb4Var) {
            arrayDeque = sb4Var.b;
            if (arrayDeque != null) {
                sb4Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw qz6.k(it);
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

    @Override // uyb
    public final /* synthetic */ jyb p(int i, int i2, byte[] bArr) {
        return ayb.d(this, bArr, i2);
    }

    public final void q() {
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (qu2 qu2Var : ((HashMap) this.a).keySet()) {
            for (xk3 xk3Var : qu2Var.c) {
                boolean z = xk3Var.b == 2;
                yh9 yh9Var = xk3Var.a;
                if (z && !hashMap2.containsKey(yh9Var)) {
                    Set set = Collections.EMPTY_SET;
                    hf6 hf6Var = new hf6();
                    hf6Var.b = null;
                    hf6Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    hf6Var.a.addAll(set);
                    hashMap2.put(yh9Var, hf6Var);
                } else if (hashMap.containsKey(yh9Var)) {
                    continue;
                } else {
                    byte b = xk3Var.b;
                    if (b == 1) {
                        throw new yk3("Unsatisfied dependency for component " + qu2Var + ": " + yh9Var);
                    }
                    if (b != 2) {
                        hashMap.put(yh9Var, new ma8(ma8.c, ma8.d));
                    }
                }
            }
        }
    }

    public final ArrayList r(ArrayList arrayList) {
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qu2 qu2Var = (qu2) obj;
            if (!qu2Var.e) {
                ke9 ke9Var = (ke9) ((HashMap) this.a).get(qu2Var);
                for (yh9 yh9Var : qu2Var.b) {
                    if (hashMap.containsKey(yh9Var)) {
                        arrayList2.add(new ce2((ma8) ((ke9) hashMap.get(yh9Var)), ke9Var, (byte) 23));
                    } else {
                        hashMap.put(yh9Var, ke9Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    @Override // uyb
    public final void reset() {
        cz3 cz3Var = (cz3) this.f;
        cz3Var.c.clear();
        cz3Var.d.clear();
        cz3Var.e.clear();
        cz3Var.f.clear();
        cz3Var.g.clear();
        cz3Var.h = null;
        cz3Var.i = null;
    }

    public final ArrayList s() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            qu2 qu2Var = (qu2) entry.getKey();
            if (qu2Var.e) {
                ke9 ke9Var = (ke9) entry.getValue();
                for (yh9 yh9Var : qu2Var.b) {
                    if (!hashMap2.containsKey(yh9Var)) {
                        hashMap2.put(yh9Var, new HashSet());
                    }
                    ((Set) hashMap2.get(yh9Var)).add(ke9Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (hashMap.containsKey(entry2.getKey())) {
                hf6 hf6Var = (hf6) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new ce2(hf6Var, (ke9) it.next(), (byte) 24));
                }
            } else {
                yh9 yh9Var2 = (yh9) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                hf6 hf6Var2 = new hf6();
                hf6Var2.b = null;
                hf6Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                hf6Var2.a.addAll(set);
                hashMap.put(yh9Var2, hf6Var2);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // uyb
    public final void u(byte[] bArr, int i, int i2, tyb tybVar, fy2 fy2Var) {
        i93 i93Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        SparseArray sparseArray2;
        int i6;
        az3 az3Var;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int[] iArr2;
        SparseArray sparseArray3;
        int i10;
        Paint paint2;
        int i11;
        az3 az3Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        iv2 iv2Var = this;
        xg1 xg1Var = new xg1(i + i2, bArr);
        xg1Var.l(i);
        Paint paint3 = (Paint) iv2Var.b;
        Canvas canvas = (Canvas) iv2Var.c;
        cz3 cz3Var = (cz3) iv2Var.f;
        SparseArray sparseArray4 = cz3Var.f;
        SparseArray sparseArray5 = cz3Var.g;
        int i16 = cz3Var.b;
        SparseArray sparseArray6 = cz3Var.c;
        SparseArray sparseArray7 = cz3Var.d;
        SparseArray sparseArray8 = cz3Var.e;
        int i17 = cz3Var.a;
        while (xg1Var.b() >= 48 && xg1Var.f(8) == 15) {
            int f = xg1Var.f(8);
            int f2 = xg1Var.f(16);
            int f3 = xg1Var.f(16);
            int d = xg1Var.d() + f3;
            if ((f3 << 3) > xg1Var.b()) {
                rmf.g("DvbParser", "Data field length exceeds limit");
                xg1Var.n(xg1Var.b());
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
                            n11 n11Var = cz3Var.i;
                            int i18 = 8;
                            xg1Var.f(8);
                            int f4 = xg1Var.f(4);
                            int f5 = xg1Var.f(2);
                            xg1Var.n(2);
                            int i19 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i19 > 0) {
                                int f6 = xg1Var.f(i18);
                                xg1Var.n(i18);
                                sparseArray9.put(f6, new zy3(xg1Var.f(16), xg1Var.f(16)));
                                i17 = i17;
                                i19 -= 6;
                                i18 = 8;
                            }
                            i11 = i17;
                            n11 n11Var2 = new n11(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                cz3Var.i = n11Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (n11Var != null && n11Var.b != f4) {
                                cz3Var.i = n11Var2;
                                break;
                            }
                        }
                        i11 = i17;
                        break;
                    case 17:
                        n11 n11Var3 = cz3Var.i;
                        if (f2 == i17 && n11Var3 != null) {
                            int f7 = xg1Var.f(8);
                            xg1Var.n(4);
                            boolean e = xg1Var.e();
                            xg1Var.n(3);
                            int f8 = xg1Var.f(16);
                            int f9 = xg1Var.f(16);
                            xg1Var.f(3);
                            int f10 = xg1Var.f(3);
                            int i20 = 2;
                            xg1Var.n(2);
                            int f11 = xg1Var.f(8);
                            int f12 = xg1Var.f(8);
                            int f13 = xg1Var.f(4);
                            int f14 = xg1Var.f(2);
                            xg1Var.n(2);
                            int i21 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i21 > 0) {
                                int i22 = i16;
                                int i23 = i21;
                                int f15 = xg1Var.f(16);
                                int f16 = xg1Var.f(i20);
                                xg1Var.f(i20);
                                Paint paint4 = paint3;
                                int f17 = xg1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                xg1Var.n(4);
                                int f18 = xg1Var.f(12);
                                int i24 = i23 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    xg1Var.f(8);
                                    xg1Var.f(8);
                                    i24 = i23 - 8;
                                }
                                sparseArray10.put(f15, new bz3(f17, f18));
                                i21 = i24;
                                i16 = i22;
                                paint3 = paint4;
                                sparseArray5 = sparseArray11;
                                i20 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i10 = i16;
                            paint2 = paint3;
                            az3 az3Var3 = new az3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (n11Var3.c == 0 && (az3Var2 = (az3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = az3Var2.j;
                                for (int i25 = 0; i25 < sparseArray12.size(); i25++) {
                                    az3Var3.j.put(sparseArray12.keyAt(i25), (bz3) sparseArray12.valueAt(i25));
                                }
                            }
                            sparseArray6.put(az3Var3.a, az3Var3);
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
                            wy3 n2 = n(xg1Var, f3);
                            sparseArray7.put(n2.a, n2);
                        } else if (f2 == i16) {
                            wy3 n3 = n(xg1Var, f3);
                            sparseArray4.put(n3.a, n3);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 19:
                        if (f2 == i17) {
                            yy3 o = o(xg1Var);
                            sparseArray8.put(o.a, o);
                        } else if (f2 == i16) {
                            yy3 o2 = o(xg1Var);
                            sparseArray5.put(o2.a, o2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 20:
                        if (f2 == i17) {
                            xg1Var.n(4);
                            boolean e2 = xg1Var.e();
                            xg1Var.n(3);
                            int f19 = xg1Var.f(16);
                            int f20 = xg1Var.f(16);
                            if (e2) {
                                int f21 = xg1Var.f(16);
                                int f22 = xg1Var.f(16);
                                int f23 = xg1Var.f(16);
                                i12 = f22;
                                i13 = xg1Var.f(16);
                                i15 = f23;
                                i14 = f21;
                            } else {
                                i12 = f19;
                                i13 = f20;
                                i14 = 0;
                                i15 = 0;
                            }
                            cz3Var.h = new xy3(f19, f20, i14, i12, i15, i13);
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
                xg1Var.o(d - xg1Var.d());
            }
            i17 = i11;
            i16 = i10;
            paint3 = paint2;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint5 = paint3;
        n11 n11Var4 = cz3Var.i;
        if (n11Var4 == null) {
            vv4 vv4Var = t06.b;
            i93Var = new i93(-9223372036854775807L, -9223372036854775807L, tq9.e);
        } else {
            xy3 xy3Var = cz3Var.h;
            if (xy3Var == null) {
                xy3Var = (xy3) iv2Var.d;
            }
            int i26 = xy3Var.b;
            int i27 = xy3Var.a;
            Bitmap bitmap = (Bitmap) iv2Var.h;
            if (bitmap == null || i27 + 1 != bitmap.getWidth() || i26 + 1 != ((Bitmap) iv2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i27 + 1, i26 + 1, Bitmap.Config.ARGB_8888);
                iv2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) n11Var4.d;
            int i28 = 0;
            while (i28 < sparseArray14.size()) {
                canvas.save();
                zy3 zy3Var = (zy3) sparseArray14.valueAt(i28);
                az3 az3Var4 = (az3) sparseArray6.get(sparseArray14.keyAt(i28));
                int i29 = zy3Var.a + xy3Var.c;
                int i30 = zy3Var.b + xy3Var.e;
                int i31 = az3Var4.c;
                int i32 = az3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i33 = az3Var4.d;
                int i34 = i26;
                int i35 = i29 + i31;
                int i36 = i27;
                SparseArray sparseArray16 = sparseArray6;
                int i37 = i30 + i33;
                int i38 = i28;
                canvas.clipRect(i29, i30, Math.min(i35, xy3Var.d), Math.min(i37, xy3Var.f));
                wy3 wy3Var = (wy3) sparseArray7.get(i32);
                if (wy3Var == null && (wy3Var = (wy3) sparseArray4.get(i32)) == null) {
                    wy3Var = (wy3) iv2Var.e;
                }
                int[] iArr3 = wy3Var.b;
                int[] iArr4 = wy3Var.c;
                int[] iArr5 = wy3Var.d;
                xy3 xy3Var2 = xy3Var;
                SparseArray sparseArray17 = az3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i39 = 0;
                while (i39 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i39);
                    SparseArray sparseArray19 = sparseArray17;
                    bz3 bz3Var = (bz3) sparseArray17.valueAt(i39);
                    yy3 yy3Var = (yy3) sparseArray8.get(keyAt);
                    int i40 = i39;
                    SparseArray sparseArray20 = sparseArray13;
                    if (yy3Var == null) {
                        yy3Var = (yy3) sparseArray20.get(keyAt);
                    }
                    yy3 yy3Var2 = yy3Var;
                    if (yy3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        Paint paint6 = yy3Var2.b ? null : (Paint) iv2Var.a;
                        az3 az3Var5 = az3Var4;
                        int i41 = az3Var5.e;
                        int i42 = bz3Var.a + i29;
                        int i43 = bz3Var.b + i30;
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
                        az3Var = az3Var5;
                        iArr = iArr4;
                        i5 = i33;
                        i6 = i9;
                        m(yy3Var2.c, iArr2, i41, i42, i43, paint6, canvas);
                        m(yy3Var2.d, iArr2, i41, i42, i43 + 1, paint6, canvas);
                    } else {
                        i5 = i33;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i6 = i30;
                        az3Var = az3Var4;
                        i7 = i29;
                        i8 = i31;
                        iArr = iArr4;
                    }
                    iv2Var = this;
                    i29 = i7;
                    i30 = i6;
                    az3Var4 = az3Var;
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
                az3 az3Var6 = az3Var4;
                int i46 = i29;
                int i47 = i31;
                int[] iArr6 = iArr4;
                if (az3Var6.b) {
                    int i48 = az3Var6.e;
                    int i49 = i48 == 3 ? iArr5[az3Var6.g] : i48 == 2 ? iArr6[az3Var6.h] : iArr3[az3Var6.i];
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
                arrayList.add(new f93(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, TLObject.FLAG_31, -3.4028235E38f, i47 / f24, i44 / f27, false, -16777216, TLObject.FLAG_31, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                iv2Var = this;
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
                xy3Var = xy3Var2;
            }
            i93Var = new i93(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        fy2Var.accept(i93Var);
    }

    public final void v(def defVar) {
        if (((sh8) this.a) != null) {
            defVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.b;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.b = linkedList;
        }
        linkedList.add(defVar);
        g9a g9aVar = (g9a) this.c;
        this.f = g9aVar;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.e;
        if (g9aVar == null || ((sh8) this.a) != null) {
            return;
        }
        try {
            synchronized (my6.class) {
                my6.a(context);
            }
            e8h a0 = pdh.a(context).a0(new v68(context));
            if (a0 != null) {
                ((g9a) this.f).c(new sh8((pga) this.d, a0));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((sh8) this.a).O((oc5) obj);
                }
                arrayList.clear();
            }
        } catch (RemoteException e) {
            yaf.j(e);
        } catch (qc5 unused) {
        }
    }

    @Override // uyb
    public final int w() {
        return 2;
    }

    public iv2(v9 v9Var, je9 je9Var, je9 je9Var2, sh8 sh8Var, je9 je9Var3, je9 je9Var4, je9 je9Var5) {
        this.a = v9Var;
        this.b = je9Var;
        this.c = je9Var2;
        this.d = sh8Var;
        this.e = je9Var3;
        this.f = je9Var4;
        this.h = je9Var5;
    }

    public iv2(pga pgaVar, Context context) {
        this.c = new g9a((Object) this, (byte) 17);
        this.h = new ArrayList();
        this.d = pgaVar;
        this.e = context;
    }

    public iv2(List list) {
        te8 te8Var = new te8((byte[]) list.get(0));
        int H = te8Var.H();
        int H2 = te8Var.H();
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
        this.d = new xy3(719, 575, 0, 719, 0, 575);
        this.e = new wy3(0, new int[]{0, -1, -16777216, -8421505}, i(), j());
        this.f = new cz3(H, H2);
    }

    public iv2(Context context, krd krdVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(an.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(an.o());
        Drawable mutate = context.getDrawable(org.telegram.messenger.beta.R.drawable.play_mini_video).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(org.telegram.messenger.beta.R.drawable.filled_views).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(ord.u0(ord.ui, krdVar));
    }
}
