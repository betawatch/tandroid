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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ry4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ry4() {
        this.b = new ph8();
        this.c = new ph8();
        this.d = new ph8();
        this.e = new ph8();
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
    public final void a(long j, t68 t68Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                sj9 sj9Var = (sj9) priorityQueue.peek();
                String str = pmc.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            t68 t68Var2 = arrayDeque2.isEmpty() ? new t68() : (t68) arrayDeque2.pop();
            t68Var2.K(t68Var.a());
            System.arraycopy(t68Var.a, t68Var.b, t68Var2.a, 0, t68Var2.a());
            sj9 sj9Var2 = (sj9) this.f;
            if (sj9Var2 != null && j == sj9Var2.b) {
                sj9Var2.a.add(t68Var2);
                return;
            }
            sj9 sj9Var3 = arrayDeque.isEmpty() ? new sj9() : (sj9) arrayDeque.pop();
            ArrayList arrayList = sj9Var3.a;
            m7f.f(j != -9223372036854775807L);
            m7f.p(arrayList.isEmpty());
            sj9Var3.b = j;
            arrayList.add(t68Var2);
            priorityQueue.add(sj9Var3);
            this.f = sj9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((tj9) this.b).u(j, t68Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((d64) this.d) != null) {
                d64 d64Var = (d64) this.f;
                if (d64Var == null) {
                    d64Var = new d64();
                    this.f = d64Var;
                }
                d64Var.c = null;
                d64Var.b = false;
                d64Var.d = null;
                d64Var.a = false;
                WeakHashMap weakHashMap = trc.a;
                ColorStateList c = lrc.c(view);
                if (c != null) {
                    d64Var.b = true;
                    d64Var.c = c;
                }
                PorterDuff.Mode d = lrc.d(view);
                if (d != null) {
                    d64Var.a = true;
                    d64Var.d = d;
                }
                if (d64Var.b || d64Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = fq.b;
                    qm9.n(background, d64Var, drawableState);
                    return;
                }
            }
            d64 d64Var2 = (d64) this.e;
            if (d64Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = fq.b;
                qm9.n(background, d64Var2, drawableState2);
            } else {
                d64 d64Var3 = (d64) this.d;
                if (d64Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = fq.b;
                    qm9.n(background, d64Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        ph8 ph8Var = (ph8) this.b;
        if (ph8Var.f == null) {
            ph8Var.a();
        }
        float[] fArr = ph8Var.f;
        ph8 ph8Var2 = (ph8) this.c;
        if (ph8Var2.f == null) {
            ph8Var2.a();
        }
        float[] fArr2 = ph8Var2.f;
        ph8 ph8Var3 = (ph8) this.d;
        if (ph8Var3.f == null) {
            ph8Var3.a();
        }
        float[] fArr3 = ph8Var3.f;
        ph8 ph8Var4 = (ph8) this.e;
        if (ph8Var4.f == null) {
            ph8Var4.a();
        }
        float[] fArr4 = ph8Var4.f;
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
            sj9 sj9Var = (sj9) priorityQueue.poll();
            String str = pmc.a;
            int i2 = 0;
            while (true) {
                arrayList = sj9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((tj9) this.b).u(sj9Var.b, (t68) arrayList.get(i2));
                ((ArrayDeque) this.c).push((t68) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            sj9 sj9Var2 = (sj9) this.f;
            if (sj9Var2 != null && sj9Var2.b == sj9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(sj9Var);
        }
    }

    public final mnc e(me4 me4Var) {
        lp3 b = ((p67) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        lx4[] lx4VarArr = (lx4[]) b.b;
        lx4[] l = l(lx4VarArr);
        lx4[] lx4VarArr2 = (lx4[]) b.c;
        lx4[] l2 = l(lx4VarArr2);
        v23 v23Var = lx4.k;
        Arrays.sort(l, v23Var);
        Arrays.sort(l2, v23Var);
        int length = lx4VarArr.length + lx4VarArr2.length;
        this.f = me4Var;
        my4 my4Var = (my4) this.e;
        if (my4Var != null && Arrays.equals(l, my4Var.a) && Arrays.equals(l2, ((my4) this.e).b) && hashMap.equals(((my4) this.e).c) && ((ly4) this.c).equals(((my4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        d64 d64Var = (d64) this.e;
        if (d64Var != null) {
            return (ColorStateList) d64Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        d64 d64Var = (d64) this.e;
        if (d64Var != null) {
            return (PorterDuff.Mode) d64Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = za9.z;
        cn9 v = cn9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        trc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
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
                lrc.f(view, v.m(1));
            }
            if (typedArray.hasValue(2)) {
                lrc.g(view, cu3.b(typedArray.getInt(2, -1), null));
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

    public final mnc k(lx4[] lx4VarArr, lx4[] lx4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (lx4 lx4Var : lx4VarArr) {
            hashMap2.put(Integer.valueOf(lx4Var.b), (String) hashMap.get(Integer.valueOf(lx4Var.b)));
        }
        for (lx4 lx4Var2 : lx4VarArr2) {
            hashMap2.put(Integer.valueOf(lx4Var2.b), (String) hashMap.get(Integer.valueOf(lx4Var2.b)));
        }
        this.a++;
        my4 b = my4.b(lx4VarArr, lx4VarArr2, hashMap2, (String) this.d, (ly4) this.c, (my4) this.e);
        this.e = b;
        mnc mncVar = new mnc();
        mncVar.c = b;
        mncVar.a = z;
        mncVar.b = i;
        return mncVar;
    }

    public final lx4[] l(lx4[] lx4VarArr) {
        lx4[] lx4VarArr2 = (lx4[]) lx4VarArr.clone();
        if (((my4) this.e) != null) {
            for (int i = 0; i < lx4VarArr2.length; i++) {
                my4 my4Var = (my4) this.e;
                lx4 lx4Var = lx4VarArr2[i];
                lx4 c = my4Var.c(lx4Var.a, lx4Var.c);
                if (c != null && c.c(lx4VarArr2[i])) {
                    lx4VarArr2[i] = c;
                }
            }
        }
        return lx4VarArr2;
    }

    public final void m(Runnable runnable) {
        crb crbVar = (crb) this.b;
        if (crbVar.a.getLooper().getThread().isAlive()) {
            crbVar.e(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            d64 d64Var = (d64) this.d;
            if (d64Var == null) {
                d64Var = new d64();
                this.d = d64Var;
            }
            d64Var.c = colorStateList;
            d64Var.b = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        m7f.p(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        d64 d64Var = (d64) this.e;
        if (d64Var == null) {
            d64Var = new d64();
            this.e = d64Var;
        }
        d64Var.c = colorStateList;
        d64Var.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        d64 d64Var = (d64) this.e;
        if (d64Var == null) {
            d64Var = new d64();
            this.e = d64Var;
        }
        d64Var.d = mode;
        d64Var.a = true;
        b();
    }

    public final boolean r() {
        return ((ph8) this.b).b() && ((ph8) this.c).b() && ((ph8) this.d).b() && ((ph8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f7, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mnc s(int i) {
        me4 me4Var;
        lp3 lp3Var;
        String str;
        String str2;
        String str3;
        p67 p67Var = (p67) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = p67Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            my4 my4Var = (my4) this.e;
            if (my4Var != null && my4Var.a.length == 0 && my4Var.b.length == 0) {
                return null;
            }
            return k(new lx4[0], new lx4[0], new HashMap(), true, 0);
        }
        me4 d = p67Var.d();
        if (((my4) this.e) == null || i == 2 || d == null || (me4Var = (me4) this.f) == null || !d.a.equals(me4Var.a)) {
            my4 my4Var2 = (my4) this.e;
            if (my4Var2 != null && d == null && i == 0 && ((ly4) this.c).equals(my4Var2.d)) {
                long[] a = p67Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = p67Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                my4 my4Var3 = (my4) this.e;
                lx4[] lx4VarArr = my4Var3.a;
                lx4[] lx4VarArr2 = my4Var3.b;
                long[] jArr = new long[lx4VarArr.length + lx4VarArr2.length];
                int length = lx4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = lx4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = lx4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = lx4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        lp3 b = p67Var.b("generation_modified > ?", new String[]{Long.toString(((me4) this.f).b)});
        lx4[] lx4VarArr3 = (lx4[]) b.c;
        lx4[] lx4VarArr4 = (lx4[]) b.b;
        long[] a3 = p67Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = p67Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[lx4VarArr4.length + lx4VarArr3.length];
        int length3 = lx4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = lx4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = lx4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = lx4VarArr3[i8].b();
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
            if (((my4) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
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
            lp3Var = new lp3(arrayList3.toArray(new lx4[0]), arrayList6.toArray(new lx4[0]), (Object) hashMap, (byte) 5);
        } else {
            lp3Var = null;
        }
        lx4[] lx4VarArr5 = lp3Var != null ? (lx4[]) lp3Var.b : null;
        if (lx4VarArr5 != null && lx4VarArr5.length != 0) {
            lx4[] lx4VarArr6 = (lx4[]) Arrays.copyOf(lx4VarArr4, lx4VarArr4.length + lx4VarArr5.length);
            System.arraycopy(lx4VarArr5, 0, lx4VarArr6, lx4VarArr4.length, lx4VarArr5.length);
            lx4VarArr4 = lx4VarArr6;
        }
        lx4[] lx4VarArr7 = lp3Var != null ? (lx4[]) lp3Var.c : null;
        if (lx4VarArr7 != null && lx4VarArr7.length != 0) {
            lx4[] lx4VarArr8 = (lx4[]) Arrays.copyOf(lx4VarArr3, lx4VarArr3.length + lx4VarArr7.length);
            System.arraycopy(lx4VarArr7, 0, lx4VarArr8, lx4VarArr3.length, lx4VarArr7.length);
            lx4VarArr3 = lx4VarArr8;
        }
        lx4[] a5 = spd.a(((my4) this.e).a, lx4VarArr4, copyOf2);
        lx4[] a6 = spd.a(((my4) this.e).b, lx4VarArr3, copyOf2);
        int length6 = lx4VarArr4.length + lx4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((my4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (lp3Var != null) {
            hashMap2.putAll((HashMap) lp3Var.d);
        }
        my4 my4Var4 = (my4) this.e;
        if (a5 != my4Var4.a || a6 != my4Var4.b || !hashMap2.equals(my4Var4.c) || !((ly4) this.c).equals(((my4) this.e).d)) {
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
        r94 r94Var = ((i94) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        r94Var.y1();
        r94Var.l.h.b(40, intValue, 0).b();
        r94Var.m.e(21, new te(intValue, (byte) 4));
    }

    public ry4(p67 p67Var, ly4 ly4Var, String str) {
        this.b = p67Var;
        this.c = ly4Var;
        this.d = str;
    }

    public ry4(tj9 tj9Var) {
        this.b = tj9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public ry4(Object obj, Looper looper, Looper looper2, arb arbVar, i94 i94Var) {
        this.b = arbVar.a(looper, null);
        this.c = arbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = i94Var;
    }

    public ry4(int[] iArr, ccc[] cccVarArr, int[] iArr2, int[][][] iArr3, ccc cccVar) {
        this.b = iArr;
        this.c = cccVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = cccVar;
        this.a = iArr.length;
    }

    public ry4(View view) {
        this.a = -1;
        this.b = view;
        this.c = fq.a();
    }
}
