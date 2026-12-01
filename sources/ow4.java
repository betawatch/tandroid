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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ow4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ow4() {
        this.b = new jd8();
        this.c = new jd8();
        this.d = new jd8();
        this.e = new jd8();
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
    public final void a(long j, n28 n28Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                mf9 mf9Var = (mf9) priorityQueue.peek();
                String str = mhc.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            n28 n28Var2 = arrayDeque2.isEmpty() ? new n28() : (n28) arrayDeque2.pop();
            n28Var2.K(n28Var.a());
            System.arraycopy(n28Var.a, n28Var.b, n28Var2.a, 0, n28Var2.a());
            mf9 mf9Var2 = (mf9) this.f;
            if (mf9Var2 != null && j == mf9Var2.b) {
                mf9Var2.a.add(n28Var2);
                return;
            }
            mf9 mf9Var3 = arrayDeque.isEmpty() ? new mf9() : (mf9) arrayDeque.pop();
            ArrayList arrayList = mf9Var3.a;
            y1f.f(j != -9223372036854775807L);
            y1f.p(arrayList.isEmpty());
            mf9Var3.b = j;
            arrayList.add(n28Var2);
            priorityQueue.add(mf9Var3);
            this.f = mf9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((nf9) this.b).t(j, n28Var);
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
                k44Var.c = null;
                k44Var.b = false;
                k44Var.d = null;
                k44Var.a = false;
                WeakHashMap weakHashMap = pmc.a;
                ColorStateList c = hmc.c(view);
                if (c != null) {
                    k44Var.b = true;
                    k44Var.c = c;
                }
                PorterDuff.Mode d = hmc.d(view);
                if (d != null) {
                    k44Var.a = true;
                    k44Var.d = d;
                }
                if (k44Var.b || k44Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = ep.b;
                    qi9.n(background, k44Var, drawableState);
                    return;
                }
            }
            k44 k44Var2 = (k44) this.e;
            if (k44Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = ep.b;
                qi9.n(background, k44Var2, drawableState2);
            } else {
                k44 k44Var3 = (k44) this.d;
                if (k44Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = ep.b;
                    qi9.n(background, k44Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        jd8 jd8Var = (jd8) this.b;
        if (jd8Var.f == null) {
            jd8Var.a();
        }
        float[] fArr = jd8Var.f;
        jd8 jd8Var2 = (jd8) this.c;
        if (jd8Var2.f == null) {
            jd8Var2.a();
        }
        float[] fArr2 = jd8Var2.f;
        jd8 jd8Var3 = (jd8) this.d;
        if (jd8Var3.f == null) {
            jd8Var3.a();
        }
        float[] fArr3 = jd8Var3.f;
        jd8 jd8Var4 = (jd8) this.e;
        if (jd8Var4.f == null) {
            jd8Var4.a();
        }
        float[] fArr4 = jd8Var4.f;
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
            mf9 mf9Var = (mf9) priorityQueue.poll();
            String str = mhc.a;
            int i2 = 0;
            while (true) {
                arrayList = mf9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((nf9) this.b).t(mf9Var.b, (n28) arrayList.get(i2));
                ((ArrayDeque) this.c).push((n28) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            mf9 mf9Var2 = (mf9) this.f;
            if (mf9Var2 != null && mf9Var2.b == mf9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(mf9Var);
        }
    }

    public final iic e(jc4 jc4Var) {
        un3 b = ((n37) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        kv4[] kv4VarArr = (kv4[]) b.b;
        kv4[] l = l(kv4VarArr);
        kv4[] kv4VarArr2 = (kv4[]) b.c;
        kv4[] l2 = l(kv4VarArr2);
        i13 i13Var = kv4.k;
        Arrays.sort(l, i13Var);
        Arrays.sort(l2, i13Var);
        int length = kv4VarArr.length + kv4VarArr2.length;
        this.f = jc4Var;
        jw4 jw4Var = (jw4) this.e;
        if (jw4Var != null && Arrays.equals(l, jw4Var.a) && Arrays.equals(l2, ((jw4) this.e).b) && hashMap.equals(((jw4) this.e).c) && ((iw4) this.c).equals(((jw4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        k44 k44Var = (k44) this.e;
        if (k44Var != null) {
            return (ColorStateList) k44Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        k44 k44Var = (k44) this.e;
        if (k44Var != null) {
            return (PorterDuff.Mode) k44Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = o69.z;
        is9 s = is9.s(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) s.c;
        View view2 = (View) this.b;
        pmc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) s.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                ep epVar = (ep) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (epVar) {
                    try {
                        i2 = epVar.a.i(context2, i3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                hmc.f(view, s.j(1));
            }
            if (typedArray.hasValue(2)) {
                hmc.g(view, js3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            s.x();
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
        ep epVar = (ep) this.c;
        if (epVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (epVar) {
                colorStateList = epVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final iic k(kv4[] kv4VarArr, kv4[] kv4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (kv4 kv4Var : kv4VarArr) {
            hashMap2.put(Integer.valueOf(kv4Var.b), (String) hashMap.get(Integer.valueOf(kv4Var.b)));
        }
        for (kv4 kv4Var2 : kv4VarArr2) {
            hashMap2.put(Integer.valueOf(kv4Var2.b), (String) hashMap.get(Integer.valueOf(kv4Var2.b)));
        }
        this.a++;
        jw4 b = jw4.b(kv4VarArr, kv4VarArr2, hashMap2, (String) this.d, (iw4) this.c, (jw4) this.e);
        this.e = b;
        return new iic(b, z, i);
    }

    public final kv4[] l(kv4[] kv4VarArr) {
        kv4[] kv4VarArr2 = (kv4[]) kv4VarArr.clone();
        if (((jw4) this.e) != null) {
            for (int i = 0; i < kv4VarArr2.length; i++) {
                jw4 jw4Var = (jw4) this.e;
                kv4 kv4Var = kv4VarArr2[i];
                kv4 c = jw4Var.c(kv4Var.a, kv4Var.c);
                if (c != null && c.c(kv4VarArr2[i])) {
                    kv4VarArr2[i] = c;
                }
            }
        }
        return kv4VarArr2;
    }

    public final void m(Runnable runnable) {
        amb ambVar = (amb) this.b;
        if (ambVar.a.getLooper().getThread().isAlive()) {
            ambVar.e(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            k44 k44Var = (k44) this.d;
            if (k44Var == null) {
                k44Var = new k44();
                this.d = k44Var;
            }
            k44Var.c = colorStateList;
            k44Var.b = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        y1f.p(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        k44 k44Var = (k44) this.e;
        if (k44Var == null) {
            k44Var = new k44();
            this.e = k44Var;
        }
        k44Var.c = colorStateList;
        k44Var.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        k44 k44Var = (k44) this.e;
        if (k44Var == null) {
            k44Var = new k44();
            this.e = k44Var;
        }
        k44Var.d = mode;
        k44Var.a = true;
        b();
    }

    public final boolean r() {
        return ((jd8) this.b).b() && ((jd8) this.c).b() && ((jd8) this.d).b() && ((jd8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f7, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final iic s(int i) {
        jc4 jc4Var;
        un3 un3Var;
        String str;
        String str2;
        String str3;
        n37 n37Var = (n37) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = n37Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            jw4 jw4Var = (jw4) this.e;
            if (jw4Var != null && jw4Var.a.length == 0 && jw4Var.b.length == 0) {
                return null;
            }
            return k(new kv4[0], new kv4[0], new HashMap(), true, 0);
        }
        jc4 d = n37Var.d();
        if (((jw4) this.e) == null || i == 2 || d == null || (jc4Var = (jc4) this.f) == null || !d.a.equals(jc4Var.a)) {
            jw4 jw4Var2 = (jw4) this.e;
            if (jw4Var2 != null && d == null && i == 0 && ((iw4) this.c).equals(jw4Var2.d)) {
                long[] a = n37Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = n37Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                jw4 jw4Var3 = (jw4) this.e;
                kv4[] kv4VarArr = jw4Var3.a;
                kv4[] kv4VarArr2 = jw4Var3.b;
                long[] jArr = new long[kv4VarArr.length + kv4VarArr2.length];
                int length = kv4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = kv4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = kv4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = kv4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        un3 b = n37Var.b("generation_modified > ?", new String[]{Long.toString(((jc4) this.f).b)});
        kv4[] kv4VarArr3 = (kv4[]) b.c;
        kv4[] kv4VarArr4 = (kv4[]) b.b;
        long[] a3 = n37Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = n37Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[kv4VarArr4.length + kv4VarArr3.length];
        int length3 = kv4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = kv4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = kv4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = kv4VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            n37 n37Var2 = n37Var;
            if (((jw4) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            n37Var = n37Var2;
        }
        n37 n37Var3 = n37Var;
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
                n37Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            n37 n37Var4 = n37Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                n37Var4 = n37Var4;
                n37Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            un3Var = new un3(arrayList3.toArray(new kv4[0]), arrayList6.toArray(new kv4[0]), (Object) hashMap, (byte) 5);
        } else {
            un3Var = null;
        }
        kv4[] kv4VarArr5 = un3Var != null ? (kv4[]) un3Var.b : null;
        if (kv4VarArr5 != null && kv4VarArr5.length != 0) {
            kv4[] kv4VarArr6 = (kv4[]) Arrays.copyOf(kv4VarArr4, kv4VarArr4.length + kv4VarArr5.length);
            System.arraycopy(kv4VarArr5, 0, kv4VarArr6, kv4VarArr4.length, kv4VarArr5.length);
            kv4VarArr4 = kv4VarArr6;
        }
        kv4[] kv4VarArr7 = un3Var != null ? (kv4[]) un3Var.c : null;
        if (kv4VarArr7 != null && kv4VarArr7.length != 0) {
            kv4[] kv4VarArr8 = (kv4[]) Arrays.copyOf(kv4VarArr3, kv4VarArr3.length + kv4VarArr7.length);
            System.arraycopy(kv4VarArr7, 0, kv4VarArr8, kv4VarArr3.length, kv4VarArr7.length);
            kv4VarArr3 = kv4VarArr8;
        }
        kv4[] a5 = ikd.a(((jw4) this.e).a, kv4VarArr4, copyOf2);
        kv4[] a6 = ikd.a(((jw4) this.e).b, kv4VarArr3, copyOf2);
        int length6 = kv4VarArr4.length + kv4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((jw4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (un3Var != null) {
            hashMap2.putAll((HashMap) un3Var.d);
        }
        jw4 jw4Var4 = (jw4) this.e;
        if (a5 != jw4Var4.a || a6 != jw4Var4.b || !hashMap2.equals(jw4Var4.c) || !((iw4) this.c).equals(((jw4) this.e).d)) {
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
        y74 y74Var = ((p74) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        y74Var.y1();
        y74Var.l.h.b(40, intValue, 0).b();
        y74Var.m.e(21, new xd(intValue, (byte) 4));
    }

    public ow4(n37 n37Var, iw4 iw4Var, String str) {
        this.b = n37Var;
        this.c = iw4Var;
        this.d = str;
    }

    public ow4(nf9 nf9Var) {
        this.b = nf9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public ow4(Object obj, Looper looper, Looper looper2, ylb ylbVar, p74 p74Var) {
        this.b = ylbVar.a(looper, null);
        this.c = ylbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = p74Var;
    }

    public ow4(int[] iArr, z6c[] z6cVarArr, int[] iArr2, int[][][] iArr3, z6c z6cVar) {
        this.b = iArr;
        this.c = z6cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = z6cVar;
        this.a = iArr.length;
    }

    public ow4(View view) {
        this.a = -1;
        this.b = view;
        this.c = ep.a();
    }
}
