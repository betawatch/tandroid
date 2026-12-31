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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dx4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public dx4() {
        this.b = new de8();
        this.c = new de8();
        this.d = new de8();
        this.e = new de8();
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
    public final void a(long j, h48 h48Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                gf9 gf9Var = (gf9) priorityQueue.peek();
                String str = pjf.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            h48 h48Var2 = arrayDeque2.isEmpty() ? new h48() : (h48) arrayDeque2.pop();
            h48Var2.K(h48Var.a());
            System.arraycopy(h48Var.a, h48Var.b, h48Var2.a, 0, h48Var2.a());
            gf9 gf9Var2 = (gf9) this.f;
            if (gf9Var2 != null && j == gf9Var2.b) {
                gf9Var2.a.add(h48Var2);
                return;
            }
            gf9 gf9Var3 = arrayDeque.isEmpty() ? new gf9() : (gf9) arrayDeque.pop();
            ArrayList arrayList = gf9Var3.a;
            a7i.f(j != -9223372036854775807L);
            a7i.q(arrayList.isEmpty());
            gf9Var3.b = j;
            arrayList.add(h48Var2);
            priorityQueue.add(gf9Var3);
            this.f = gf9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((hf9) this.b).s(j, h48Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((k44) this.d) != null) {
                k44 k44Var = (k44) this.f;
                if (k44Var == null) {
                    k44Var = new k44();
                    this.f = k44Var;
                }
                k44Var.d = null;
                k44Var.c = false;
                k44Var.e = null;
                k44Var.b = false;
                WeakHashMap weakHashMap = fqf.a;
                ColorStateList c = xpf.c(view);
                if (c != null) {
                    k44Var.c = true;
                    k44Var.d = c;
                }
                PorterDuff.Mode d = xpf.d(view);
                if (d != null) {
                    k44Var.b = true;
                    k44Var.e = d;
                }
                if (k44Var.c || k44Var.b) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = tq.b;
                    ci9.n(background, k44Var, drawableState);
                    return;
                }
            }
            k44 k44Var2 = (k44) this.e;
            if (k44Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = tq.b;
                ci9.n(background, k44Var2, drawableState2);
            } else {
                k44 k44Var3 = (k44) this.d;
                if (k44Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = tq.b;
                    ci9.n(background, k44Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        de8 de8Var = (de8) this.b;
        if (de8Var.f == null) {
            de8Var.a();
        }
        float[] fArr = de8Var.f;
        de8 de8Var2 = (de8) this.c;
        if (de8Var2.f == null) {
            de8Var2.a();
        }
        float[] fArr2 = de8Var2.f;
        de8 de8Var3 = (de8) this.d;
        if (de8Var3.f == null) {
            de8Var3.a();
        }
        float[] fArr3 = de8Var3.f;
        de8 de8Var4 = (de8) this.e;
        if (de8Var4.f == null) {
            de8Var4.a();
        }
        float[] fArr4 = de8Var4.f;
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
            gf9 gf9Var = (gf9) priorityQueue.poll();
            String str = pjf.a;
            int i2 = 0;
            while (true) {
                arrayList = gf9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((hf9) this.b).s(gf9Var.b, (h48) arrayList.get(i2));
                ((ArrayDeque) this.c).push((h48) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            gf9 gf9Var2 = (gf9) this.f;
            if (gf9Var2 != null && gf9Var2.b == gf9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(gf9Var);
        }
    }

    public final lkf e(bd4 bd4Var) {
        oh2 b = ((z37) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        zv4[] zv4VarArr = (zv4[]) b.b;
        zv4[] l = l(zv4VarArr);
        zv4[] zv4VarArr2 = (zv4[]) b.c;
        zv4[] l2 = l(zv4VarArr2);
        m03 m03Var = zv4.k;
        Arrays.sort(l, m03Var);
        Arrays.sort(l2, m03Var);
        int length = zv4VarArr.length + zv4VarArr2.length;
        this.f = bd4Var;
        yw4 yw4Var = (yw4) this.e;
        if (yw4Var != null && Arrays.equals(l, yw4Var.a) && Arrays.equals(l2, ((yw4) this.e).b) && hashMap.equals(((yw4) this.e).c) && ((xw4) this.c).equals(((yw4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        k44 k44Var = (k44) this.e;
        if (k44Var != null) {
            return (ColorStateList) k44Var.d;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        k44 k44Var = (k44) this.e;
        if (k44Var != null) {
            return (PorterDuff.Mode) k44Var.e;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = v69.z;
        c27 I = c27.I(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) I.c;
        View view2 = (View) this.b;
        fqf.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) I.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                tq tqVar = (tq) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (tqVar) {
                    try {
                        i2 = tqVar.a.i(context2, i3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                xpf.f(view, I.A(1));
            }
            if (typedArray.hasValue(2)) {
                xpf.g(view, dt3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            I.N();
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
        tq tqVar = (tq) this.c;
        if (tqVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (tqVar) {
                colorStateList = tqVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final lkf k(zv4[] zv4VarArr, zv4[] zv4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (zv4 zv4Var : zv4VarArr) {
            hashMap2.put(Integer.valueOf(zv4Var.b), (String) hashMap.get(Integer.valueOf(zv4Var.b)));
        }
        for (zv4 zv4Var2 : zv4VarArr2) {
            hashMap2.put(Integer.valueOf(zv4Var2.b), (String) hashMap.get(Integer.valueOf(zv4Var2.b)));
        }
        this.a++;
        yw4 b = yw4.b(zv4VarArr, zv4VarArr2, hashMap2, (String) this.d, (xw4) this.c, (yw4) this.e);
        this.e = b;
        lkf lkfVar = new lkf();
        lkfVar.c = b;
        lkfVar.a = z;
        lkfVar.b = i;
        return lkfVar;
    }

    public final zv4[] l(zv4[] zv4VarArr) {
        zv4[] zv4VarArr2 = (zv4[]) zv4VarArr.clone();
        if (((yw4) this.e) != null) {
            for (int i = 0; i < zv4VarArr2.length; i++) {
                yw4 yw4Var = (yw4) this.e;
                zv4 zv4Var = zv4VarArr2[i];
                zv4 c = yw4Var.c(zv4Var.a, zv4Var.c);
                if (c != null && c.c(zv4VarArr2[i])) {
                    zv4VarArr2[i] = c;
                }
            }
        }
        return zv4VarArr2;
    }

    public final void m(Runnable runnable) {
        zjb zjbVar = (zjb) this.b;
        if (zjbVar.a.getLooper().getThread().isAlive()) {
            zjbVar.f(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            k44 k44Var = (k44) this.d;
            if (k44Var == null) {
                k44Var = new k44();
                this.d = k44Var;
            }
            k44Var.d = colorStateList;
            k44Var.c = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        a7i.q(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        k44 k44Var = (k44) this.e;
        if (k44Var == null) {
            k44Var = new k44();
            this.e = k44Var;
        }
        k44Var.d = colorStateList;
        k44Var.c = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        k44 k44Var = (k44) this.e;
        if (k44Var == null) {
            k44Var = new k44();
            this.e = k44Var;
        }
        k44Var.e = mode;
        k44Var.b = true;
        b();
    }

    public final boolean r() {
        return ((de8) this.b).b() && ((de8) this.c).b() && ((de8) this.d).b() && ((de8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f8, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lkf s(int i) {
        bd4 bd4Var;
        oh2 oh2Var;
        String str;
        String str2;
        String str3;
        z37 z37Var = (z37) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = z37Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            yw4 yw4Var = (yw4) this.e;
            if (yw4Var != null && yw4Var.a.length == 0 && yw4Var.b.length == 0) {
                return null;
            }
            return k(new zv4[0], new zv4[0], new HashMap(), true, 0);
        }
        bd4 d = z37Var.d();
        if (((yw4) this.e) == null || i == 2 || d == null || (bd4Var = (bd4) this.f) == null || !d.a.equals(bd4Var.a)) {
            yw4 yw4Var2 = (yw4) this.e;
            if (yw4Var2 != null && d == null && i == 0 && ((xw4) this.c).equals(yw4Var2.d)) {
                long[] a = z37Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = z37Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                yw4 yw4Var3 = (yw4) this.e;
                zv4[] zv4VarArr = yw4Var3.a;
                zv4[] zv4VarArr2 = yw4Var3.b;
                long[] jArr = new long[zv4VarArr.length + zv4VarArr2.length];
                int length = zv4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = zv4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = zv4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = zv4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        oh2 b = z37Var.b("generation_modified > ?", new String[]{Long.toString(((bd4) this.f).b)});
        zv4[] zv4VarArr3 = (zv4[]) b.c;
        zv4[] zv4VarArr4 = (zv4[]) b.b;
        long[] a3 = z37Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = z37Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[zv4VarArr4.length + zv4VarArr3.length];
        int length3 = zv4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = zv4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = zv4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = zv4VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            z37 z37Var2 = z37Var;
            if (((yw4) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            z37Var = z37Var2;
        }
        z37 z37Var3 = z37Var;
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
                z37Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            z37 z37Var4 = z37Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                z37Var4 = z37Var4;
                z37Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            oh2Var = new oh2(arrayList3.toArray(new zv4[0]), arrayList6.toArray(new zv4[0]), (Object) hashMap, (byte) 16);
        } else {
            oh2Var = null;
        }
        zv4[] zv4VarArr5 = oh2Var != null ? (zv4[]) oh2Var.b : null;
        if (zv4VarArr5 != null && zv4VarArr5.length != 0) {
            zv4[] zv4VarArr6 = (zv4[]) Arrays.copyOf(zv4VarArr4, zv4VarArr4.length + zv4VarArr5.length);
            System.arraycopy(zv4VarArr5, 0, zv4VarArr6, zv4VarArr4.length, zv4VarArr5.length);
            zv4VarArr4 = zv4VarArr6;
        }
        zv4[] zv4VarArr7 = oh2Var != null ? (zv4[]) oh2Var.c : null;
        if (zv4VarArr7 != null && zv4VarArr7.length != 0) {
            zv4[] zv4VarArr8 = (zv4[]) Arrays.copyOf(zv4VarArr3, zv4VarArr3.length + zv4VarArr7.length);
            System.arraycopy(zv4VarArr7, 0, zv4VarArr8, zv4VarArr3.length, zv4VarArr7.length);
            zv4VarArr3 = zv4VarArr8;
        }
        zv4[] a5 = png.a(((yw4) this.e).a, zv4VarArr4, copyOf2);
        zv4[] a6 = png.a(((yw4) this.e).b, zv4VarArr3, copyOf2);
        int length6 = zv4VarArr4.length + zv4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((yw4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (oh2Var != null) {
            hashMap2.putAll((HashMap) oh2Var.d);
        }
        yw4 yw4Var4 = (yw4) this.e;
        if (a5 != yw4Var4.a || a6 != yw4Var4.b || !hashMap2.equals(yw4Var4.c) || !((xw4) this.c).equals(((yw4) this.e).d)) {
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
        e84 e84Var = ((u74) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        e84Var.B1();
        e84Var.l.h.b(40, intValue, 0).b();
        e84Var.m.e(21, new zf(intValue, (byte) 5));
    }

    public dx4(z37 z37Var, xw4 xw4Var, String str) {
        this.b = z37Var;
        this.c = xw4Var;
        this.d = str;
    }

    public dx4(hf9 hf9Var) {
        this.b = hf9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public dx4(Object obj, Looper looper, Looper looper2, xjb xjbVar, u74 u74Var) {
        this.b = xjbVar.a(looper, null);
        this.c = xjbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = u74Var;
    }

    public dx4(int[] iArr, j8f[] j8fVarArr, int[] iArr2, int[][][] iArr3, j8f j8fVar) {
        this.b = iArr;
        this.c = j8fVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = j8fVar;
        this.a = iArr.length;
    }

    public dx4(View view) {
        this.a = -1;
        this.b = view;
        this.c = tq.a();
    }
}
