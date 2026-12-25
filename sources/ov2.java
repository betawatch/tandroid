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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ov2 implements hv2, uxb, nd9 {
    public static final mv2 n = new mv2((byte) 0);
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
    public ov2(Executor executor, ArrayList arrayList, ArrayList arrayList2, lv2 lv2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        wb4 wb4Var = new wb4(executor);
        this.e = wb4Var;
        this.h = lv2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        Object[] objArr = 0;
        arrayList3.add(wu2.c(wb4Var, wb4.class, ixb.class, ve9.class));
        arrayList3.add(wu2.c(this, ov2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            wu2 wu2Var = (wu2) obj;
            if (wu2Var != null) {
                arrayList3.add(wu2Var);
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((od9) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((lv2) this.h).d(componentRegistrar));
                        it.remove();
                    }
                } catch (x46 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((wu2) it2.next()).b.toArray();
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
                r4f.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                r4f.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                wu2 wu2Var2 = (wu2) obj4;
                ((HashMap) this.a).put(wu2Var2, new kf6(new nv2(this, wu2Var2, objArr == true ? 1 : 0)));
            }
            arrayList5.addAll(r(arrayList3));
            arrayList5.addAll(u());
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

    public static byte[] d(int i, int i2, bh1 bh1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) bh1Var.f(i2);
        }
        return bArr;
    }

    public static int[] i() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = l(v28.d4, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                int i2 = i & 1;
                int i3 = v28.K1;
                int i4 = i2 != 0 ? 127 : 0;
                int i5 = (i & 2) != 0 ? 127 : 0;
                if ((i & 4) == 0) {
                    i3 = 0;
                }
                iArr[i] = l(v28.d4, i4, i5, i3);
            }
        }
        return iArr;
    }

    public static int[] k() {
        int i;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            int i3 = v28.d4;
            if (i2 < 8) {
                int i4 = (i2 & 1) != 0 ? 255 : 0;
                int i5 = (i2 & 2) != 0 ? 255 : 0;
                if ((i2 & 4) == 0) {
                    i3 = 0;
                }
                iArr[i2] = l(63, i4, i5, i3);
            } else {
                int i6 = i2 & 136;
                int i7 = v28.z2;
                if (i6 == 0) {
                    int i8 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i9 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = l(v28.d4, i8, i9, i + i7);
                } else if (i6 == 8) {
                    int i10 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i11 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i7 = 0;
                    }
                    iArr[i2] = l(v28.K1, i10, i11, i + i7);
                } else if (i6 == 128) {
                    iArr[i2] = l(v28.d4, ((i2 & 1) != 0 ? 43 : 0) + v28.K1 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + v28.K1 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + v28.K1 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i6 == 136) {
                    iArr[i2] = l(v28.d4, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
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
        bh1 bh1Var = new bh1(bArr.length, bArr);
        int i13 = i2;
        int i14 = i3;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (bh1Var.b() != 0) {
            int i15 = 8;
            int f4 = bh1Var.f(8);
            if (f4 != 240) {
                int i16 = 3;
                int i17 = 2;
                int i18 = 4;
                switch (f4) {
                    case 16:
                        byte[] bArr6 = i == 3 ? bArr3 == null ? s : bArr3 : i == 2 ? bArr5 == null ? r : bArr5 : null;
                        boolean z5 = false;
                        while (true) {
                            int f5 = bh1Var.f(2);
                            if (f5 != 0) {
                                z = z5;
                                i4 = f5;
                                i5 = 1;
                            } else {
                                if (bh1Var.e()) {
                                    f = bh1Var.f(3) + 3;
                                    z = z5;
                                    i4 = bh1Var.f(2);
                                } else {
                                    if (bh1Var.e()) {
                                        z = z5;
                                        i5 = 1;
                                    } else {
                                        int f6 = bh1Var.f(2);
                                        if (f6 == 0) {
                                            z = true;
                                        } else if (f6 == 1) {
                                            z = z5;
                                            i5 = 2;
                                        } else if (f6 == 2) {
                                            i5 = bh1Var.f(4) + 12;
                                            i4 = bh1Var.f(2);
                                            z = z5;
                                        } else if (f6 != 3) {
                                            z = z5;
                                        } else {
                                            f = bh1Var.f(8) + 29;
                                            i4 = bh1Var.f(2);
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
                                bh1Var.c();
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
                            int f7 = bh1Var.f(i18);
                            if (f7 != 0) {
                                z2 = z6;
                                i8 = f7;
                                i7 = 1;
                            } else if (bh1Var.e()) {
                                if (bh1Var.e()) {
                                    int f8 = bh1Var.f(i17);
                                    if (f8 == 0) {
                                        z2 = z6;
                                        i7 = 1;
                                    } else if (f8 != 1) {
                                        if (f8 == i17) {
                                            i7 = bh1Var.f(i18) + 9;
                                            f2 = bh1Var.f(i18);
                                        } else if (f8 != i16) {
                                            z2 = z6;
                                            i7 = 0;
                                        } else {
                                            i7 = bh1Var.f(i15) + 25;
                                            f2 = bh1Var.f(i18);
                                        }
                                        i8 = f2;
                                    } else {
                                        z2 = z6;
                                        i7 = i17;
                                    }
                                    i8 = 0;
                                } else {
                                    i7 = bh1Var.f(i17) + 4;
                                    i8 = bh1Var.f(i18);
                                }
                                z2 = z6;
                            } else {
                                int f9 = bh1Var.f(i16);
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
                                bh1Var.c();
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
                            int f10 = bh1Var.f(8);
                            if (f10 != 0) {
                                z4 = z3;
                                f3 = 1;
                            } else if (bh1Var.e()) {
                                z4 = z3;
                                f3 = bh1Var.f(7);
                                f10 = bh1Var.f(8);
                            } else {
                                int f11 = bh1Var.f(7);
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
                                bArr5 = d(4, 4, bh1Var);
                                break;
                            case 33:
                                bArr3 = d(4, 8, bh1Var);
                                break;
                            case 34:
                                bArr4 = d(16, 8, bh1Var);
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

    public static az3 o(bh1 bh1Var, int i) {
        int f;
        int i2;
        int f2;
        int i3;
        int i4;
        int i5 = 8;
        int f3 = bh1Var.f(8);
        bh1Var.n(8);
        int i6 = 2;
        int i7 = i - 2;
        int i8 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] i9 = i();
        int[] k = k();
        while (i7 > 0) {
            int f4 = bh1Var.f(i5);
            int f5 = bh1Var.f(i5);
            int[] iArr2 = (f5 & 128) != 0 ? iArr : (f5 & 64) != 0 ? i9 : k;
            if ((f5 & 1) != 0) {
                i3 = bh1Var.f(i5);
                i4 = bh1Var.f(i5);
                f = bh1Var.f(i5);
                f2 = bh1Var.f(i5);
                i2 = i7 - 6;
            } else {
                int f6 = bh1Var.f(6) << i6;
                int f7 = bh1Var.f(4) << 4;
                f = bh1Var.f(4) << 4;
                i2 = i7 - 4;
                f2 = bh1Var.f(i6) << 6;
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
            iArr2[f4] = l((byte) (255 - (f2 & v28.d4)), swc.j((int) ((1.402d * d2) + d), 0, v28.d4), swc.j((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, v28.d4), swc.j((int) ((d3 * 1.772d) + d), 0, v28.d4));
            i7 = i2;
            i8 = 0;
            f3 = f3;
            k = k;
            i5 = 8;
            i6 = 2;
        }
        return new az3(f3, iArr, i9, k);
    }

    public static cz3 p(bh1 bh1Var) {
        byte[] bArr;
        int f = bh1Var.f(16);
        bh1Var.n(4);
        int f2 = bh1Var.f(2);
        boolean e = bh1Var.e();
        bh1Var.n(1);
        byte[] bArr2 = swc.b;
        if (f2 == 1) {
            bh1Var.n(bh1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = bh1Var.f(16);
            int f4 = bh1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                bh1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                bh1Var.i(f4, bArr);
                return new cz3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new cz3(f, e, bArr2, bArr);
    }

    public static void v(FrameLayout frameLayout) {
        zb5 zb5Var = zb5.e;
        Context context = frameLayout.getContext();
        int c = zb5Var.c(context, ac5.a);
        String b = aud.b(context, c);
        String c2 = aud.c(context, c);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b);
        linearLayout.addView(textView);
        Intent a = zb5Var.a(c, context, null);
        if (a != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c2);
            linearLayout.addView(button);
            button.setOnClickListener(new ui3(context, a));
        }
    }

    @Override // hv2
    public final Object a(Class cls) {
        return g(eh9.a(cls));
    }

    @Override // hv2
    public final Set b(eh9 eh9Var) {
        od9 od9Var;
        synchronized (this) {
            od9Var = (mf6) ((HashMap) this.c).get(eh9Var);
            if (od9Var == null) {
                od9Var = n;
            }
        }
        return (Set) od9Var.get();
    }

    @Override // hv2
    public final od9 c(Class cls) {
        return f(eh9.a(cls));
    }

    @Override // hv2
    public final t98 e(eh9 eh9Var) {
        od9 f = f(eh9Var);
        return f == null ? new t98(t98.c, t98.d) : f instanceof t98 ? (t98) f : new t98(null, f);
    }

    @Override // hv2
    public final synchronized od9 f(eh9 eh9Var) {
        vjf.a(eh9Var, "Null interface requested.");
        return (od9) ((HashMap) this.b).get(eh9Var);
    }

    @Override // hv2
    public final Object g(eh9 eh9Var) {
        od9 f = f(eh9Var);
        if (f == null) {
            return null;
        }
        return f.get();
    }

    @Override // nd9
    public final Object get() {
        Context context = (Context) ((v9) this.a).a;
        dt7 dt7Var = (dt7) ((nd9) this.b).get();
        d9a d9aVar = (d9a) ((nd9) this.c).get();
        z63 z63Var = (z63) ((xg8) this.d).get();
        Executor executor = (Executor) ((nd9) this.e).get();
        d9a d9aVar2 = (d9a) ((nd9) this.f).get();
        tad tadVar = new tad();
        mqf mqfVar = new mqf((byte) 29);
        d9a d9aVar3 = (d9a) ((nd9) this.h).get();
        vc0 vc0Var = new vc0();
        vc0Var.a = context;
        vc0Var.b = dt7Var;
        vc0Var.c = d9aVar;
        vc0Var.d = z63Var;
        vc0Var.e = executor;
        vc0Var.f = d9aVar2;
        vc0Var.g = tadVar;
        vc0Var.h = mqfVar;
        vc0Var.i = d9aVar3;
        return vc0Var;
    }

    public final void h(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            wu2 wu2Var = (wu2) entry.getKey();
            od9 od9Var = (od9) entry.getValue();
            byte b = wu2Var.d;
            if (b == 1 || (b == 2 && z)) {
                od9Var.get();
            }
        }
        wb4 wb4Var = (wb4) this.e;
        synchronized (wb4Var) {
            arrayDeque = wb4Var.b;
            if (arrayDeque != null) {
                wb4Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw jz6.k(it);
            }
        }
    }

    @Override // uxb
    public final /* synthetic */ kxb j(int i, int i2, byte[] bArr) {
        return bxb.d(this, bArr, i2);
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
        h(hashMap, z);
    }

    public final void q() {
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (wu2 wu2Var : ((HashMap) this.a).keySet()) {
            for (dl3 dl3Var : wu2Var.c) {
                boolean z = dl3Var.b == 2;
                eh9 eh9Var = dl3Var.a;
                if (z && !hashMap2.containsKey(eh9Var)) {
                    Set set = Collections.EMPTY_SET;
                    mf6 mf6Var = new mf6();
                    mf6Var.b = null;
                    mf6Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    mf6Var.a.addAll(set);
                    hashMap2.put(eh9Var, mf6Var);
                } else if (hashMap.containsKey(eh9Var)) {
                    continue;
                } else {
                    byte b = dl3Var.b;
                    if (b == 1) {
                        throw new el3("Unsatisfied dependency for component " + wu2Var + ": " + eh9Var);
                    }
                    if (b != 2) {
                        hashMap.put(eh9Var, new t98(t98.c, t98.d));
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
            wu2 wu2Var = (wu2) obj;
            if (!wu2Var.e) {
                od9 od9Var = (od9) ((HashMap) this.a).get(wu2Var);
                for (eh9 eh9Var : wu2Var.b) {
                    if (hashMap.containsKey(eh9Var)) {
                        arrayList2.add(new je2((t98) ((od9) hashMap.get(eh9Var)), od9Var, (byte) 23));
                    } else {
                        hashMap.put(eh9Var, od9Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    @Override // uxb
    public final void reset() {
        gz3 gz3Var = (gz3) this.f;
        gz3Var.c.clear();
        gz3Var.d.clear();
        gz3Var.e.clear();
        gz3Var.f.clear();
        gz3Var.g.clear();
        gz3Var.h = null;
        gz3Var.i = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // uxb
    public final void s(byte[] bArr, int i, int i2, txb txbVar, ly2 ly2Var) {
        p93 p93Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        SparseArray sparseArray2;
        int i6;
        ez3 ez3Var;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int[] iArr2;
        SparseArray sparseArray3;
        int i10;
        Paint paint2;
        int i11;
        ez3 ez3Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        ov2 ov2Var = this;
        bh1 bh1Var = new bh1(i + i2, bArr);
        bh1Var.l(i);
        Paint paint3 = (Paint) ov2Var.b;
        Canvas canvas = (Canvas) ov2Var.c;
        gz3 gz3Var = (gz3) ov2Var.f;
        SparseArray sparseArray4 = gz3Var.f;
        SparseArray sparseArray5 = gz3Var.g;
        int i16 = gz3Var.b;
        SparseArray sparseArray6 = gz3Var.c;
        SparseArray sparseArray7 = gz3Var.d;
        SparseArray sparseArray8 = gz3Var.e;
        int i17 = gz3Var.a;
        while (bh1Var.b() >= 48 && bh1Var.f(8) == 15) {
            int f = bh1Var.f(8);
            int f2 = bh1Var.f(16);
            int f3 = bh1Var.f(16);
            int d = bh1Var.d() + f3;
            if ((f3 << 3) > bh1Var.b()) {
                b2e.g("DvbParser", "Data field length exceeds limit");
                bh1Var.n(bh1Var.b());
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
                            nm0 nm0Var = gz3Var.i;
                            int i18 = 8;
                            bh1Var.f(8);
                            int f4 = bh1Var.f(4);
                            int f5 = bh1Var.f(2);
                            bh1Var.n(2);
                            int i19 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i19 > 0) {
                                int f6 = bh1Var.f(i18);
                                bh1Var.n(i18);
                                sparseArray9.put(f6, new dz3(bh1Var.f(16), bh1Var.f(16)));
                                i17 = i17;
                                i19 -= 6;
                                i18 = 8;
                            }
                            i11 = i17;
                            nm0 nm0Var2 = new nm0(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                gz3Var.i = nm0Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (nm0Var != null && nm0Var.b != f4) {
                                gz3Var.i = nm0Var2;
                                break;
                            }
                        }
                        i11 = i17;
                        break;
                    case 17:
                        nm0 nm0Var3 = gz3Var.i;
                        if (f2 == i17 && nm0Var3 != null) {
                            int f7 = bh1Var.f(8);
                            bh1Var.n(4);
                            boolean e = bh1Var.e();
                            bh1Var.n(3);
                            int f8 = bh1Var.f(16);
                            int f9 = bh1Var.f(16);
                            bh1Var.f(3);
                            int f10 = bh1Var.f(3);
                            int i20 = 2;
                            bh1Var.n(2);
                            int f11 = bh1Var.f(8);
                            int f12 = bh1Var.f(8);
                            int f13 = bh1Var.f(4);
                            int f14 = bh1Var.f(2);
                            bh1Var.n(2);
                            int i21 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i21 > 0) {
                                int i22 = i16;
                                int i23 = i21;
                                int f15 = bh1Var.f(16);
                                int f16 = bh1Var.f(i20);
                                bh1Var.f(i20);
                                Paint paint4 = paint3;
                                int f17 = bh1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                bh1Var.n(4);
                                int f18 = bh1Var.f(12);
                                int i24 = i23 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    bh1Var.f(8);
                                    bh1Var.f(8);
                                    i24 = i23 - 8;
                                }
                                sparseArray10.put(f15, new fz3(f17, f18));
                                i21 = i24;
                                i16 = i22;
                                paint3 = paint4;
                                sparseArray5 = sparseArray11;
                                i20 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i10 = i16;
                            paint2 = paint3;
                            ez3 ez3Var3 = new ez3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (nm0Var3.c == 0 && (ez3Var2 = (ez3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = ez3Var2.j;
                                for (int i25 = 0; i25 < sparseArray12.size(); i25++) {
                                    ez3Var3.j.put(sparseArray12.keyAt(i25), (fz3) sparseArray12.valueAt(i25));
                                }
                            }
                            sparseArray6.put(ez3Var3.a, ez3Var3);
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
                            az3 o = o(bh1Var, f3);
                            sparseArray7.put(o.a, o);
                        } else if (f2 == i16) {
                            az3 o2 = o(bh1Var, f3);
                            sparseArray4.put(o2.a, o2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 19:
                        if (f2 == i17) {
                            cz3 p = p(bh1Var);
                            sparseArray8.put(p.a, p);
                        } else if (f2 == i16) {
                            cz3 p2 = p(bh1Var);
                            sparseArray5.put(p2.a, p2);
                        }
                        sparseArray3 = sparseArray5;
                        i10 = i16;
                        paint2 = paint3;
                        i11 = i17;
                        break;
                    case 20:
                        if (f2 == i17) {
                            bh1Var.n(4);
                            boolean e2 = bh1Var.e();
                            bh1Var.n(3);
                            int f19 = bh1Var.f(16);
                            int f20 = bh1Var.f(16);
                            if (e2) {
                                int f21 = bh1Var.f(16);
                                int f22 = bh1Var.f(16);
                                int f23 = bh1Var.f(16);
                                i12 = f22;
                                i13 = bh1Var.f(16);
                                i15 = f23;
                                i14 = f21;
                            } else {
                                i12 = f19;
                                i13 = f20;
                                i14 = 0;
                                i15 = 0;
                            }
                            gz3Var.h = new bz3(f19, f20, i14, i12, i15, i13);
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
                bh1Var.o(d - bh1Var.d());
            }
            i17 = i11;
            i16 = i10;
            paint3 = paint2;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint5 = paint3;
        nm0 nm0Var4 = gz3Var.i;
        if (nm0Var4 == null) {
            zv4 zv4Var = x06.b;
            p93Var = new p93(-9223372036854775807L, -9223372036854775807L, zp9.e);
        } else {
            bz3 bz3Var = gz3Var.h;
            if (bz3Var == null) {
                bz3Var = (bz3) ov2Var.d;
            }
            int i26 = bz3Var.b;
            int i27 = bz3Var.a;
            Bitmap bitmap = (Bitmap) ov2Var.h;
            if (bitmap == null || i27 + 1 != bitmap.getWidth() || i26 + 1 != ((Bitmap) ov2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i27 + 1, i26 + 1, Bitmap.Config.ARGB_8888);
                ov2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) nm0Var4.d;
            int i28 = 0;
            while (i28 < sparseArray14.size()) {
                canvas.save();
                dz3 dz3Var = (dz3) sparseArray14.valueAt(i28);
                ez3 ez3Var4 = (ez3) sparseArray6.get(sparseArray14.keyAt(i28));
                int i29 = dz3Var.a + bz3Var.c;
                int i30 = dz3Var.b + bz3Var.e;
                int i31 = ez3Var4.c;
                int i32 = ez3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i33 = ez3Var4.d;
                int i34 = i26;
                int i35 = i29 + i31;
                int i36 = i27;
                SparseArray sparseArray16 = sparseArray6;
                int i37 = i30 + i33;
                int i38 = i28;
                canvas.clipRect(i29, i30, Math.min(i35, bz3Var.d), Math.min(i37, bz3Var.f));
                az3 az3Var = (az3) sparseArray7.get(i32);
                if (az3Var == null && (az3Var = (az3) sparseArray4.get(i32)) == null) {
                    az3Var = (az3) ov2Var.e;
                }
                int[] iArr3 = az3Var.b;
                int[] iArr4 = az3Var.c;
                int[] iArr5 = az3Var.d;
                bz3 bz3Var2 = bz3Var;
                SparseArray sparseArray17 = ez3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i39 = 0;
                while (i39 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i39);
                    SparseArray sparseArray19 = sparseArray17;
                    fz3 fz3Var = (fz3) sparseArray17.valueAt(i39);
                    cz3 cz3Var = (cz3) sparseArray8.get(keyAt);
                    int i40 = i39;
                    SparseArray sparseArray20 = sparseArray13;
                    if (cz3Var == null) {
                        cz3Var = (cz3) sparseArray20.get(keyAt);
                    }
                    cz3 cz3Var2 = cz3Var;
                    if (cz3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        Paint paint6 = cz3Var2.b ? null : (Paint) ov2Var.a;
                        ez3 ez3Var5 = ez3Var4;
                        int i41 = ez3Var5.e;
                        int i42 = fz3Var.a + i29;
                        int i43 = fz3Var.b + i30;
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
                        ez3Var = ez3Var5;
                        iArr = iArr4;
                        i5 = i33;
                        i6 = i9;
                        n(cz3Var2.c, iArr2, i41, i42, i43, paint6, canvas);
                        n(cz3Var2.d, iArr2, i41, i42, i43 + 1, paint6, canvas);
                    } else {
                        i5 = i33;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i6 = i30;
                        ez3Var = ez3Var4;
                        i7 = i29;
                        i8 = i31;
                        iArr = iArr4;
                    }
                    ov2Var = this;
                    i29 = i7;
                    i30 = i6;
                    ez3Var4 = ez3Var;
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
                ez3 ez3Var6 = ez3Var4;
                int i46 = i29;
                int i47 = i31;
                int[] iArr6 = iArr4;
                if (ez3Var6.b) {
                    int i48 = ez3Var6.e;
                    int i49 = i48 == 3 ? iArr5[ez3Var6.g] : i48 == 2 ? iArr6[ez3Var6.h] : iArr3[ez3Var6.i];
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
                arrayList.add(new m93(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, TLObject.FLAG_31, -3.4028235E38f, i47 / f24, i44 / f27, false, -16777216, TLObject.FLAG_31, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                ov2Var = this;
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
                bz3Var = bz3Var2;
            }
            p93Var = new p93(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        ly2Var.accept(p93Var);
    }

    @Override // uxb
    public final int t() {
        return 2;
    }

    public final ArrayList u() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            wu2 wu2Var = (wu2) entry.getKey();
            if (wu2Var.e) {
                od9 od9Var = (od9) entry.getValue();
                for (eh9 eh9Var : wu2Var.b) {
                    if (!hashMap2.containsKey(eh9Var)) {
                        hashMap2.put(eh9Var, new HashSet());
                    }
                    ((Set) hashMap2.get(eh9Var)).add(od9Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (hashMap.containsKey(entry2.getKey())) {
                mf6 mf6Var = (mf6) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new je2(mf6Var, (od9) it.next(), (byte) 24));
                }
            } else {
                eh9 eh9Var2 = (eh9) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                mf6 mf6Var2 = new mf6();
                mf6Var2.b = null;
                mf6Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                mf6Var2.a.addAll(set);
                hashMap.put(eh9Var2, mf6Var2);
            }
        }
        return arrayList;
    }

    public final void w(otd otdVar) {
        if (((xg8) this.a) != null) {
            otdVar.b();
            return;
        }
        LinkedList linkedList = (LinkedList) this.b;
        if (linkedList == null) {
            linkedList = new LinkedList();
            this.b = linkedList;
        }
        linkedList.add(otdVar);
        mkd mkdVar = (mkd) this.c;
        this.f = mkdVar;
        ArrayList arrayList = (ArrayList) this.h;
        Context context = (Context) this.e;
        if (mkdVar == null || ((xg8) this.a) != null) {
            return;
        }
        try {
            synchronized (ey6.class) {
                ey6.a(context);
            }
            onf a0 = wsf.a(context).a0(new m68(context));
            if (a0 != null) {
                ((mkd) this.f).a(new xg8((xfa) this.d, a0));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((xg8) this.a).N((rc5) obj);
                }
                arrayList.clear();
            }
        } catch (RemoteException e) {
            pod.k(e);
        } catch (tc5 unused) {
        }
    }

    public ov2(v9 v9Var, nd9 nd9Var, nd9 nd9Var2, xg8 xg8Var, nd9 nd9Var3, nd9 nd9Var4, nd9 nd9Var5) {
        this.a = v9Var;
        this.b = nd9Var;
        this.c = nd9Var2;
        this.d = xg8Var;
        this.e = nd9Var3;
        this.f = nd9Var4;
        this.h = nd9Var5;
    }

    public ov2(xfa xfaVar, Context context) {
        this.c = new mkd((Object) this, (byte) 1);
        this.h = new ArrayList();
        this.d = xfaVar;
        this.e = context;
    }

    public ov2(List list) {
        yd8 yd8Var = new yd8((byte[]) list.get(0));
        int H = yd8Var.H();
        int H2 = yd8Var.H();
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
        this.d = new bz3(719, 575, 0, 719, 0, 575);
        this.e = new az3(0, new int[]{0, -1, -16777216, -8421505}, i(), k());
        this.f = new gz3(H, H2);
    }

    public ov2(Context context, z6c z6cVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(cn.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(cn.o());
        Drawable mutate = context.getDrawable(org.telegram.messenger.beta.R.drawable.play_mini_video).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(org.telegram.messenger.beta.R.drawable.filled_views).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(d7c.u0(d7c.ui, z6cVar));
    }
}
