// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class t35 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public t35() {
        this.b = new pp8();
        this.c = new pp8();
        this.d = new pp8();
        this.e = new pp8();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(800);
        this.f = allocateDirect;
        allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        if (r10 >= r3.b) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, te8 te8Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                ds9 ds9Var = (ds9) priorityQueue.peek();
                String str = ghe.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            te8 te8Var2 = arrayDeque2.isEmpty() ? new te8() : (te8) arrayDeque2.pop();
            te8Var2.K(te8Var.a());
            System.arraycopy(te8Var.a, te8Var.b, te8Var2.a, 0, te8Var2.a());
            ds9 ds9Var2 = (ds9) this.f;
            if (ds9Var2 != null && j == ds9Var2.b) {
                ds9Var2.a.add(te8Var2);
                return;
            }
            ds9 ds9Var3 = arrayDeque.isEmpty() ? new ds9() : (ds9) arrayDeque.pop();
            ArrayList arrayList = ds9Var3.a;
            i4h.f(j != -9223372036854775807L);
            i4h.q(arrayList.isEmpty());
            ds9Var3.b = j;
            arrayList.add(te8Var2);
            priorityQueue.add(ds9Var3);
            this.f = ds9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((es9) this.b).r(j, te8Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((x94) this.d) != null) {
                x94 x94Var = (x94) this.f;
                if (x94Var == null) {
                    x94Var = new x94();
                    this.f = x94Var;
                }
                x94Var.d = null;
                x94Var.c = false;
                x94Var.e = null;
                x94Var.b = false;
                WeakHashMap weakHashMap = sne.a;
                ColorStateList c = kne.c(view);
                if (c != null) {
                    x94Var.c = true;
                    x94Var.d = c;
                }
                PorterDuff.Mode d = kne.d(view);
                if (d != null) {
                    x94Var.b = true;
                    x94Var.e = d;
                }
                if (x94Var.c || x94Var.b) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = er.b;
                    cv9.n(background, x94Var, drawableState);
                    return;
                }
            }
            x94 x94Var2 = (x94) this.e;
            if (x94Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = er.b;
                cv9.n(background, x94Var2, drawableState2);
            } else {
                x94 x94Var3 = (x94) this.d;
                if (x94Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = er.b;
                    cv9.n(background, x94Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        pp8 pp8Var = (pp8) this.b;
        if (pp8Var.f == null) {
            pp8Var.a();
        }
        float[] fArr = pp8Var.f;
        pp8 pp8Var2 = (pp8) this.c;
        if (pp8Var2.f == null) {
            pp8Var2.a();
        }
        float[] fArr2 = pp8Var2.f;
        pp8 pp8Var3 = (pp8) this.d;
        if (pp8Var3.f == null) {
            pp8Var3.a();
        }
        float[] fArr3 = pp8Var3.f;
        pp8 pp8Var4 = (pp8) this.e;
        if (pp8Var4.f == null) {
            pp8Var4.a();
        }
        float[] fArr4 = pp8Var4.f;
        for (int i = 0; i < 200; i++) {
            byteBuffer.put((byte) (fArr2[i] * 255.0f));
            byteBuffer.put((byte) (fArr3[i] * 255.0f));
            byteBuffer.put((byte) (fArr4[i] * 255.0f));
            byteBuffer.put((byte) (fArr[i] * 255.0f));
        }
        byteBuffer.position(0);
    }

    public final void d(int i) {
        ArrayList arrayList;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        while (priorityQueue.size() > i) {
            ds9 ds9Var = (ds9) priorityQueue.poll();
            String str = ghe.a;
            int i2 = 0;
            while (true) {
                arrayList = ds9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((es9) this.b).r(ds9Var.b, (te8) arrayList.get(i2));
                ((ArrayDeque) this.c).push((te8) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            ds9 ds9Var2 = (ds9) this.f;
            if (ds9Var2 != null && ds9Var2.b == ds9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(ds9Var);
        }
    }

    public final die e(wi4 wi4Var) {
        t63 b = ((md7) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        o25[] o25VarArr = (o25[]) b.b;
        o25[] l = l(o25VarArr);
        o25[] o25VarArr2 = (o25[]) b.c;
        o25[] l2 = l(o25VarArr2);
        v43 v43Var = o25.k;
        Arrays.sort(l, v43Var);
        Arrays.sort(l2, v43Var);
        int length = o25VarArr.length + o25VarArr2.length;
        this.f = wi4Var;
        o35 o35Var = (o35) this.e;
        if (o35Var != null && Arrays.equals(l, o35Var.a) && Arrays.equals(l2, ((o35) this.e).b) && hashMap.equals(((o35) this.e).c) && ((n35) this.c).equals(((o35) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        x94 x94Var = (x94) this.e;
        if (x94Var != null) {
            return (ColorStateList) x94Var.d;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        x94 x94Var = (x94) this.e;
        if (x94Var != null) {
            return (PorterDuff.Mode) x94Var.e;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = lj9.z;
        sh8 T = sh8.T(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) T.c;
        View view2 = (View) this.b;
        sne.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) T.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                er erVar = (er) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (erVar) {
                    try {
                        i2 = erVar.a.i(context2, i3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                kne.f(view, T.H(1));
            }
            if (typedArray.hasValue(2)) {
                kne.g(view, tx3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            T.X();
        }
    }

    public final void i() {
        this.a = -1;
        n(null);
        b();
    }

    public final void j(int i) {
        ColorStateList colorStateList;
        this.a = i;
        er erVar = (er) this.c;
        if (erVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (erVar) {
                colorStateList = erVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final die k(o25[] o25VarArr, o25[] o25VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (o25 o25Var : o25VarArr) {
            hashMap2.put(Integer.valueOf(o25Var.b), (String) hashMap.get(Integer.valueOf(o25Var.b)));
        }
        for (o25 o25Var2 : o25VarArr2) {
            hashMap2.put(Integer.valueOf(o25Var2.b), (String) hashMap.get(Integer.valueOf(o25Var2.b)));
        }
        this.a++;
        o35 b = o35.b(o25VarArr, o25VarArr2, hashMap2, (String) this.d, (n35) this.c, (o35) this.e);
        this.e = b;
        die dieVar = new die();
        dieVar.c = b;
        dieVar.a = z;
        dieVar.b = i;
        return dieVar;
    }

    public final o25[] l(o25[] o25VarArr) {
        o25[] o25VarArr2 = (o25[]) o25VarArr.clone();
        if (((o35) this.e) != null) {
            for (int i = 0; i < o25VarArr2.length; i++) {
                o35 o35Var = (o35) this.e;
                o25 o25Var = o25VarArr2[i];
                o25 c = o35Var.c(o25Var.a, o25Var.c);
                if (c != null && c.c(o25VarArr2[i])) {
                    o25VarArr2[i] = c;
                }
            }
        }
        return o25VarArr2;
    }

    public final void m(Runnable runnable) {
        a1c a1cVar = (a1c) this.b;
        if (a1cVar.a.getLooper().getThread().isAlive()) {
            a1cVar.f(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            x94 x94Var = (x94) this.d;
            if (x94Var == null) {
                x94Var = new x94();
                this.d = x94Var;
            }
            x94Var.d = colorStateList;
            x94Var.c = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        i4h.q(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        x94 x94Var = (x94) this.e;
        if (x94Var == null) {
            x94Var = new x94();
            this.e = x94Var;
        }
        x94Var.d = colorStateList;
        x94Var.c = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        x94 x94Var = (x94) this.e;
        if (x94Var == null) {
            x94Var = new x94();
            this.e = x94Var;
        }
        x94Var.e = mode;
        x94Var.b = true;
        b();
    }

    public final boolean r() {
        return ((pp8) this.b).b() && ((pp8) this.c).b() && ((pp8) this.d).b() && ((pp8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f8, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final die s(int i) {
        wi4 wi4Var;
        t63 t63Var;
        String str;
        String str2;
        String str3;
        md7 md7Var = (md7) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = md7Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            o35 o35Var = (o35) this.e;
            if (o35Var != null && o35Var.a.length == 0 && o35Var.b.length == 0) {
                return null;
            }
            return k(new o25[0], new o25[0], new HashMap(), true, 0);
        }
        wi4 d = md7Var.d();
        if (((o35) this.e) == null || i == 2 || d == null || (wi4Var = (wi4) this.f) == null || !d.a.equals(wi4Var.a)) {
            o35 o35Var2 = (o35) this.e;
            if (o35Var2 != null && d == null && i == 0 && ((n35) this.c).equals(o35Var2.d)) {
                long[] a = md7Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = md7Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                o35 o35Var3 = (o35) this.e;
                o25[] o25VarArr = o35Var3.a;
                o25[] o25VarArr2 = o35Var3.b;
                long[] jArr = new long[o25VarArr.length + o25VarArr2.length];
                int length = o25VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = o25VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = o25VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = o25VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        t63 b = md7Var.b("generation_modified > ?", new String[]{Long.toString(((wi4) this.f).b)});
        o25[] o25VarArr3 = (o25[]) b.c;
        o25[] o25VarArr4 = (o25[]) b.b;
        long[] a3 = md7Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = md7Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[o25VarArr4.length + o25VarArr3.length];
        int length3 = o25VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = o25VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = o25VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = o25VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            md7 md7Var2 = md7Var;
            if (((o35) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            md7Var = md7Var2;
        }
        md7 md7Var3 = md7Var;
        if (i10 > Math.max(500, copyOf2.length / 4)) {
            return e(d);
        }
        if (i10 > 0) {
            long[] copyOf3 = Arrays.copyOf(jArr2, i10);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (long j2 : copyOf3) {
                ((j2 >>> 32) != 0 ? arrayList2 : arrayList).add(Integer.toString((int) j2));
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            HashMap hashMap = new HashMap();
            int i11 = 0;
            while (true) {
                str = ")";
                str2 = ",";
                str3 = "_id IN (";
                if (i11 >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList5 = arrayList4;
                int i12 = i11 + 500;
                md7Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            md7 md7Var4 = md7Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                md7Var4 = md7Var4;
                md7Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            t63Var = new t63(arrayList3.toArray(new o25[0]), arrayList6.toArray(new o25[0]), (Object) hashMap, (byte) 10);
        } else {
            t63Var = null;
        }
        o25[] o25VarArr5 = t63Var != null ? (o25[]) t63Var.b : null;
        if (o25VarArr5 != null && o25VarArr5.length != 0) {
            o25[] o25VarArr6 = (o25[]) Arrays.copyOf(o25VarArr4, o25VarArr4.length + o25VarArr5.length);
            System.arraycopy(o25VarArr5, 0, o25VarArr6, o25VarArr4.length, o25VarArr5.length);
            o25VarArr4 = o25VarArr6;
        }
        o25[] o25VarArr7 = t63Var != null ? (o25[]) t63Var.c : null;
        if (o25VarArr7 != null && o25VarArr7.length != 0) {
            o25[] o25VarArr8 = (o25[]) Arrays.copyOf(o25VarArr3, o25VarArr3.length + o25VarArr7.length);
            System.arraycopy(o25VarArr7, 0, o25VarArr8, o25VarArr3.length, o25VarArr7.length);
            o25VarArr3 = o25VarArr8;
        }
        o25[] a5 = xlf.a(((o35) this.e).a, o25VarArr4, copyOf2);
        o25[] a6 = xlf.a(((o35) this.e).b, o25VarArr3, copyOf2);
        int length6 = o25VarArr4.length + o25VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((o35) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (t63Var != null) {
            hashMap2.putAll((HashMap) t63Var.d);
        }
        o35 o35Var4 = (o35) this.e;
        if (a5 != o35Var4.a || a6 != o35Var4.b || !hashMap2.equals(o35Var4.c) || !((n35) this.c).equals(((o35) this.e).d)) {
            return k(a5, a6, hashMap2, false, length6);
        }
        return null;
    }

    public final void t(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (obj2.equals(obj)) {
            return;
        }
        td4 td4Var = ((jd4) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        td4Var.B1();
        td4Var.l.h.b(40, intValue, 0).b();
        td4Var.m.e(21, new uf(intValue, (byte) 5));
    }

    public t35(md7 md7Var, n35 n35Var, String str) {
        this.b = md7Var;
        this.c = n35Var;
        this.d = str;
    }

    public t35(es9 es9Var) {
        this.b = es9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public t35(Object obj, Looper looper, Looper looper2, y0c y0cVar, jd4 jd4Var) {
        this.b = y0cVar.a(looper, null);
        this.c = y0cVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = jd4Var;
    }

    public t35(int[] iArr, w5e[] w5eVarArr, int[] iArr2, int[][][] iArr3, w5e w5eVar) {
        this.b = iArr;
        this.c = w5eVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = w5eVar;
        this.a = iArr.length;
    }

    public t35(View view) {
        this.a = -1;
        this.b = view;
        this.c = er.a();
    }
}
