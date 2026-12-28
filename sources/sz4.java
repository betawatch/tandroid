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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class sz4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public sz4() {
        this.b = new gh8();
        this.c = new gh8();
        this.d = new gh8();
        this.e = new gh8();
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
    public final void a(long j, z68 z68Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                yi9 yi9Var = (yi9) priorityQueue.peek();
                String str = t7f.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            z68 z68Var2 = arrayDeque2.isEmpty() ? new z68() : (z68) arrayDeque2.pop();
            z68Var2.K(z68Var.a());
            System.arraycopy(z68Var.a, z68Var.b, z68Var2.a, 0, z68Var2.a());
            yi9 yi9Var2 = (yi9) this.f;
            if (yi9Var2 != null && j == yi9Var2.b) {
                yi9Var2.a.add(z68Var2);
                return;
            }
            yi9 yi9Var3 = arrayDeque.isEmpty() ? new yi9() : (yi9) arrayDeque.pop();
            ArrayList arrayList = yi9Var3.a;
            evh.f(j != -9223372036854775807L);
            evh.q(arrayList.isEmpty());
            yi9Var3.b = j;
            arrayList.add(z68Var2);
            priorityQueue.add(yi9Var3);
            this.f = yi9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((zi9) this.b).s(j, z68Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((h64) this.d) != null) {
                h64 h64Var = (h64) this.f;
                if (h64Var == null) {
                    h64Var = new h64();
                    this.f = h64Var;
                }
                h64Var.d = null;
                h64Var.c = false;
                h64Var.e = null;
                h64Var.b = false;
                WeakHashMap weakHashMap = fef.a;
                ColorStateList c = xdf.c(view);
                if (c != null) {
                    h64Var.c = true;
                    h64Var.d = c;
                }
                PorterDuff.Mode d = xdf.d(view);
                if (d != null) {
                    h64Var.b = true;
                    h64Var.e = d;
                }
                if (h64Var.c || h64Var.b) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = rq.b;
                    wl9.n(background, h64Var, drawableState);
                    return;
                }
            }
            h64 h64Var2 = (h64) this.e;
            if (h64Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = rq.b;
                wl9.n(background, h64Var2, drawableState2);
            } else {
                h64 h64Var3 = (h64) this.d;
                if (h64Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = rq.b;
                    wl9.n(background, h64Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        gh8 gh8Var = (gh8) this.b;
        if (gh8Var.f == null) {
            gh8Var.a();
        }
        float[] fArr = gh8Var.f;
        gh8 gh8Var2 = (gh8) this.c;
        if (gh8Var2.f == null) {
            gh8Var2.a();
        }
        float[] fArr2 = gh8Var2.f;
        gh8 gh8Var3 = (gh8) this.d;
        if (gh8Var3.f == null) {
            gh8Var3.a();
        }
        float[] fArr3 = gh8Var3.f;
        gh8 gh8Var4 = (gh8) this.e;
        if (gh8Var4.f == null) {
            gh8Var4.a();
        }
        float[] fArr4 = gh8Var4.f;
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
            yi9 yi9Var = (yi9) priorityQueue.poll();
            String str = t7f.a;
            int i2 = 0;
            while (true) {
                arrayList = yi9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((zi9) this.b).s(yi9Var.b, (z68) arrayList.get(i2));
                ((ArrayDeque) this.c).push((z68) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            yi9 yi9Var2 = (yi9) this.f;
            if (yi9Var2 != null && yi9Var2.b == yi9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(yi9Var);
        }
    }

    public final q8f e(df4 df4Var) {
        bl2 b = ((p67) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        oy4[] oy4VarArr = (oy4[]) b.b;
        oy4[] l = l(oy4VarArr);
        oy4[] oy4VarArr2 = (oy4[]) b.c;
        oy4[] l2 = l(oy4VarArr2);
        a23 a23Var = oy4.k;
        Arrays.sort(l, a23Var);
        Arrays.sort(l2, a23Var);
        int length = oy4VarArr.length + oy4VarArr2.length;
        this.f = df4Var;
        nz4 nz4Var = (nz4) this.e;
        if (nz4Var != null && Arrays.equals(l, nz4Var.a) && Arrays.equals(l2, ((nz4) this.e).b) && hashMap.equals(((nz4) this.e).c) && ((mz4) this.c).equals(((nz4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        h64 h64Var = (h64) this.e;
        if (h64Var != null) {
            return (ColorStateList) h64Var.d;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        h64 h64Var = (h64) this.e;
        if (h64Var != null) {
            return (PorterDuff.Mode) h64Var.e;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = ka9.z;
        wa7 L = wa7.L(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) L.c;
        View view2 = (View) this.b;
        fef.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) L.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                rq rqVar = (rq) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (rqVar) {
                    try {
                        i2 = rqVar.a.i(context2, i3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                xdf.f(view, L.x(1));
            }
            if (typedArray.hasValue(2)) {
                xdf.g(view, su3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            L.Q();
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
        rq rqVar = (rq) this.c;
        if (rqVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (rqVar) {
                colorStateList = rqVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final q8f k(oy4[] oy4VarArr, oy4[] oy4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (oy4 oy4Var : oy4VarArr) {
            hashMap2.put(Integer.valueOf(oy4Var.b), (String) hashMap.get(Integer.valueOf(oy4Var.b)));
        }
        for (oy4 oy4Var2 : oy4VarArr2) {
            hashMap2.put(Integer.valueOf(oy4Var2.b), (String) hashMap.get(Integer.valueOf(oy4Var2.b)));
        }
        this.a++;
        nz4 b = nz4.b(oy4VarArr, oy4VarArr2, hashMap2, (String) this.d, (mz4) this.c, (nz4) this.e);
        this.e = b;
        q8f q8fVar = new q8f();
        q8fVar.c = b;
        q8fVar.a = z;
        q8fVar.b = i;
        return q8fVar;
    }

    public final oy4[] l(oy4[] oy4VarArr) {
        oy4[] oy4VarArr2 = (oy4[]) oy4VarArr.clone();
        if (((nz4) this.e) != null) {
            for (int i = 0; i < oy4VarArr2.length; i++) {
                nz4 nz4Var = (nz4) this.e;
                oy4 oy4Var = oy4VarArr2[i];
                oy4 c = nz4Var.c(oy4Var.a, oy4Var.c);
                if (c != null && c.c(oy4VarArr2[i])) {
                    oy4VarArr2[i] = c;
                }
            }
        }
        return oy4VarArr2;
    }

    public final void m(Runnable runnable) {
        cpb cpbVar = (cpb) this.b;
        if (cpbVar.a.getLooper().getThread().isAlive()) {
            cpbVar.f(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            h64 h64Var = (h64) this.d;
            if (h64Var == null) {
                h64Var = new h64();
                this.d = h64Var;
            }
            h64Var.d = colorStateList;
            h64Var.c = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        evh.q(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        h64 h64Var = (h64) this.e;
        if (h64Var == null) {
            h64Var = new h64();
            this.e = h64Var;
        }
        h64Var.d = colorStateList;
        h64Var.c = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        h64 h64Var = (h64) this.e;
        if (h64Var == null) {
            h64Var = new h64();
            this.e = h64Var;
        }
        h64Var.e = mode;
        h64Var.b = true;
        b();
    }

    public final boolean r() {
        return ((gh8) this.b).b() && ((gh8) this.c).b() && ((gh8) this.d).b() && ((gh8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f8, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q8f s(int i) {
        df4 df4Var;
        bl2 bl2Var;
        String str;
        String str2;
        String str3;
        p67 p67Var = (p67) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = p67Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            nz4 nz4Var = (nz4) this.e;
            if (nz4Var != null && nz4Var.a.length == 0 && nz4Var.b.length == 0) {
                return null;
            }
            return k(new oy4[0], new oy4[0], new HashMap(), true, 0);
        }
        df4 d = p67Var.d();
        if (((nz4) this.e) == null || i == 2 || d == null || (df4Var = (df4) this.f) == null || !d.a.equals(df4Var.a)) {
            nz4 nz4Var2 = (nz4) this.e;
            if (nz4Var2 != null && d == null && i == 0 && ((mz4) this.c).equals(nz4Var2.d)) {
                long[] a = p67Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = p67Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                nz4 nz4Var3 = (nz4) this.e;
                oy4[] oy4VarArr = nz4Var3.a;
                oy4[] oy4VarArr2 = nz4Var3.b;
                long[] jArr = new long[oy4VarArr.length + oy4VarArr2.length];
                int length = oy4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = oy4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = oy4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = oy4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        bl2 b = p67Var.b("generation_modified > ?", new String[]{Long.toString(((df4) this.f).b)});
        oy4[] oy4VarArr3 = (oy4[]) b.c;
        oy4[] oy4VarArr4 = (oy4[]) b.b;
        long[] a3 = p67Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = p67Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[oy4VarArr4.length + oy4VarArr3.length];
        int length3 = oy4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = oy4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = oy4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = oy4VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            p67 p67Var2 = p67Var;
            if (((nz4) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            p67Var = p67Var2;
        }
        p67 p67Var3 = p67Var;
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
                p67Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            p67 p67Var4 = p67Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                p67Var4 = p67Var4;
                p67Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            bl2Var = new bl2(arrayList3.toArray(new oy4[0]), arrayList6.toArray(new oy4[0]), (Object) hashMap, (byte) 13);
        } else {
            bl2Var = null;
        }
        oy4[] oy4VarArr5 = bl2Var != null ? (oy4[]) bl2Var.b : null;
        if (oy4VarArr5 != null && oy4VarArr5.length != 0) {
            oy4[] oy4VarArr6 = (oy4[]) Arrays.copyOf(oy4VarArr4, oy4VarArr4.length + oy4VarArr5.length);
            System.arraycopy(oy4VarArr5, 0, oy4VarArr6, oy4VarArr4.length, oy4VarArr5.length);
            oy4VarArr4 = oy4VarArr6;
        }
        oy4[] oy4VarArr7 = bl2Var != null ? (oy4[]) bl2Var.c : null;
        if (oy4VarArr7 != null && oy4VarArr7.length != 0) {
            oy4[] oy4VarArr8 = (oy4[]) Arrays.copyOf(oy4VarArr3, oy4VarArr3.length + oy4VarArr7.length);
            System.arraycopy(oy4VarArr7, 0, oy4VarArr8, oy4VarArr3.length, oy4VarArr7.length);
            oy4VarArr3 = oy4VarArr8;
        }
        oy4[] a5 = gcg.a(((nz4) this.e).a, oy4VarArr4, copyOf2);
        oy4[] a6 = gcg.a(((nz4) this.e).b, oy4VarArr3, copyOf2);
        int length6 = oy4VarArr4.length + oy4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((nz4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (bl2Var != null) {
            hashMap2.putAll((HashMap) bl2Var.d);
        }
        nz4 nz4Var4 = (nz4) this.e;
        if (a5 != nz4Var4.a || a6 != nz4Var4.b || !hashMap2.equals(nz4Var4.c) || !((mz4) this.c).equals(((nz4) this.e).d)) {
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
        ea4 ea4Var = ((u94) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        ea4Var.B1();
        ea4Var.l.h.b(40, intValue, 0).b();
        ea4Var.m.e(21, new xf(intValue, (byte) 5));
    }

    public sz4(p67 p67Var, mz4 mz4Var, String str) {
        this.b = p67Var;
        this.c = mz4Var;
        this.d = str;
    }

    public sz4(zi9 zi9Var) {
        this.b = zi9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public sz4(Object obj, Looper looper, Looper looper2, apb apbVar, u94 u94Var) {
        this.b = apbVar.a(looper, null);
        this.c = apbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = u94Var;
    }

    public sz4(int[] iArr, xwe[] xweVarArr, int[] iArr2, int[][][] iArr3, xwe xweVar) {
        this.b = iArr;
        this.c = xweVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = xweVar;
        this.a = iArr.length;
    }

    public sz4(View view) {
        this.a = -1;
        this.b = view;
        this.c = rq.a();
    }
}
