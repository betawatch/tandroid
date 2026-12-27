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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hv2 implements av2, nxb, jd9 {
    public static final fv2 n = new fv2((byte) 0);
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
    public hv2(Executor executor, ArrayList arrayList, ArrayList arrayList2, ev2 ev2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        rb4 rb4Var = new rb4(executor);
        this.e = rb4Var;
        this.h = ev2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        Object[] objArr = 0;
        arrayList3.add(pu2.c(rb4Var, rb4.class, bxb.class, re9.class));
        arrayList3.add(pu2.c(this, hv2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            pu2 pu2Var = (pu2) obj;
            if (pu2Var != null) {
                arrayList3.add(pu2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((kd9) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((ev2) this.h).d(componentRegistrar));
                        it.remove();
                    }
                } catch (q46 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((pu2) it2.next()).b.toArray();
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
                sng.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                sng.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                pu2 pu2Var2 = (pu2) obj4;
                ((HashMap) this.a).put(pu2Var2, new df6(new gv2(this, pu2Var2, objArr == true ? 1 : 0)));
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

    public static byte[] d(int i, int i2, wg1 wg1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) wg1Var.f(i2);
        }
        return bArr;
    }

    public static int[] i() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = k(q28.d4, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = i & 1;
                int i3 = q28.K1;
                int i4 = i2 != 0 ? 127 : 0;
                int i5 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i3 = 0;
                }
                iArr[i] = k(q28.d4, i4, i5, i3);
            }
        }
        return iArr;
    }

    public static int[] j() {
        int i;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            int i3 = q28.d4;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = k(63, i4, i5, i3);
            } else {
                int i6 = i2 & 136;
                int i7 = q28.z2;
                if (i6 == 0) {
                    int i8 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i9 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = k(q28.d4, i8, i9, i + i7);
                } else if (i6 == 8) {
                    int i10 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i11 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = k(q28.K1, i10, i11, i + i7);
                } else if (i6 == 128) {
                    iArr[i2] = k(q28.d4, ((i2 & 1) != 0 ? 43 : 0) + q28.K1 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + q28.K1 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + q28.K1 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i6 == 136) {
                    iArr[i2] = k(q28.d4, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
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
        wg1 wg1Var = new wg1(bArr.length, bArr);
        int i13 = i2;
        int i14 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (wg1Var.b() != 0) {
            int i15 = 8;
            int f4 = wg1Var.f(8);
            if (f4 != 240) {
                int i16 = 3;
                int i17 = 2;
                int i18 = 4;
                switch (f4) {
                    case 16:
                        byte[] bArr6 = i == 3 ? bArr3 == null ? s : bArr3 : i == 2 ? bArr5 == null ? r : bArr5 : null;
                        boolean z5 = false;
                        while (true) {
                            int f5 = wg1Var.f(2);
                            if (f5 != 0) {
                                z = z5;
                                i4 = f5;
                                i5 = 1;
                            } else {
                                if (wg1Var.e()) {
                                    f = wg1Var.f(3) + 3;
                                    z = z5;
                                    i4 = wg1Var.f(2);
                                } else {
                                    if (wg1Var.e()) {
                                        z = z5;
                                        i5 = 1;
                                    } else {
                                        int f6 = wg1Var.f(2);
                                        if (f6 == 0) {
                                            z = true;
                                        } else if (f6 == 1) {
                                            z = z5;
                                            i5 = 2;
                                        } else if (f6 == 2) {
                                            i5 = wg1Var.f(4) + 12;
                                            i4 = wg1Var.f(2);
                                            z = z5;
                                        } else if (f6 != 3) {
                                            z = z5;
                                        } else {
                                            f = wg1Var.f(8) + 29;
                                            i4 = wg1Var.f(2);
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
                                wg1Var.c();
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
                            int f7 = wg1Var.f(i18);
                            if (f7 != 0) {
                                z2 = z6;
                                i8 = f7;
                                i7 = 1;
                            } else if (wg1Var.e()) {
                                if (wg1Var.e()) {
                                    int f8 = wg1Var.f(i17);
                                    if (f8 == 0) {
                                        z2 = z6;
                                        i7 = 1;
                                    } else if (f8 != 1) {
                                        if (f8 == i17) {
                                            i7 = wg1Var.f(i18) + 9;
                                            f2 = wg1Var.f(i18);
                                        } else if (f8 != i16) {
                                            z2 = z6;
                                            i7 = 0;
                                        } else {
                                            i7 = wg1Var.f(i15) + 25;
                                            f2 = wg1Var.f(i18);
                                        }
                                        i8 = f2;
                                    } else {
                                        z2 = z6;
                                        i7 = i17;
                                    }
                                    i8 = 0;
                                } else {
                                    i7 = wg1Var.f(i17) + 4;
                                    i8 = wg1Var.f(i18);
                                }
                                z2 = z6;
                            } else {
                                int f9 = wg1Var.f(i16);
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
                                wg1Var.c();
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
                            int f10 = wg1Var.f(8);
                            if (f10 != 0) {
                                z4 = z3;
                                f3 = 1;
                            } else if (wg1Var.e()) {
                                z4 = z3;
                                f3 = wg1Var.f(7);
                                f10 = wg1Var.f(8);
                            } else {
                                int f11 = wg1Var.f(7);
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
                                bArr5 = d(4, 4, wg1Var);
                                break;
                            case 33:
                                bArr3 = d(4, 8, wg1Var);
                                break;
                            case 34:
                                bArr4 = d(16, 8, wg1Var);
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

    public static vy3 n(wg1 wg1Var, int i) {
        int f;
        int i2;
        int f2;
        int i3;
        int i4;
        int i5 = 8;
        int f3 = wg1Var.f(8);
        wg1Var.n(8);
        int i6 = 2;
        int i7 = i - 2;
        int i8 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] i9 = i();
        int[] j = j();
        while (i7 > 0) {
            int f4 = wg1Var.f(i5);
            int f5 = wg1Var.f(i5);
            int[] iArr2 = (f5 & 128) != 0 ? iArr : (f5 & 64) != 0 ? i9 : j;
            if ((f5 & 1) != 0) {
                i3 = wg1Var.f(i5);
                i4 = wg1Var.f(i5);
                f = wg1Var.f(i5);
                f2 = wg1Var.f(i5);
                i2 = i7 - 6;
            } else {
                int f6 = wg1Var.f(6) << i6;
                int f7 = wg1Var.f(4) << 4;
                f = wg1Var.f(4) << 4;
                i2 = i7 - 4;
                f2 = wg1Var.f(i6) << 6;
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
            iArr2[f4] = k((byte) (255 - (f2 & q28.d4)), ufe.j((int) ((1.402d * d2) + d), 0, q28.d4), ufe.j((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, q28.d4), ufe.j((int) ((d3 * 1.772d) + d), 0, q28.d4));
            i7 = i2;
            i8 = 0;
            f3 = f3;
            j = j;
            i5 = 8;
            i6 = 2;
        }
        return new vy3(f3, iArr, i9, j);
    }

    public static xy3 o(wg1 wg1Var) {
        byte[] bArr;
        int f = wg1Var.f(16);
        wg1Var.n(4);
        int f2 = wg1Var.f(2);
        boolean e = wg1Var.e();
        wg1Var.n(1);
        byte[] bArr2 = ufe.b;
        if (f2 == 1) {
            wg1Var.n(wg1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = wg1Var.f(16);
            int f4 = wg1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                wg1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                wg1Var.i(f4, bArr);
                return new xy3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new xy3(f, e, bArr2, bArr);
    }

    public static void t(FrameLayout frameLayout) {
        vb5 vb5Var = vb5.e;
        Context context = frameLayout.getContext();
        int c = vb5Var.c(context, wb5.a);
        String b = adf.b(context, c);
        String c2 = adf.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = vb5Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new mi3(context, a));
        }
    }

    @Override // av2
    public final Object a(Class cls) {
        return g(zg9.a(cls));
    }

    @Override // av2
    public final Set b(zg9 zg9Var) {
        kd9 kd9Var;
        synchronized (this) {
            kd9Var = (ff6) ((HashMap) this.c).get(zg9Var);
            if (kd9Var == null) {
                kd9Var = n;
            }
        }
        return (Set) kd9Var.get();
    }

    @Override // av2
    public final kd9 c(Class cls) {
        return f(zg9.a(cls));
    }

    @Override // av2
    public final o98 e(zg9 zg9Var) {
        kd9 f = f(zg9Var);
        return f == null ? new o98(o98.c, o98.d) : f instanceof o98 ? (o98) f : new o98(null, f);
    }

    @Override // av2
    public final synchronized kd9 f(zg9 zg9Var) {
        w2h.a(zg9Var, "Null interface requested.");
        return (kd9) ((HashMap) this.b).get(zg9Var);
    }

    @Override // av2
    public final Object g(zg9 zg9Var) {
        kd9 f = f(zg9Var);
        if (f == null) {
            return null;
        }
        return f.get();
    }

    @Override // jd9
    public final Object get() {
        Context context = (Context) ((v9) this.a).a;
        zs7 zs7Var = (zs7) ((jd9) this.b).get();
        x8a x8aVar = (x8a) ((jd9) this.c).get();
        s63 s63Var = (s63) ((sg8) this.d).get();
        Executor executor = (Executor) ((jd9) this.e).get();
        x8a x8aVar2 = (x8a) ((jd9) this.f).get();
        wte wteVar = new wte();
        m9h m9hVar = new m9h((byte) 29);
        x8a x8aVar3 = (x8a) ((jd9) this.h).get();
        tc0 tc0Var = new tc0();
        tc0Var.a = context;
        tc0Var.b = zs7Var;
        tc0Var.c = x8aVar;
        tc0Var.d = s63Var;
        tc0Var.e = executor;
        tc0Var.f = x8aVar2;
        tc0Var.g = wteVar;
        tc0Var.h = m9hVar;
        tc0Var.i = x8aVar3;
        return tc0Var;
    }

    public final void h(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            pu2 pu2Var = (pu2) entry.getKey();
            kd9 kd9Var = (kd9) entry.getValue();
            byte b = pu2Var.d;
            if (b == 1 || (b == 2 && z)) {
                kd9Var.get();
            }
        }
        rb4 rb4Var = (rb4) this.e;
        synchronized (rb4Var) {
            arrayDeque = rb4Var.b;
            if (arrayDeque != null) {
                rb4Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw cz6.k(it);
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

    @Override // nxb
    public final /* synthetic */ dxb p(int i, int i2, byte[] bArr) {
        return uwb.d(this, bArr, i2);
    }

    public final void q() {
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (pu2 pu2Var : ((HashMap) this.a).keySet()) {
            for (wk3 wk3Var : pu2Var.c) {
                boolean z = wk3Var.b == 2;
                zg9 zg9Var = wk3Var.a;
                if (z && !hashMap2.containsKey(zg9Var)) {
                    Set set = Collections.EMPTY_SET;
                    ff6 ff6Var = new ff6();
                    ff6Var.b = null;
                    ff6Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    ff6Var.a.addAll(set);
                    hashMap2.put(zg9Var, ff6Var);
                } else if (hashMap.containsKey(zg9Var)) {
                    continue;
                } else {
                    byte b = wk3Var.b;
                    if (b == 1) {
                        throw new xk3("Unsatisfied dependency for component " + pu2Var + ": " + zg9Var);
                    }
                    if (b != 2) {
                        hashMap.put(zg9Var, new o98(o98.c, o98.d));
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
            pu2 pu2Var = (pu2) obj;
            if (!pu2Var.e) {
                kd9 kd9Var = (kd9) ((HashMap) this.a).get(pu2Var);
                for (zg9 zg9Var : pu2Var.b) {
                    if (hashMap.containsKey(zg9Var)) {
                        arrayList2.add(new be2((o98) ((kd9) hashMap.get(zg9Var)), kd9Var, (byte) 23));
                    } else {
                        hashMap.put(zg9Var, kd9Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    @Override // nxb
    public final void reset() {
        bz3 bz3Var = (bz3) this.f;
        bz3Var.c.clear();
        bz3Var.d.clear();
        bz3Var.e.clear();
        bz3Var.f.clear();
        bz3Var.g.clear();
        bz3Var.h = null;
        bz3Var.i = null;
    }

    public final ArrayList s() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            pu2 pu2Var = (pu2) entry.getKey();
            if (pu2Var.e) {
                kd9 kd9Var = (kd9) entry.getValue();
                for (zg9 zg9Var : pu2Var.b) {
                    if (!hashMap2.containsKey(zg9Var)) {
                        hashMap2.put(zg9Var, new HashSet());
                    }
                    ((Set) hashMap2.get(zg9Var)).add(kd9Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (hashMap.containsKey(entry2.getKey())) {
                ff6 ff6Var = (ff6) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new be2(ff6Var, (kd9) it.next(), (byte) 24));
                }
            } else {
                zg9 zg9Var2 = (zg9) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                ff6 ff6Var2 = new ff6();
                ff6Var2.b = null;
                ff6Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                ff6Var2.a.addAll(set);
                hashMap.put(zg9Var2, ff6Var2);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // nxb
    public final void u(byte[] bArr, int i, int i2, mxb mxbVar, ey2 ey2Var) {
        h93 h93Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        SparseArray sparseArray2;
        int i6;
        zy3 zy3Var;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int[] iArr2;
        SparseArray sparseArray3;
        int i10;
        Paint paint2;
        int i11;
        zy3 zy3Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        hv2 hv2Var = this;
        wg1 wg1Var = new wg1(i + i2, bArr);
        wg1Var.l(i);
        Paint paint3 = (Paint) hv2Var.b;
        Canvas canvas = (Canvas) hv2Var.c;
        bz3 bz3Var = (bz3) hv2Var.f;
        SparseArray sparseArray4 = bz3Var.f;
        SparseArray sparseArray5 = bz3Var.g;
        int i16 = bz3Var.b;
        SparseArray sparseArray6 = bz3Var.c;
        SparseArray sparseArray7 = bz3Var.d;
        SparseArray sparseArray8 = bz3Var.e;
        int i17 = bz3Var.a;
        while (wg1Var.b() >= 48 && wg1Var.f(8) == 15) {
            int f = wg1Var.f(8);
            int f2 = wg1Var.f(16);
            int f3 = wg1Var.f(16);
            int d = wg1Var.d() + f3;
            if ((f3 << 3) > wg1Var.b()) {
                flf.g("DvbParser", "Data field length exceeds limit");
                wg1Var.n(wg1Var.b());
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
                            km0 km0Var = bz3Var.i;
                            int i18 = 8;
                            wg1Var.f(8);
                            int f4 = wg1Var.f(4);
                            int f5 = wg1Var.f(2);
                            wg1Var.n(2);
                            int i19 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i19 > 0) {
                                int f6 = wg1Var.f(i18);
                                wg1Var.n(i18);
                                sparseArray9.put(f6, new yy3(wg1Var.f(16), wg1Var.f(16)));
                                i17 = i17;
                                i19 -= 6;
                                i18 = 8;
                            }
                            i11 = i17;
                            km0 km0Var2 = new km0(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                bz3Var.i = km0Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (km0Var != null && km0Var.b != f4) {
                                bz3Var.i = km0Var2;
                                break;
                            }
                        }
                        i11 = i17;
                        break;
                    case 17:
                        km0 km0Var3 = bz3Var.i;
                        if (f2 == i17 && km0Var3 != null) {
                            int f7 = wg1Var.f(8);
                            wg1Var.n(4);
                            boolean e = wg1Var.e();
                            wg1Var.n(3);
                            int f8 = wg1Var.f(16);
                            int f9 = wg1Var.f(16);
                            wg1Var.f(3);
                            int f10 = wg1Var.f(3);
                            int i20 = 2;
                            wg1Var.n(2);
                            int f11 = wg1Var.f(8);
                            int f12 = wg1Var.f(8);
                            int f13 = wg1Var.f(4);
                            int f14 = wg1Var.f(2);
                            wg1Var.n(2);
                            int i21 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i21 > 0) {
                                int i22 = i16;
                                int i23 = i21;
                                int f15 = wg1Var.f(16);
                                int f16 = wg1Var.f(i20);
                                wg1Var.f(i20);
                                Paint paint4 = paint3;
                                int f17 = wg1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                wg1Var.n(4);
                                int f18 = wg1Var.f(12);
                                int i24 = i23 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    wg1Var.f(8);
                                    wg1Var.f(8);
                                    i24 = i23 - 8;
                                }
                                sparseArray10.put(f15, new az3(f17, f18));
                                i21 = i24;
                                i16 = i22;
                                paint3 = paint4;
                                sparseArray5 = sparseArray11;
                                i20 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i10 = i16;
                            paint2 = paint3;
                            zy3 zy3Var3 = new zy3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (km0Var3.c == 0 && (zy3Var2 = (zy3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = zy3Var2.j;
                                for (int i25 = 0; i25 < sparseArray12.size(); i25++) {
                                    zy3Var3.j.put(sparseArray12.keyAt(i25), (az3) sparseArray12.valueAt(i25));
                                }
                            }
                            sparseArray6.put(zy3Var3.a, zy3Var3);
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
                            vy3 n2 = n(wg1Var, f3);
                            sparseArray7.put(n2.a, n2);
                        } else if (f2 == i16) {
                            vy3 n3 = n(wg1Var, f3);
                            sparseArray4.put(n3.a, n3);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 19:
                        if (f2 == i17) {
                            xy3 o = o(wg1Var);
                            sparseArray8.put(o.a, o);
                        } else if (f2 == i16) {
                            xy3 o2 = o(wg1Var);
                            sparseArray5.put(o2.a, o2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 20:
                        if (f2 == i17) {
                            wg1Var.n(4);
                            boolean e2 = wg1Var.e();
                            wg1Var.n(3);
                            int f19 = wg1Var.f(16);
                            int f20 = wg1Var.f(16);
                            if (e2) {
                                int f21 = wg1Var.f(16);
                                int f22 = wg1Var.f(16);
                                int f23 = wg1Var.f(16);
                                i12 = f22;
                                i13 = wg1Var.f(16);
                                i15 = f23;
                                i14 = f21;
                            } else {
                                i12 = f19;
                                i13 = f20;
                                i14 = 0;
                                i15 = 0;
                            }
                            bz3Var.h = new wy3(f19, f20, i14, i12, i15, i13);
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
                wg1Var.o(d - wg1Var.d());
            }
            i17 = i11;
            i16 = i10;
            paint3 = paint2;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint5 = paint3;
        km0 km0Var4 = bz3Var.i;
        if (km0Var4 == null) {
            uv4 uv4Var = r06.b;
            h93Var = new h93(-9223372036854775807L, -9223372036854775807L, up9.e);
        } else {
            wy3 wy3Var = bz3Var.h;
            if (wy3Var == null) {
                wy3Var = (wy3) hv2Var.d;
            }
            int i26 = wy3Var.b;
            int i27 = wy3Var.a;
            Bitmap bitmap = (Bitmap) hv2Var.h;
            if (bitmap == null || i27 + 1 != bitmap.getWidth() || i26 + 1 != ((Bitmap) hv2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i27 + 1, i26 + 1, Bitmap.Config.ARGB_8888);
                hv2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) km0Var4.d;
            int i28 = 0;
            while (i28 < sparseArray14.size()) {
                canvas.save();
                yy3 yy3Var = (yy3) sparseArray14.valueAt(i28);
                zy3 zy3Var4 = (zy3) sparseArray6.get(sparseArray14.keyAt(i28));
                int i29 = yy3Var.a + wy3Var.c;
                int i30 = yy3Var.b + wy3Var.e;
                int i31 = zy3Var4.c;
                int i32 = zy3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i33 = zy3Var4.d;
                int i34 = i26;
                int i35 = i29 + i31;
                int i36 = i27;
                SparseArray sparseArray16 = sparseArray6;
                int i37 = i30 + i33;
                int i38 = i28;
                canvas.clipRect(i29, i30, Math.min(i35, wy3Var.d), Math.min(i37, wy3Var.f));
                vy3 vy3Var = (vy3) sparseArray7.get(i32);
                if (vy3Var == null && (vy3Var = (vy3) sparseArray4.get(i32)) == null) {
                    vy3Var = (vy3) hv2Var.e;
                }
                int[] iArr3 = vy3Var.b;
                int[] iArr4 = vy3Var.c;
                int[] iArr5 = vy3Var.d;
                wy3 wy3Var2 = wy3Var;
                SparseArray sparseArray17 = zy3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i39 = 0;
                while (i39 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i39);
                    SparseArray sparseArray19 = sparseArray17;
                    az3 az3Var = (az3) sparseArray17.valueAt(i39);
                    xy3 xy3Var = (xy3) sparseArray8.get(keyAt);
                    int i40 = i39;
                    SparseArray sparseArray20 = sparseArray13;
                    if (xy3Var == null) {
                        xy3Var = (xy3) sparseArray20.get(keyAt);
                    }
                    xy3 xy3Var2 = xy3Var;
                    if (xy3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        Paint paint6 = xy3Var2.b ? null : (Paint) hv2Var.a;
                        zy3 zy3Var5 = zy3Var4;
                        int i41 = zy3Var5.e;
                        int i42 = az3Var.a + i29;
                        int i43 = az3Var.b + i30;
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
                        zy3Var = zy3Var5;
                        iArr = iArr4;
                        i5 = i33;
                        i6 = i9;
                        m(xy3Var2.c, iArr2, i41, i42, i43, paint6, canvas);
                        m(xy3Var2.d, iArr2, i41, i42, i43 + 1, paint6, canvas);
                    } else {
                        i5 = i33;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i6 = i30;
                        zy3Var = zy3Var4;
                        i7 = i29;
                        i8 = i31;
                        iArr = iArr4;
                    }
                    hv2Var = this;
                    i29 = i7;
                    i30 = i6;
                    zy3Var4 = zy3Var;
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
                zy3 zy3Var6 = zy3Var4;
                int i46 = i29;
                int i47 = i31;
                int[] iArr6 = iArr4;
                if (zy3Var6.b) {
                    int i48 = zy3Var6.e;
                    int i49 = i48 == 3 ? iArr5[zy3Var6.g] : i48 == 2 ? iArr6[zy3Var6.h] : iArr3[zy3Var6.i];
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
                arrayList.add(new e93(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, TLObject.FLAG_31, -3.4028235E38f, i47 / f24, i44 / f27, false, -16777216, TLObject.FLAG_31, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                hv2Var = this;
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
                wy3Var = wy3Var2;
            }
            h93Var = new h93(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        ey2Var.accept(h93Var);
    }

    public final void v(ocf ocfVar) {
        if (((sg8) this.a) != null) {
            ocfVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.b;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.b = linkedList;
        }
        linkedList.add(ocfVar);
        h8a h8aVar = (h8a) this.c;
        this.f = h8aVar;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.e;
        if (h8aVar == null || ((sg8) this.a) != null) {
            return;
        }
        try {
            synchronized (yx6.class) {
                yx6.a(context);
            }
            p6h a0 = bch.a(context).a0(new h68(context));
            if (a0 != null) {
                ((h8a) this.f).b(new sg8((qfa) this.d, a0));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((sg8) this.a).O((nc5) obj);
                }
                arrayList.clear();
            }
        } catch (RemoteException e) {
            j9f.j(e);
        } catch (pc5 unused) {
        }
    }

    @Override // nxb
    public final int w() {
        return 2;
    }

    public hv2(v9 v9Var, jd9 jd9Var, jd9 jd9Var2, sg8 sg8Var, jd9 jd9Var3, jd9 jd9Var4, jd9 jd9Var5) {
        this.a = v9Var;
        this.b = jd9Var;
        this.c = jd9Var2;
        this.d = sg8Var;
        this.e = jd9Var3;
        this.f = jd9Var4;
        this.h = jd9Var5;
    }

    public hv2(qfa qfaVar, Context context) {
        this.c = new h8a((Object) this, (byte) 17);
        this.h = new ArrayList();
        this.d = qfaVar;
        this.e = context;
    }

    public hv2(List list) {
        td8 td8Var = new td8((byte[]) list.get(0));
        int H = td8Var.H();
        int H2 = td8Var.H();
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
        this.d = new wy3(719, 575, 0, 719, 0, 575);
        this.e = new vy3(0, new int[]{0, -1, -16777216, -8421505}, i(), j());
        this.f = new bz3(H, H2);
    }

    public hv2(Context context, bqd bqdVar) {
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
        paint.setColor(fqd.u0(fqd.ui, bqdVar));
    }
}
