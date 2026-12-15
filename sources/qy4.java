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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qy4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public qy4() {
        this.b = new oh8();
        this.c = new oh8();
        this.d = new oh8();
        this.e = new oh8();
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
    public final void a(long j, s68 s68Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                rj9 rj9Var = (rj9) priorityQueue.peek();
                String str = nmc.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            s68 s68Var2 = arrayDeque2.isEmpty() ? new s68() : (s68) arrayDeque2.pop();
            s68Var2.K(s68Var.a());
            System.arraycopy(s68Var.a, s68Var.b, s68Var2.a, 0, s68Var2.a());
            rj9 rj9Var2 = (rj9) this.f;
            if (rj9Var2 != null && j == rj9Var2.b) {
                rj9Var2.a.add(s68Var2);
                return;
            }
            rj9 rj9Var3 = arrayDeque.isEmpty() ? new rj9() : (rj9) arrayDeque.pop();
            ArrayList arrayList = rj9Var3.a;
            k7f.f(j != -9223372036854775807L);
            k7f.p(arrayList.isEmpty());
            rj9Var3.b = j;
            arrayList.add(s68Var2);
            priorityQueue.add(rj9Var3);
            this.f = rj9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((sj9) this.b).u(j, s68Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((c64) this.d) != null) {
                c64 c64Var = (c64) this.f;
                if (c64Var == null) {
                    c64Var = new c64();
                    this.f = c64Var;
                }
                c64Var.c = null;
                c64Var.b = false;
                c64Var.d = null;
                c64Var.a = false;
                WeakHashMap weakHashMap = rrc.a;
                ColorStateList c = jrc.c(view);
                if (c != null) {
                    c64Var.b = true;
                    c64Var.c = c;
                }
                PorterDuff.Mode d = jrc.d(view);
                if (d != null) {
                    c64Var.a = true;
                    c64Var.d = d;
                }
                if (c64Var.b || c64Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = fq.b;
                    pm9.n(background, c64Var, drawableState);
                    return;
                }
            }
            c64 c64Var2 = (c64) this.e;
            if (c64Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = fq.b;
                pm9.n(background, c64Var2, drawableState2);
            } else {
                c64 c64Var3 = (c64) this.d;
                if (c64Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = fq.b;
                    pm9.n(background, c64Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        oh8 oh8Var = (oh8) this.b;
        if (oh8Var.f == null) {
            oh8Var.a();
        }
        float[] fArr = oh8Var.f;
        oh8 oh8Var2 = (oh8) this.c;
        if (oh8Var2.f == null) {
            oh8Var2.a();
        }
        float[] fArr2 = oh8Var2.f;
        oh8 oh8Var3 = (oh8) this.d;
        if (oh8Var3.f == null) {
            oh8Var3.a();
        }
        float[] fArr3 = oh8Var3.f;
        oh8 oh8Var4 = (oh8) this.e;
        if (oh8Var4.f == null) {
            oh8Var4.a();
        }
        float[] fArr4 = oh8Var4.f;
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
            rj9 rj9Var = (rj9) priorityQueue.poll();
            String str = nmc.a;
            int i2 = 0;
            while (true) {
                arrayList = rj9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((sj9) this.b).u(rj9Var.b, (s68) arrayList.get(i2));
                ((ArrayDeque) this.c).push((s68) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            rj9 rj9Var2 = (rj9) this.f;
            if (rj9Var2 != null && rj9Var2.b == rj9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(rj9Var);
        }
    }

    public final knc e(le4 le4Var) {
        lp3 b = ((o67) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        kx4[] kx4VarArr = (kx4[]) b.b;
        kx4[] l = l(kx4VarArr);
        kx4[] kx4VarArr2 = (kx4[]) b.c;
        kx4[] l2 = l(kx4VarArr2);
        v23 v23Var = kx4.k;
        Arrays.sort(l, v23Var);
        Arrays.sort(l2, v23Var);
        int length = kx4VarArr.length + kx4VarArr2.length;
        this.f = le4Var;
        ly4 ly4Var = (ly4) this.e;
        if (ly4Var != null && Arrays.equals(l, ly4Var.a) && Arrays.equals(l2, ((ly4) this.e).b) && hashMap.equals(((ly4) this.e).c) && ((ky4) this.c).equals(((ly4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        c64 c64Var = (c64) this.e;
        if (c64Var != null) {
            return (ColorStateList) c64Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        c64 c64Var = (c64) this.e;
        if (c64Var != null) {
            return (PorterDuff.Mode) c64Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = ya9.z;
        bn9 v = bn9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        rrc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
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
                jrc.f(view, v.m(1));
            }
            if (typedArray.hasValue(2)) {
                jrc.g(view, bu3.b(typedArray.getInt(2, -1), null));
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

    public final knc k(kx4[] kx4VarArr, kx4[] kx4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (kx4 kx4Var : kx4VarArr) {
            hashMap2.put(Integer.valueOf(kx4Var.b), (String) hashMap.get(Integer.valueOf(kx4Var.b)));
        }
        for (kx4 kx4Var2 : kx4VarArr2) {
            hashMap2.put(Integer.valueOf(kx4Var2.b), (String) hashMap.get(Integer.valueOf(kx4Var2.b)));
        }
        this.a++;
        ly4 b = ly4.b(kx4VarArr, kx4VarArr2, hashMap2, (String) this.d, (ky4) this.c, (ly4) this.e);
        this.e = b;
        knc kncVar = new knc();
        kncVar.c = b;
        kncVar.a = z;
        kncVar.b = i;
        return kncVar;
    }

    public final kx4[] l(kx4[] kx4VarArr) {
        kx4[] kx4VarArr2 = (kx4[]) kx4VarArr.clone();
        if (((ly4) this.e) != null) {
            for (int i = 0; i < kx4VarArr2.length; i++) {
                ly4 ly4Var = (ly4) this.e;
                kx4 kx4Var = kx4VarArr2[i];
                kx4 c = ly4Var.c(kx4Var.a, kx4Var.c);
                if (c != null && c.c(kx4VarArr2[i])) {
                    kx4VarArr2[i] = c;
                }
            }
        }
        return kx4VarArr2;
    }

    public final void m(Runnable runnable) {
        yqb yqbVar = (yqb) this.b;
        if (yqbVar.a.getLooper().getThread().isAlive()) {
            yqbVar.e(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            c64 c64Var = (c64) this.d;
            if (c64Var == null) {
                c64Var = new c64();
                this.d = c64Var;
            }
            c64Var.c = colorStateList;
            c64Var.b = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        k7f.p(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        c64 c64Var = (c64) this.e;
        if (c64Var == null) {
            c64Var = new c64();
            this.e = c64Var;
        }
        c64Var.c = colorStateList;
        c64Var.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        c64 c64Var = (c64) this.e;
        if (c64Var == null) {
            c64Var = new c64();
            this.e = c64Var;
        }
        c64Var.d = mode;
        c64Var.a = true;
        b();
    }

    public final boolean r() {
        return ((oh8) this.b).b() && ((oh8) this.c).b() && ((oh8) this.d).b() && ((oh8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f7, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final knc s(int i) {
        le4 le4Var;
        lp3 lp3Var;
        String str;
        String str2;
        String str3;
        o67 o67Var = (o67) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = o67Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            ly4 ly4Var = (ly4) this.e;
            if (ly4Var != null && ly4Var.a.length == 0 && ly4Var.b.length == 0) {
                return null;
            }
            return k(new kx4[0], new kx4[0], new HashMap(), true, 0);
        }
        le4 d = o67Var.d();
        if (((ly4) this.e) == null || i == 2 || d == null || (le4Var = (le4) this.f) == null || !d.a.equals(le4Var.a)) {
            ly4 ly4Var2 = (ly4) this.e;
            if (ly4Var2 != null && d == null && i == 0 && ((ky4) this.c).equals(ly4Var2.d)) {
                long[] a = o67Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = o67Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                ly4 ly4Var3 = (ly4) this.e;
                kx4[] kx4VarArr = ly4Var3.a;
                kx4[] kx4VarArr2 = ly4Var3.b;
                long[] jArr = new long[kx4VarArr.length + kx4VarArr2.length];
                int length = kx4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = kx4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = kx4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = kx4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        lp3 b = o67Var.b("generation_modified > ?", new String[]{Long.toString(((le4) this.f).b)});
        kx4[] kx4VarArr3 = (kx4[]) b.c;
        kx4[] kx4VarArr4 = (kx4[]) b.b;
        long[] a3 = o67Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = o67Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[kx4VarArr4.length + kx4VarArr3.length];
        int length3 = kx4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = kx4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = kx4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = kx4VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            o67 o67Var2 = o67Var;
            if (((ly4) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            o67Var = o67Var2;
        }
        o67 o67Var3 = o67Var;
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
                o67Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            o67 o67Var4 = o67Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                o67Var4 = o67Var4;
                o67Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            lp3Var = new lp3(arrayList3.toArray(new kx4[0]), arrayList6.toArray(new kx4[0]), (Object) hashMap, (byte) 5);
        } else {
            lp3Var = null;
        }
        kx4[] kx4VarArr5 = lp3Var != null ? (kx4[]) lp3Var.b : null;
        if (kx4VarArr5 != null && kx4VarArr5.length != 0) {
            kx4[] kx4VarArr6 = (kx4[]) Arrays.copyOf(kx4VarArr4, kx4VarArr4.length + kx4VarArr5.length);
            System.arraycopy(kx4VarArr5, 0, kx4VarArr6, kx4VarArr4.length, kx4VarArr5.length);
            kx4VarArr4 = kx4VarArr6;
        }
        kx4[] kx4VarArr7 = lp3Var != null ? (kx4[]) lp3Var.c : null;
        if (kx4VarArr7 != null && kx4VarArr7.length != 0) {
            kx4[] kx4VarArr8 = (kx4[]) Arrays.copyOf(kx4VarArr3, kx4VarArr3.length + kx4VarArr7.length);
            System.arraycopy(kx4VarArr7, 0, kx4VarArr8, kx4VarArr3.length, kx4VarArr7.length);
            kx4VarArr3 = kx4VarArr8;
        }
        kx4[] a5 = qpd.a(((ly4) this.e).a, kx4VarArr4, copyOf2);
        kx4[] a6 = qpd.a(((ly4) this.e).b, kx4VarArr3, copyOf2);
        int length6 = kx4VarArr4.length + kx4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((ly4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (lp3Var != null) {
            hashMap2.putAll((HashMap) lp3Var.d);
        }
        ly4 ly4Var4 = (ly4) this.e;
        if (a5 != ly4Var4.a || a6 != ly4Var4.b || !hashMap2.equals(ly4Var4.c) || !((ky4) this.c).equals(((ly4) this.e).d)) {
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
        q94 q94Var = ((h94) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        q94Var.y1();
        q94Var.l.h.b(40, intValue, 0).b();
        q94Var.m.e(21, new te(intValue, (byte) 4));
    }

    public qy4(o67 o67Var, ky4 ky4Var, String str) {
        this.b = o67Var;
        this.c = ky4Var;
        this.d = str;
    }

    public qy4(sj9 sj9Var) {
        this.b = sj9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public qy4(Object obj, Looper looper, Looper looper2, wqb wqbVar, h94 h94Var) {
        this.b = wqbVar.a(looper, null);
        this.c = wqbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = h94Var;
    }

    public qy4(int[] iArr, acc[] accVarArr, int[] iArr2, int[][][] iArr3, acc accVar) {
        this.b = iArr;
        this.c = accVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = accVar;
        this.a = iArr.length;
    }

    public qy4(View view) {
        this.a = -1;
        this.b = view;
        this.c = fq.a();
    }
}
