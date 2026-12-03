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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class jx4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public jx4() {
        this.b = new zd8();
        this.c = new zd8();
        this.d = new zd8();
        this.e = new zd8();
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
    public final void a(long j, d38 d38Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                cg9 cg9Var = (cg9) priorityQueue.peek();
                String str = hic.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            d38 d38Var2 = arrayDeque2.isEmpty() ? new d38() : (d38) arrayDeque2.pop();
            d38Var2.K(d38Var.a());
            System.arraycopy(d38Var.a, d38Var.b, d38Var2.a, 0, d38Var2.a());
            cg9 cg9Var2 = (cg9) this.f;
            if (cg9Var2 != null && j == cg9Var2.b) {
                cg9Var2.a.add(d38Var2);
                return;
            }
            cg9 cg9Var3 = arrayDeque.isEmpty() ? new cg9() : (cg9) arrayDeque.pop();
            ArrayList arrayList = cg9Var3.a;
            w2f.f(j != -9223372036854775807L);
            w2f.p(arrayList.isEmpty());
            cg9Var3.b = j;
            arrayList.add(d38Var2);
            priorityQueue.add(cg9Var3);
            this.f = cg9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((dg9) this.b).q(j, d38Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((f54) this.d) != null) {
                f54 f54Var = (f54) this.f;
                if (f54Var == null) {
                    f54Var = new f54();
                    this.f = f54Var;
                }
                f54Var.c = null;
                f54Var.b = false;
                f54Var.d = null;
                f54Var.a = false;
                WeakHashMap weakHashMap = knc.a;
                ColorStateList c = cnc.c(view);
                if (c != null) {
                    f54Var.b = true;
                    f54Var.c = c;
                }
                PorterDuff.Mode d = cnc.d(view);
                if (d != null) {
                    f54Var.a = true;
                    f54Var.d = d;
                }
                if (f54Var.b || f54Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = rp.b;
                    gj9.n(background, f54Var, drawableState);
                    return;
                }
            }
            f54 f54Var2 = (f54) this.e;
            if (f54Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = rp.b;
                gj9.n(background, f54Var2, drawableState2);
            } else {
                f54 f54Var3 = (f54) this.d;
                if (f54Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = rp.b;
                    gj9.n(background, f54Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        zd8 zd8Var = (zd8) this.b;
        if (zd8Var.f == null) {
            zd8Var.a();
        }
        float[] fArr = zd8Var.f;
        zd8 zd8Var2 = (zd8) this.c;
        if (zd8Var2.f == null) {
            zd8Var2.a();
        }
        float[] fArr2 = zd8Var2.f;
        zd8 zd8Var3 = (zd8) this.d;
        if (zd8Var3.f == null) {
            zd8Var3.a();
        }
        float[] fArr3 = zd8Var3.f;
        zd8 zd8Var4 = (zd8) this.e;
        if (zd8Var4.f == null) {
            zd8Var4.a();
        }
        float[] fArr4 = zd8Var4.f;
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
            cg9 cg9Var = (cg9) priorityQueue.poll();
            String str = hic.a;
            int i2 = 0;
            while (true) {
                arrayList = cg9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((dg9) this.b).q(cg9Var.b, (d38) arrayList.get(i2));
                ((ArrayDeque) this.c).push((d38) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            cg9 cg9Var2 = (cg9) this.f;
            if (cg9Var2 != null && cg9Var2.b == cg9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(cg9Var);
        }
    }

    public final djc e(ed4 ed4Var) {
        no3 b = ((h47) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        ew4[] ew4VarArr = (ew4[]) b.b;
        ew4[] l = l(ew4VarArr);
        ew4[] ew4VarArr2 = (ew4[]) b.c;
        ew4[] l2 = l(ew4VarArr2);
        b23 b23Var = ew4.k;
        Arrays.sort(l, b23Var);
        Arrays.sort(l2, b23Var);
        int length = ew4VarArr.length + ew4VarArr2.length;
        this.f = ed4Var;
        ex4 ex4Var = (ex4) this.e;
        if (ex4Var != null && Arrays.equals(l, ex4Var.a) && Arrays.equals(l2, ((ex4) this.e).b) && hashMap.equals(((ex4) this.e).c) && ((dx4) this.c).equals(((ex4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        f54 f54Var = (f54) this.e;
        if (f54Var != null) {
            return (ColorStateList) f54Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        f54 f54Var = (f54) this.e;
        if (f54Var != null) {
            return (PorterDuff.Mode) f54Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = g79.z;
        ys9 v = ys9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        knc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                rp rpVar = (rp) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (rpVar) {
                    try {
                        i2 = rpVar.a.i(context2, i3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                cnc.f(view, v.n(1));
            }
            if (typedArray.hasValue(2)) {
                cnc.g(view, dt3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            v.y();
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
        rp rpVar = (rp) this.c;
        if (rpVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (rpVar) {
                colorStateList = rpVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final djc k(ew4[] ew4VarArr, ew4[] ew4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (ew4 ew4Var : ew4VarArr) {
            hashMap2.put(Integer.valueOf(ew4Var.b), (String) hashMap.get(Integer.valueOf(ew4Var.b)));
        }
        for (ew4 ew4Var2 : ew4VarArr2) {
            hashMap2.put(Integer.valueOf(ew4Var2.b), (String) hashMap.get(Integer.valueOf(ew4Var2.b)));
        }
        this.a++;
        ex4 b = ex4.b(ew4VarArr, ew4VarArr2, hashMap2, (String) this.d, (dx4) this.c, (ex4) this.e);
        this.e = b;
        djc djcVar = new djc();
        djcVar.c = b;
        djcVar.a = z;
        djcVar.b = i;
        return djcVar;
    }

    public final ew4[] l(ew4[] ew4VarArr) {
        ew4[] ew4VarArr2 = (ew4[]) ew4VarArr.clone();
        if (((ex4) this.e) != null) {
            for (int i = 0; i < ew4VarArr2.length; i++) {
                ex4 ex4Var = (ex4) this.e;
                ew4 ew4Var = ew4VarArr2[i];
                ew4 c = ex4Var.c(ew4Var.a, ew4Var.c);
                if (c != null && c.c(ew4VarArr2[i])) {
                    ew4VarArr2[i] = c;
                }
            }
        }
        return ew4VarArr2;
    }

    public final void m(Runnable runnable) {
        tmb tmbVar = (tmb) this.b;
        if (tmbVar.a.getLooper().getThread().isAlive()) {
            tmbVar.e(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            f54 f54Var = (f54) this.d;
            if (f54Var == null) {
                f54Var = new f54();
                this.d = f54Var;
            }
            f54Var.c = colorStateList;
            f54Var.b = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        w2f.p(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        f54 f54Var = (f54) this.e;
        if (f54Var == null) {
            f54Var = new f54();
            this.e = f54Var;
        }
        f54Var.c = colorStateList;
        f54Var.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        f54 f54Var = (f54) this.e;
        if (f54Var == null) {
            f54Var = new f54();
            this.e = f54Var;
        }
        f54Var.d = mode;
        f54Var.a = true;
        b();
    }

    public final boolean r() {
        return ((zd8) this.b).b() && ((zd8) this.c).b() && ((zd8) this.d).b() && ((zd8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f7, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final djc s(int i) {
        ed4 ed4Var;
        no3 no3Var;
        String str;
        String str2;
        String str3;
        h47 h47Var = (h47) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = h47Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            ex4 ex4Var = (ex4) this.e;
            if (ex4Var != null && ex4Var.a.length == 0 && ex4Var.b.length == 0) {
                return null;
            }
            return k(new ew4[0], new ew4[0], new HashMap(), true, 0);
        }
        ed4 d = h47Var.d();
        if (((ex4) this.e) == null || i == 2 || d == null || (ed4Var = (ed4) this.f) == null || !d.a.equals(ed4Var.a)) {
            ex4 ex4Var2 = (ex4) this.e;
            if (ex4Var2 != null && d == null && i == 0 && ((dx4) this.c).equals(ex4Var2.d)) {
                long[] a = h47Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = h47Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                ex4 ex4Var3 = (ex4) this.e;
                ew4[] ew4VarArr = ex4Var3.a;
                ew4[] ew4VarArr2 = ex4Var3.b;
                long[] jArr = new long[ew4VarArr.length + ew4VarArr2.length];
                int length = ew4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = ew4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = ew4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = ew4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        no3 b = h47Var.b("generation_modified > ?", new String[]{Long.toString(((ed4) this.f).b)});
        ew4[] ew4VarArr3 = (ew4[]) b.c;
        ew4[] ew4VarArr4 = (ew4[]) b.b;
        long[] a3 = h47Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = h47Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[ew4VarArr4.length + ew4VarArr3.length];
        int length3 = ew4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = ew4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = ew4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = ew4VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            h47 h47Var2 = h47Var;
            if (((ex4) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            h47Var = h47Var2;
        }
        h47 h47Var3 = h47Var;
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
                h47Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            h47 h47Var4 = h47Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                h47Var4 = h47Var4;
                h47Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            no3Var = new no3(arrayList3.toArray(new ew4[0]), arrayList6.toArray(new ew4[0]), (Object) hashMap, (byte) 5);
        } else {
            no3Var = null;
        }
        ew4[] ew4VarArr5 = no3Var != null ? (ew4[]) no3Var.b : null;
        if (ew4VarArr5 != null && ew4VarArr5.length != 0) {
            ew4[] ew4VarArr6 = (ew4[]) Arrays.copyOf(ew4VarArr4, ew4VarArr4.length + ew4VarArr5.length);
            System.arraycopy(ew4VarArr5, 0, ew4VarArr6, ew4VarArr4.length, ew4VarArr5.length);
            ew4VarArr4 = ew4VarArr6;
        }
        ew4[] ew4VarArr7 = no3Var != null ? (ew4[]) no3Var.c : null;
        if (ew4VarArr7 != null && ew4VarArr7.length != 0) {
            ew4[] ew4VarArr8 = (ew4[]) Arrays.copyOf(ew4VarArr3, ew4VarArr3.length + ew4VarArr7.length);
            System.arraycopy(ew4VarArr7, 0, ew4VarArr8, ew4VarArr3.length, ew4VarArr7.length);
            ew4VarArr3 = ew4VarArr8;
        }
        ew4[] a5 = ild.a(((ex4) this.e).a, ew4VarArr4, copyOf2);
        ew4[] a6 = ild.a(((ex4) this.e).b, ew4VarArr3, copyOf2);
        int length6 = ew4VarArr4.length + ew4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((ex4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (no3Var != null) {
            hashMap2.putAll((HashMap) no3Var.d);
        }
        ex4 ex4Var4 = (ex4) this.e;
        if (a5 != ex4Var4.a || a6 != ex4Var4.b || !hashMap2.equals(ex4Var4.c) || !((dx4) this.c).equals(((ex4) this.e).d)) {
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
        t84 t84Var = ((k84) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        t84Var.y1();
        t84Var.l.h.b(40, intValue, 0).b();
        t84Var.m.e(21, new fe(intValue, (byte) 4));
    }

    public jx4(h47 h47Var, dx4 dx4Var, String str) {
        this.b = h47Var;
        this.c = dx4Var;
        this.d = str;
    }

    public jx4(dg9 dg9Var) {
        this.b = dg9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public jx4(Object obj, Looper looper, Looper looper2, rmb rmbVar, k84 k84Var) {
        this.b = rmbVar.a(looper, null);
        this.c = rmbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = k84Var;
    }

    public jx4(int[] iArr, s7c[] s7cVarArr, int[] iArr2, int[][][] iArr3, s7c s7cVar) {
        this.b = iArr;
        this.c = s7cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = s7cVar;
        this.a = iArr.length;
    }

    public jx4(View view) {
        this.a = -1;
        this.b = view;
        this.c = rp.a();
    }
}
