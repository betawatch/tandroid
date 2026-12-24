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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class gt2 implements zs2, frb, w79 {
    public static final et2 n = new et2((byte) 0);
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
    public gt2(Executor executor, ArrayList arrayList, ArrayList arrayList2, dt2 dt2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        t74 t74Var = new t74(executor);
        this.e = t74Var;
        this.h = dt2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        Object[] objArr = 0;
        arrayList3.add(os2.c(t74Var, t74.class, tqb.class, e99.class));
        arrayList3.add(os2.c(this, gt2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            os2 os2Var = (os2) obj;
            if (os2Var != null) {
                arrayList3.add(os2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((x79) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((dt2) this.h).e(componentRegistrar));
                        it.remove();
                    }
                } catch (az5 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((os2) it2.next()).b.toArray();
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
                xue.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                xue.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                os2 os2Var2 = (os2) obj4;
                ((HashMap) this.a).put(os2Var2, new m96(new ft2(this, os2Var2, objArr == true ? 1 : 0)));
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
            e((HashMap) this.a, bool.booleanValue());
        }
    }

    public static byte[] a(int i, int i2, jf1 jf1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) jf1Var.f(i2);
        }
        return bArr;
    }

    public static int[] f() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = l(xw7.d4, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = i & 1;
                int i3 = xw7.K1;
                int i4 = i2 != 0 ? 127 : 0;
                int i5 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i3 = 0;
                }
                iArr[i] = l(xw7.d4, i4, i5, i3);
            }
        }
        return iArr;
    }

    public static int[] g() {
        int i;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            int i3 = xw7.d4;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = l(63, i4, i5, i3);
            } else {
                int i6 = i2 & 136;
                int i7 = xw7.z2;
                if (i6 == 0) {
                    int i8 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i9 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = l(xw7.d4, i8, i9, i + i7);
                } else if (i6 == 8) {
                    int i10 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i11 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = l(xw7.K1, i10, i11, i + i7);
                } else if (i6 == 128) {
                    iArr[i2] = l(xw7.d4, ((i2 & 1) != 0 ? 43 : 0) + xw7.K1 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + xw7.K1 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + xw7.K1 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i6 == 136) {
                    iArr[i2] = l(xw7.d4, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int l(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public static void p(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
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
        jf1 jf1Var = new jf1(bArr.length, bArr);
        int i13 = i2;
        int i14 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (jf1Var.b() != 0) {
            int i15 = 8;
            int f4 = jf1Var.f(8);
            if (f4 != 240) {
                int i16 = 3;
                int i17 = 2;
                int i18 = 4;
                switch (f4) {
                    case 16:
                        byte[] bArr6 = i == 3 ? bArr3 == null ? s : bArr3 : i == 2 ? bArr5 == null ? r : bArr5 : null;
                        boolean z5 = false;
                        while (true) {
                            int f5 = jf1Var.f(2);
                            if (f5 != 0) {
                                z = z5;
                                i4 = f5;
                                i5 = 1;
                            } else {
                                if (jf1Var.e()) {
                                    f = jf1Var.f(3) + 3;
                                    z = z5;
                                    i4 = jf1Var.f(2);
                                } else {
                                    if (jf1Var.e()) {
                                        z = z5;
                                        i5 = 1;
                                    } else {
                                        int f6 = jf1Var.f(2);
                                        if (f6 == 0) {
                                            z = true;
                                        } else if (f6 == 1) {
                                            z = z5;
                                            i5 = 2;
                                        } else if (f6 == 2) {
                                            i5 = jf1Var.f(4) + 12;
                                            i4 = jf1Var.f(2);
                                            z = z5;
                                        } else if (f6 != 3) {
                                            z = z5;
                                        } else {
                                            f = jf1Var.f(8) + 29;
                                            i4 = jf1Var.f(2);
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
                                jf1Var.c();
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
                            int f7 = jf1Var.f(i18);
                            if (f7 != 0) {
                                z2 = z6;
                                i8 = f7;
                                i7 = 1;
                            } else if (jf1Var.e()) {
                                if (jf1Var.e()) {
                                    int f8 = jf1Var.f(i17);
                                    if (f8 == 0) {
                                        z2 = z6;
                                        i7 = 1;
                                    } else if (f8 != 1) {
                                        if (f8 == i17) {
                                            i7 = jf1Var.f(i18) + 9;
                                            f2 = jf1Var.f(i18);
                                        } else if (f8 != i16) {
                                            z2 = z6;
                                            i7 = 0;
                                        } else {
                                            i7 = jf1Var.f(i15) + 25;
                                            f2 = jf1Var.f(i18);
                                        }
                                        i8 = f2;
                                    } else {
                                        z2 = z6;
                                        i7 = i17;
                                    }
                                    i8 = 0;
                                } else {
                                    i7 = jf1Var.f(i17) + 4;
                                    i8 = jf1Var.f(i18);
                                }
                                z2 = z6;
                            } else {
                                int f9 = jf1Var.f(i16);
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
                                jf1Var.c();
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
                            int f10 = jf1Var.f(8);
                            if (f10 != 0) {
                                z4 = z3;
                                f3 = 1;
                            } else if (jf1Var.e()) {
                                z4 = z3;
                                f3 = jf1Var.f(7);
                                f10 = jf1Var.f(8);
                            } else {
                                int f11 = jf1Var.f(7);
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
                                bArr5 = a(4, 4, jf1Var);
                                break;
                            case 33:
                                bArr3 = a(4, 8, jf1Var);
                                break;
                            case 34:
                                bArr4 = a(16, 8, jf1Var);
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

    public static iv3 q(jf1 jf1Var, int i) {
        int f;
        int i2;
        int f2;
        int i3;
        int i4;
        int i5 = 8;
        int f3 = jf1Var.f(8);
        jf1Var.n(8);
        int i6 = 2;
        int i7 = i - 2;
        int i8 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] f4 = f();
        int[] g = g();
        while (i7 > 0) {
            int f5 = jf1Var.f(i5);
            int f6 = jf1Var.f(i5);
            int[] iArr2 = (f6 & 128) != 0 ? iArr : (f6 & 64) != 0 ? f4 : g;
            if ((f6 & 1) != 0) {
                i3 = jf1Var.f(i5);
                i4 = jf1Var.f(i5);
                f = jf1Var.f(i5);
                f2 = jf1Var.f(i5);
                i2 = i7 - 6;
            } else {
                int f7 = jf1Var.f(6) << i6;
                int f8 = jf1Var.f(4) << 4;
                f = jf1Var.f(4) << 4;
                i2 = i7 - 4;
                f2 = jf1Var.f(i6) << 6;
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
            iArr2[f5] = l((byte) (255 - (f2 & xw7.d4)), spc.i((int) ((1.402d * d2) + d), 0, xw7.d4), spc.i((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, xw7.d4), spc.i((int) ((d3 * 1.772d) + d), 0, xw7.d4));
            i7 = i2;
            i8 = 0;
            f3 = f3;
            g = g;
            i5 = 8;
            i6 = 2;
        }
        return new iv3(f3, iArr, f4, g);
    }

    public static kv3 r(jf1 jf1Var) {
        byte[] bArr;
        int f = jf1Var.f(16);
        jf1Var.n(4);
        int f2 = jf1Var.f(2);
        boolean e = jf1Var.e();
        jf1Var.n(1);
        byte[] bArr2 = spc.b;
        if (f2 == 1) {
            jf1Var.n(jf1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = jf1Var.f(16);
            int f4 = jf1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                jf1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                jf1Var.i(f4, bArr);
                return new kv3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new kv3(f, e, bArr2, bArr);
    }

    public static void v(FrameLayout frameLayout) {
        o65 o65Var = o65.e;
        Context context = frameLayout.getContext();
        int c = o65Var.c(context, p65.a);
        String b = tld.b(context, c);
        String c2 = tld.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = o65Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new qf3(context, a));
        }
    }

    @Override // zs2
    public final Object b(Class cls) {
        return j(kb9.a(cls));
    }

    @Override // zs2
    public final Set c(kb9 kb9Var) {
        x79 x79Var;
        synchronized (this) {
            x79Var = (o96) ((HashMap) this.c).get(kb9Var);
            if (x79Var == null) {
                x79Var = n;
            }
        }
        return (Set) x79Var.get();
    }

    @Override // zs2
    public final x79 d(Class cls) {
        return i(kb9.a(cls));
    }

    public final void e(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            os2 os2Var = (os2) entry.getKey();
            x79 x79Var = (x79) entry.getValue();
            byte b = os2Var.d;
            if (b == 1 || (b == 2 && z)) {
                x79Var.get();
            }
        }
        t74 t74Var = (t74) this.e;
        synchronized (t74Var) {
            arrayDeque = t74Var.b;
            if (arrayDeque != null) {
                t74Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw j47.l(it);
            }
        }
    }

    @Override // w79
    public final Object get() {
        Context context = (Context) ((lx5) this.a).a;
        qn7 qn7Var = (qn7) ((w79) this.b).get();
        w2a w2aVar = (w2a) ((w79) this.c).get();
        ue3 ue3Var = (ue3) ((on9) this.d).get();
        Executor executor = (Executor) ((w79) this.e).get();
        w2a w2aVar2 = (w2a) ((w79) this.f).get();
        gpe gpeVar = new gpe();
        llf llfVar = new llf((byte) 28);
        w2a w2aVar3 = (w2a) ((w79) this.h).get();
        kb0 kb0Var = new kb0();
        kb0Var.a = context;
        kb0Var.b = qn7Var;
        kb0Var.c = w2aVar;
        kb0Var.d = ue3Var;
        kb0Var.e = executor;
        kb0Var.f = w2aVar2;
        kb0Var.g = gpeVar;
        kb0Var.h = llfVar;
        kb0Var.i = w2aVar3;
        return kb0Var;
    }

    @Override // zs2
    public final d48 h(kb9 kb9Var) {
        x79 i = i(kb9Var);
        return i == null ? new d48(d48.c, d48.d) : i instanceof d48 ? (d48) i : new d48(null, i);
    }

    @Override // zs2
    public final synchronized x79 i(kb9 kb9Var) {
        waf.a(kb9Var, "Null interface requested.");
        return (x79) ((HashMap) this.b).get(kb9Var);
    }

    @Override // zs2
    public final Object j(kb9 kb9Var) {
        x79 i = i(kb9Var);
        if (i == null) {
            return null;
        }
        return i.get();
    }

    @Override // frb
    public final /* synthetic */ vqb k(int i, int i2, byte[] bArr) {
        return nu9.c(this, bArr, i2);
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
        e(hashMap, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // frb
    public final void n(byte[] bArr, int i, int i2, erb erbVar, cw2 cw2Var) {
        f73 f73Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        SparseArray sparseArray2;
        int i6;
        mv3 mv3Var;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int[] iArr2;
        SparseArray sparseArray3;
        int i10;
        Paint paint2;
        int i11;
        mv3 mv3Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        gt2 gt2Var = this;
        jf1 jf1Var = new jf1(i + i2, bArr);
        jf1Var.l(i);
        Paint paint3 = (Paint) gt2Var.b;
        Canvas canvas = (Canvas) gt2Var.c;
        ov3 ov3Var = (ov3) gt2Var.f;
        SparseArray sparseArray4 = ov3Var.f;
        SparseArray sparseArray5 = ov3Var.g;
        int i16 = ov3Var.b;
        SparseArray sparseArray6 = ov3Var.c;
        SparseArray sparseArray7 = ov3Var.d;
        SparseArray sparseArray8 = ov3Var.e;
        int i17 = ov3Var.a;
        while (jf1Var.b() >= 48 && jf1Var.f(8) == 15) {
            int f = jf1Var.f(8);
            int f2 = jf1Var.f(16);
            int f3 = jf1Var.f(16);
            int d = jf1Var.d() + f3;
            if ((f3 << 3) > jf1Var.b()) {
                rtd.f("DvbParser", "Data field length exceeds limit");
                jf1Var.n(jf1Var.b());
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
                            b01 b01Var = ov3Var.i;
                            int i18 = 8;
                            jf1Var.f(8);
                            int f4 = jf1Var.f(4);
                            int f5 = jf1Var.f(2);
                            jf1Var.n(2);
                            int i19 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i19 > 0) {
                                int f6 = jf1Var.f(i18);
                                jf1Var.n(i18);
                                sparseArray9.put(f6, new lv3(jf1Var.f(16), jf1Var.f(16)));
                                i17 = i17;
                                i19 -= 6;
                                i18 = 8;
                            }
                            i11 = i17;
                            b01 b01Var2 = new b01(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                ov3Var.i = b01Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (b01Var != null && b01Var.b != f4) {
                                ov3Var.i = b01Var2;
                                break;
                            }
                        }
                        i11 = i17;
                        break;
                    case 17:
                        b01 b01Var3 = ov3Var.i;
                        if (f2 == i17 && b01Var3 != null) {
                            int f7 = jf1Var.f(8);
                            jf1Var.n(4);
                            boolean e = jf1Var.e();
                            jf1Var.n(3);
                            int f8 = jf1Var.f(16);
                            int f9 = jf1Var.f(16);
                            jf1Var.f(3);
                            int f10 = jf1Var.f(3);
                            int i20 = 2;
                            jf1Var.n(2);
                            int f11 = jf1Var.f(8);
                            int f12 = jf1Var.f(8);
                            int f13 = jf1Var.f(4);
                            int f14 = jf1Var.f(2);
                            jf1Var.n(2);
                            int i21 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i21 > 0) {
                                int i22 = i16;
                                int i23 = i21;
                                int f15 = jf1Var.f(16);
                                int f16 = jf1Var.f(i20);
                                jf1Var.f(i20);
                                Paint paint4 = paint3;
                                int f17 = jf1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                jf1Var.n(4);
                                int f18 = jf1Var.f(12);
                                int i24 = i23 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    jf1Var.f(8);
                                    jf1Var.f(8);
                                    i24 = i23 - 8;
                                }
                                sparseArray10.put(f15, new nv3(f17, f18));
                                i21 = i24;
                                i16 = i22;
                                paint3 = paint4;
                                sparseArray5 = sparseArray11;
                                i20 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i10 = i16;
                            paint2 = paint3;
                            mv3 mv3Var3 = new mv3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (b01Var3.c == 0 && (mv3Var2 = (mv3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = mv3Var2.j;
                                for (int i25 = 0; i25 < sparseArray12.size(); i25++) {
                                    mv3Var3.j.put(sparseArray12.keyAt(i25), (nv3) sparseArray12.valueAt(i25));
                                }
                            }
                            sparseArray6.put(mv3Var3.a, mv3Var3);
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
                            iv3 q = q(jf1Var, f3);
                            sparseArray7.put(q.a, q);
                        } else if (f2 == i16) {
                            iv3 q2 = q(jf1Var, f3);
                            sparseArray4.put(q2.a, q2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 19:
                        if (f2 == i17) {
                            kv3 r2 = r(jf1Var);
                            sparseArray8.put(r2.a, r2);
                        } else if (f2 == i16) {
                            kv3 r3 = r(jf1Var);
                            sparseArray5.put(r3.a, r3);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 20:
                        if (f2 == i17) {
                            jf1Var.n(4);
                            boolean e2 = jf1Var.e();
                            jf1Var.n(3);
                            int f19 = jf1Var.f(16);
                            int f20 = jf1Var.f(16);
                            if (e2) {
                                int f21 = jf1Var.f(16);
                                int f22 = jf1Var.f(16);
                                int f23 = jf1Var.f(16);
                                i12 = f22;
                                i13 = jf1Var.f(16);
                                i15 = f23;
                                i14 = f21;
                            } else {
                                i12 = f19;
                                i13 = f20;
                                i14 = 0;
                                i15 = 0;
                            }
                            ov3Var.h = new jv3(f19, f20, i14, i12, i15, i13);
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
                jf1Var.o(d - jf1Var.d());
            }
            i17 = i11;
            i16 = i10;
            paint3 = paint2;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint5 = paint3;
        b01 b01Var4 = ov3Var.i;
        if (b01Var4 == null) {
            jv5 jv5Var = lv5.b;
            f73Var = new f73(-9223372036854775807L, -9223372036854775807L, gk9.e);
        } else {
            jv3 jv3Var = ov3Var.h;
            if (jv3Var == null) {
                jv3Var = (jv3) gt2Var.d;
            }
            int i26 = jv3Var.b;
            int i27 = jv3Var.a;
            Bitmap bitmap = (Bitmap) gt2Var.h;
            if (bitmap == null || i27 + 1 != bitmap.getWidth() || i26 + 1 != ((Bitmap) gt2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i27 + 1, i26 + 1, Bitmap.Config.ARGB_8888);
                gt2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) b01Var4.d;
            int i28 = 0;
            while (i28 < sparseArray14.size()) {
                canvas.save();
                lv3 lv3Var = (lv3) sparseArray14.valueAt(i28);
                mv3 mv3Var4 = (mv3) sparseArray6.get(sparseArray14.keyAt(i28));
                int i29 = lv3Var.a + jv3Var.c;
                int i30 = lv3Var.b + jv3Var.e;
                int i31 = mv3Var4.c;
                int i32 = mv3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i33 = mv3Var4.d;
                int i34 = i26;
                int i35 = i29 + i31;
                int i36 = i27;
                SparseArray sparseArray16 = sparseArray6;
                int i37 = i30 + i33;
                int i38 = i28;
                canvas.clipRect(i29, i30, Math.min(i35, jv3Var.d), Math.min(i37, jv3Var.f));
                iv3 iv3Var = (iv3) sparseArray7.get(i32);
                if (iv3Var == null && (iv3Var = (iv3) sparseArray4.get(i32)) == null) {
                    iv3Var = (iv3) gt2Var.e;
                }
                int[] iArr3 = iv3Var.b;
                int[] iArr4 = iv3Var.c;
                int[] iArr5 = iv3Var.d;
                jv3 jv3Var2 = jv3Var;
                SparseArray sparseArray17 = mv3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i39 = 0;
                while (i39 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i39);
                    SparseArray sparseArray19 = sparseArray17;
                    nv3 nv3Var = (nv3) sparseArray17.valueAt(i39);
                    kv3 kv3Var = (kv3) sparseArray8.get(keyAt);
                    int i40 = i39;
                    SparseArray sparseArray20 = sparseArray13;
                    if (kv3Var == null) {
                        kv3Var = (kv3) sparseArray20.get(keyAt);
                    }
                    kv3 kv3Var2 = kv3Var;
                    if (kv3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        Paint paint6 = kv3Var2.b ? null : (Paint) gt2Var.a;
                        mv3 mv3Var5 = mv3Var4;
                        int i41 = mv3Var5.e;
                        int i42 = nv3Var.a + i29;
                        int i43 = nv3Var.b + i30;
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
                        mv3Var = mv3Var5;
                        iArr = iArr4;
                        i5 = i33;
                        i6 = i9;
                        p(kv3Var2.c, iArr2, i41, i42, i43, paint6, canvas);
                        p(kv3Var2.d, iArr2, i41, i42, i43 + 1, paint6, canvas);
                    } else {
                        i5 = i33;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i6 = i30;
                        mv3Var = mv3Var4;
                        i7 = i29;
                        i8 = i31;
                        iArr = iArr4;
                    }
                    gt2Var = this;
                    i29 = i7;
                    i30 = i6;
                    mv3Var4 = mv3Var;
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
                mv3 mv3Var6 = mv3Var4;
                int i46 = i29;
                int i47 = i31;
                int[] iArr6 = iArr4;
                if (mv3Var6.b) {
                    int i48 = mv3Var6.e;
                    int i49 = i48 == 3 ? iArr5[mv3Var6.g] : i48 == 2 ? iArr6[mv3Var6.h] : iArr3[mv3Var6.i];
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
                arrayList.add(new c73(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, TLObject.FLAG_31, -3.4028235E38f, i47 / f24, i44 / f27, false, -16777216, TLObject.FLAG_31, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                gt2Var = this;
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
                jv3Var = jv3Var2;
            }
            f73Var = new f73(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        cw2Var.accept(f73Var);
    }

    @Override // frb
    public final int o() {
        return 2;
    }

    @Override // frb
    public final void reset() {
        ov3 ov3Var = (ov3) this.f;
        ov3Var.c.clear();
        ov3Var.d.clear();
        ov3Var.e.clear();
        ov3Var.f.clear();
        ov3Var.g.clear();
        ov3Var.h = null;
        ov3Var.i = null;
    }

    public final void s() {
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (os2 os2Var : ((HashMap) this.a).keySet()) {
            for (ih3 ih3Var : os2Var.c) {
                boolean z = ih3Var.b == 2;
                kb9 kb9Var = ih3Var.a;
                if (z && !hashMap2.containsKey(kb9Var)) {
                    Set set = Collections.EMPTY_SET;
                    o96 o96Var = new o96();
                    o96Var.b = null;
                    o96Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    o96Var.a.addAll(set);
                    hashMap2.put(kb9Var, o96Var);
                } else if (hashMap.containsKey(kb9Var)) {
                    continue;
                } else {
                    byte b = ih3Var.b;
                    if (b == 1) {
                        throw new jh3("Unsatisfied dependency for component " + os2Var + ": " + kb9Var);
                    }
                    if (b != 2) {
                        hashMap.put(kb9Var, new d48(d48.c, d48.d));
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
            os2 os2Var = (os2) obj;
            if (!os2Var.e) {
                x79 x79Var = (x79) ((HashMap) this.a).get(os2Var);
                for (kb9 kb9Var : os2Var.b) {
                    if (hashMap.containsKey(kb9Var)) {
                        arrayList2.add(new jc2((d48) ((x79) hashMap.get(kb9Var)), x79Var, (byte) 21));
                    } else {
                        hashMap.put(kb9Var, x79Var);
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
            os2 os2Var = (os2) entry.getKey();
            if (os2Var.e) {
                x79 x79Var = (x79) entry.getValue();
                for (kb9 kb9Var : os2Var.b) {
                    if (!hashMap2.containsKey(kb9Var)) {
                        hashMap2.put(kb9Var, new HashSet());
                    }
                    ((Set) hashMap2.get(kb9Var)).add(x79Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (hashMap.containsKey(entry2.getKey())) {
                o96 o96Var = (o96) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new jc2(o96Var, (x79) it.next(), (byte) 22));
                }
            } else {
                kb9 kb9Var2 = (kb9) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                o96 o96Var2 = new o96();
                o96Var2.b = null;
                o96Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                o96Var2.a.addAll(set);
                hashMap.put(kb9Var2, o96Var2);
            }
        }
        return arrayList;
    }

    public final void w(hld hldVar) {
        if (((on9) this.a) != null) {
            hldVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.b;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.b = linkedList;
        }
        linkedList.add(hldVar);
        k59 k59Var = (k59) this.c;
        this.f = k59Var;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.e;
        if (k59Var == null || ((on9) this.a) != null) {
            return;
        }
        try {
            synchronized (rs6.class) {
                rs6.f(context);
            }
            nff a0 = hkf.a(context).a0(new o08(context));
            if (a0 != null) {
                ((k59) this.f).q(new on9((k9a) this.d, a0));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((on9) this.a).C((f75) obj);
                }
                arrayList.clear();
            }
        } catch (RemoteException e) {
            hed.f(e);
        } catch (h75 unused) {
        }
    }

    public gt2(lx5 lx5Var, w79 w79Var, w79 w79Var2, on9 on9Var, w79 w79Var3, w79 w79Var4, w79 w79Var5) {
        this.a = lx5Var;
        this.b = w79Var;
        this.c = w79Var2;
        this.d = on9Var;
        this.e = w79Var3;
        this.f = w79Var4;
        this.h = w79Var5;
    }

    public gt2(k9a k9aVar, Context context) {
        this.c = new k59((Object) this, (byte) 23);
        this.h = new ArrayList();
        this.d = k9aVar;
        this.e = context;
    }

    public gt2(List list) {
        m88 m88Var = new m88((byte[]) list.get(0));
        int H = m88Var.H();
        int H2 = m88Var.H();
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
        this.d = new jv3(719, 575, 0, 719, 0, 575);
        this.e = new iv3(0, new int[]{0, -1, -16777216, -8421505}, f(), g());
        this.f = new ov3(H, H2);
    }

    public gt2(Context context, k0c k0cVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(bm.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(bm.o());
        Drawable mutate = context.getDrawable(org.telegram.messenger.beta.R.drawable.play_mini_video).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(org.telegram.messenger.beta.R.drawable.filled_views).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(p0c.u0(p0c.ui, k0cVar));
    }
}
