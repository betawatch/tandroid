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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class oy4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public oy4() {
        this.b = new lh8();
        this.c = new lh8();
        this.d = new lh8();
        this.e = new lh8();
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
    public final void a(long j, p68 p68Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                oj9 oj9Var = (oj9) priorityQueue.peek();
                String str = gmc.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            p68 p68Var2 = arrayDeque2.isEmpty() ? new p68() : (p68) arrayDeque2.pop();
            p68Var2.K(p68Var.a());
            System.arraycopy(p68Var.a, p68Var.b, p68Var2.a, 0, p68Var2.a());
            oj9 oj9Var2 = (oj9) this.f;
            if (oj9Var2 != null && j == oj9Var2.b) {
                oj9Var2.a.add(p68Var2);
                return;
            }
            oj9 oj9Var3 = arrayDeque.isEmpty() ? new oj9() : (oj9) arrayDeque.pop();
            ArrayList arrayList = oj9Var3.a;
            a7f.f(j != -9223372036854775807L);
            a7f.p(arrayList.isEmpty());
            oj9Var3.b = j;
            arrayList.add(p68Var2);
            priorityQueue.add(oj9Var3);
            this.f = oj9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((pj9) this.b).v(j, p68Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((a64) this.d) != null) {
                a64 a64Var = (a64) this.f;
                if (a64Var == null) {
                    a64Var = new a64();
                    this.f = a64Var;
                }
                a64Var.c = null;
                a64Var.b = false;
                a64Var.d = null;
                a64Var.a = false;
                WeakHashMap weakHashMap = jrc.a;
                ColorStateList c = brc.c(view);
                if (c != null) {
                    a64Var.b = true;
                    a64Var.c = c;
                }
                PorterDuff.Mode d = brc.d(view);
                if (d != null) {
                    a64Var.a = true;
                    a64Var.d = d;
                }
                if (a64Var.b || a64Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = fq.b;
                    mm9.n(background, a64Var, drawableState);
                    return;
                }
            }
            a64 a64Var2 = (a64) this.e;
            if (a64Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = fq.b;
                mm9.n(background, a64Var2, drawableState2);
            } else {
                a64 a64Var3 = (a64) this.d;
                if (a64Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = fq.b;
                    mm9.n(background, a64Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        lh8 lh8Var = (lh8) this.b;
        if (lh8Var.f == null) {
            lh8Var.a();
        }
        float[] fArr = lh8Var.f;
        lh8 lh8Var2 = (lh8) this.c;
        if (lh8Var2.f == null) {
            lh8Var2.a();
        }
        float[] fArr2 = lh8Var2.f;
        lh8 lh8Var3 = (lh8) this.d;
        if (lh8Var3.f == null) {
            lh8Var3.a();
        }
        float[] fArr3 = lh8Var3.f;
        lh8 lh8Var4 = (lh8) this.e;
        if (lh8Var4.f == null) {
            lh8Var4.a();
        }
        float[] fArr4 = lh8Var4.f;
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
            oj9 oj9Var = (oj9) priorityQueue.poll();
            String str = gmc.a;
            int i2 = 0;
            while (true) {
                arrayList = oj9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((pj9) this.b).v(oj9Var.b, (p68) arrayList.get(i2));
                ((ArrayDeque) this.c).push((p68) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            oj9 oj9Var2 = (oj9) this.f;
            if (oj9Var2 != null && oj9Var2.b == oj9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(oj9Var);
        }
    }

    public final dnc e(je4 je4Var) {
        jp3 b = ((l67) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        ix4[] ix4VarArr = (ix4[]) b.b;
        ix4[] l = l(ix4VarArr);
        ix4[] ix4VarArr2 = (ix4[]) b.c;
        ix4[] l2 = l(ix4VarArr2);
        v23 v23Var = ix4.k;
        Arrays.sort(l, v23Var);
        Arrays.sort(l2, v23Var);
        int length = ix4VarArr.length + ix4VarArr2.length;
        this.f = je4Var;
        jy4 jy4Var = (jy4) this.e;
        if (jy4Var != null && Arrays.equals(l, jy4Var.a) && Arrays.equals(l2, ((jy4) this.e).b) && hashMap.equals(((jy4) this.e).c) && ((iy4) this.c).equals(((jy4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        a64 a64Var = (a64) this.e;
        if (a64Var != null) {
            return (ColorStateList) a64Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        a64 a64Var = (a64) this.e;
        if (a64Var != null) {
            return (PorterDuff.Mode) a64Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = va9.z;
        ym9 v = ym9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        jrc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                fq fqVar = (fq) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (fqVar) {
                    try {
                        i2 = fqVar.a.i(context2, i3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                brc.f(view, v.m(1));
            }
            if (typedArray.hasValue(2)) {
                brc.g(view, zt3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            v.z();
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
        fq fqVar = (fq) this.c;
        if (fqVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (fqVar) {
                colorStateList = fqVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final dnc k(ix4[] ix4VarArr, ix4[] ix4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (ix4 ix4Var : ix4VarArr) {
            hashMap2.put(Integer.valueOf(ix4Var.b), (String) hashMap.get(Integer.valueOf(ix4Var.b)));
        }
        for (ix4 ix4Var2 : ix4VarArr2) {
            hashMap2.put(Integer.valueOf(ix4Var2.b), (String) hashMap.get(Integer.valueOf(ix4Var2.b)));
        }
        this.a++;
        jy4 b = jy4.b(ix4VarArr, ix4VarArr2, hashMap2, (String) this.d, (iy4) this.c, (jy4) this.e);
        this.e = b;
        dnc dncVar = new dnc();
        dncVar.c = b;
        dncVar.a = z;
        dncVar.b = i;
        return dncVar;
    }

    public final ix4[] l(ix4[] ix4VarArr) {
        ix4[] ix4VarArr2 = (ix4[]) ix4VarArr.clone();
        if (((jy4) this.e) != null) {
            for (int i = 0; i < ix4VarArr2.length; i++) {
                jy4 jy4Var = (jy4) this.e;
                ix4 ix4Var = ix4VarArr2[i];
                ix4 c = jy4Var.c(ix4Var.a, ix4Var.c);
                if (c != null && c.c(ix4VarArr2[i])) {
                    ix4VarArr2[i] = c;
                }
            }
        }
        return ix4VarArr2;
    }

    public final void m(Runnable runnable) {
        rqb rqbVar = (rqb) this.b;
        if (rqbVar.a.getLooper().getThread().isAlive()) {
            rqbVar.e(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            a64 a64Var = (a64) this.d;
            if (a64Var == null) {
                a64Var = new a64();
                this.d = a64Var;
            }
            a64Var.c = colorStateList;
            a64Var.b = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        a7f.p(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        a64 a64Var = (a64) this.e;
        if (a64Var == null) {
            a64Var = new a64();
            this.e = a64Var;
        }
        a64Var.c = colorStateList;
        a64Var.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        a64 a64Var = (a64) this.e;
        if (a64Var == null) {
            a64Var = new a64();
            this.e = a64Var;
        }
        a64Var.d = mode;
        a64Var.a = true;
        b();
    }

    public final boolean r() {
        return ((lh8) this.b).b() && ((lh8) this.c).b() && ((lh8) this.d).b() && ((lh8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f7, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dnc s(int i) {
        je4 je4Var;
        jp3 jp3Var;
        String str;
        String str2;
        String str3;
        l67 l67Var = (l67) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = l67Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            jy4 jy4Var = (jy4) this.e;
            if (jy4Var != null && jy4Var.a.length == 0 && jy4Var.b.length == 0) {
                return null;
            }
            return k(new ix4[0], new ix4[0], new HashMap(), true, 0);
        }
        je4 d = l67Var.d();
        if (((jy4) this.e) == null || i == 2 || d == null || (je4Var = (je4) this.f) == null || !d.a.equals(je4Var.a)) {
            jy4 jy4Var2 = (jy4) this.e;
            if (jy4Var2 != null && d == null && i == 0 && ((iy4) this.c).equals(jy4Var2.d)) {
                long[] a = l67Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = l67Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                jy4 jy4Var3 = (jy4) this.e;
                ix4[] ix4VarArr = jy4Var3.a;
                ix4[] ix4VarArr2 = jy4Var3.b;
                long[] jArr = new long[ix4VarArr.length + ix4VarArr2.length];
                int length = ix4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = ix4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = ix4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = ix4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        jp3 b = l67Var.b("generation_modified > ?", new String[]{Long.toString(((je4) this.f).b)});
        ix4[] ix4VarArr3 = (ix4[]) b.c;
        ix4[] ix4VarArr4 = (ix4[]) b.b;
        long[] a3 = l67Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = l67Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[ix4VarArr4.length + ix4VarArr3.length];
        int length3 = ix4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = ix4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = ix4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = ix4VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            l67 l67Var2 = l67Var;
            if (((jy4) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            l67Var = l67Var2;
        }
        l67 l67Var3 = l67Var;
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
                l67Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            l67 l67Var4 = l67Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                l67Var4 = l67Var4;
                l67Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            jp3Var = new jp3(arrayList3.toArray(new ix4[0]), arrayList6.toArray(new ix4[0]), (Object) hashMap, (byte) 5);
        } else {
            jp3Var = null;
        }
        ix4[] ix4VarArr5 = jp3Var != null ? (ix4[]) jp3Var.b : null;
        if (ix4VarArr5 != null && ix4VarArr5.length != 0) {
            ix4[] ix4VarArr6 = (ix4[]) Arrays.copyOf(ix4VarArr4, ix4VarArr4.length + ix4VarArr5.length);
            System.arraycopy(ix4VarArr5, 0, ix4VarArr6, ix4VarArr4.length, ix4VarArr5.length);
            ix4VarArr4 = ix4VarArr6;
        }
        ix4[] ix4VarArr7 = jp3Var != null ? (ix4[]) jp3Var.c : null;
        if (ix4VarArr7 != null && ix4VarArr7.length != 0) {
            ix4[] ix4VarArr8 = (ix4[]) Arrays.copyOf(ix4VarArr3, ix4VarArr3.length + ix4VarArr7.length);
            System.arraycopy(ix4VarArr7, 0, ix4VarArr8, ix4VarArr3.length, ix4VarArr7.length);
            ix4VarArr3 = ix4VarArr8;
        }
        ix4[] a5 = gpd.a(((jy4) this.e).a, ix4VarArr4, copyOf2);
        ix4[] a6 = gpd.a(((jy4) this.e).b, ix4VarArr3, copyOf2);
        int length6 = ix4VarArr4.length + ix4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((jy4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (jp3Var != null) {
            hashMap2.putAll((HashMap) jp3Var.d);
        }
        jy4 jy4Var4 = (jy4) this.e;
        if (a5 != jy4Var4.a || a6 != jy4Var4.b || !hashMap2.equals(jy4Var4.c) || !((iy4) this.c).equals(((jy4) this.e).d)) {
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
        o94 o94Var = ((f94) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        o94Var.y1();
        o94Var.l.h.b(40, intValue, 0).b();
        o94Var.m.e(21, new te(intValue, (byte) 4));
    }

    public oy4(l67 l67Var, iy4 iy4Var, String str) {
        this.b = l67Var;
        this.c = iy4Var;
        this.d = str;
    }

    public oy4(pj9 pj9Var) {
        this.b = pj9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public oy4(Object obj, Looper looper, Looper looper2, pqb pqbVar, f94 f94Var) {
        this.b = pqbVar.a(looper, null);
        this.c = pqbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = f94Var;
    }

    public oy4(int[] iArr, tbc[] tbcVarArr, int[] iArr2, int[][][] iArr3, tbc tbcVar) {
        this.b = iArr;
        this.c = tbcVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = tbcVar;
        this.a = iArr.length;
    }

    public oy4(View view) {
        this.a = -1;
        this.b = view;
        this.c = fq.a();
    }
}
