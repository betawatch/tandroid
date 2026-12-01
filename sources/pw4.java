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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pw4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public pw4() {
        this.b = new id8();
        this.c = new id8();
        this.d = new id8();
        this.e = new id8();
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
    public final void a(long j, m28 m28Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                lf9 lf9Var = (lf9) priorityQueue.peek();
                String str = jhc.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            m28 m28Var2 = arrayDeque2.isEmpty() ? new m28() : (m28) arrayDeque2.pop();
            m28Var2.K(m28Var.a());
            System.arraycopy(m28Var.a, m28Var.b, m28Var2.a, 0, m28Var2.a());
            lf9 lf9Var2 = (lf9) this.f;
            if (lf9Var2 != null && j == lf9Var2.b) {
                lf9Var2.a.add(m28Var2);
                return;
            }
            lf9 lf9Var3 = arrayDeque.isEmpty() ? new lf9() : (lf9) arrayDeque.pop();
            ArrayList arrayList = lf9Var3.a;
            x1f.f(j != -9223372036854775807L);
            x1f.p(arrayList.isEmpty());
            lf9Var3.b = j;
            arrayList.add(m28Var2);
            priorityQueue.add(lf9Var3);
            this.f = lf9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((mf9) this.b).f(j, m28Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((l44) this.d) != null) {
                l44 l44Var = (l44) this.f;
                if (l44Var == null) {
                    l44Var = new l44();
                    this.f = l44Var;
                }
                l44Var.c = null;
                l44Var.b = false;
                l44Var.d = null;
                l44Var.a = false;
                WeakHashMap weakHashMap = lmc.a;
                ColorStateList c = dmc.c(view);
                if (c != null) {
                    l44Var.b = true;
                    l44Var.c = c;
                }
                PorterDuff.Mode d = dmc.d(view);
                if (d != null) {
                    l44Var.a = true;
                    l44Var.d = d;
                }
                if (l44Var.b || l44Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = ep.b;
                    qi9.n(background, l44Var, drawableState);
                    return;
                }
            }
            l44 l44Var2 = (l44) this.e;
            if (l44Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = ep.b;
                qi9.n(background, l44Var2, drawableState2);
            } else {
                l44 l44Var3 = (l44) this.d;
                if (l44Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = ep.b;
                    qi9.n(background, l44Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        id8 id8Var = (id8) this.b;
        if (id8Var.f == null) {
            id8Var.a();
        }
        float[] fArr = id8Var.f;
        id8 id8Var2 = (id8) this.c;
        if (id8Var2.f == null) {
            id8Var2.a();
        }
        float[] fArr2 = id8Var2.f;
        id8 id8Var3 = (id8) this.d;
        if (id8Var3.f == null) {
            id8Var3.a();
        }
        float[] fArr3 = id8Var3.f;
        id8 id8Var4 = (id8) this.e;
        if (id8Var4.f == null) {
            id8Var4.a();
        }
        float[] fArr4 = id8Var4.f;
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
            lf9 lf9Var = (lf9) priorityQueue.poll();
            String str = jhc.a;
            int i2 = 0;
            while (true) {
                arrayList = lf9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((mf9) this.b).f(lf9Var.b, (m28) arrayList.get(i2));
                ((ArrayDeque) this.c).push((m28) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            lf9 lf9Var2 = (lf9) this.f;
            if (lf9Var2 != null && lf9Var2.b == lf9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(lf9Var);
        }
    }

    public final fic e(kc4 kc4Var) {
        vn3 b = ((o37) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        lv4[] lv4VarArr = (lv4[]) b.b;
        lv4[] l = l(lv4VarArr);
        lv4[] lv4VarArr2 = (lv4[]) b.c;
        lv4[] l2 = l(lv4VarArr2);
        i13 i13Var = lv4.k;
        Arrays.sort(l, i13Var);
        Arrays.sort(l2, i13Var);
        int length = lv4VarArr.length + lv4VarArr2.length;
        this.f = kc4Var;
        kw4 kw4Var = (kw4) this.e;
        if (kw4Var != null && Arrays.equals(l, kw4Var.a) && Arrays.equals(l2, ((kw4) this.e).b) && hashMap.equals(((kw4) this.e).c) && ((jw4) this.c).equals(((kw4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        l44 l44Var = (l44) this.e;
        if (l44Var != null) {
            return (ColorStateList) l44Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        l44 l44Var = (l44) this.e;
        if (l44Var != null) {
            return (PorterDuff.Mode) l44Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = m69.z;
        gs9 s = gs9.s(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) s.c;
        View view2 = (View) this.b;
        lmc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) s.c, i);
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
                dmc.f(view, s.j(1));
            }
            if (typedArray.hasValue(2)) {
                dmc.g(view, ks3.b(typedArray.getInt(2, -1), null));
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

    public final fic k(lv4[] lv4VarArr, lv4[] lv4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (lv4 lv4Var : lv4VarArr) {
            hashMap2.put(Integer.valueOf(lv4Var.b), (String) hashMap.get(Integer.valueOf(lv4Var.b)));
        }
        for (lv4 lv4Var2 : lv4VarArr2) {
            hashMap2.put(Integer.valueOf(lv4Var2.b), (String) hashMap.get(Integer.valueOf(lv4Var2.b)));
        }
        this.a++;
        kw4 b = kw4.b(lv4VarArr, lv4VarArr2, hashMap2, (String) this.d, (jw4) this.c, (kw4) this.e);
        this.e = b;
        return new fic(b, z, i);
    }

    public final lv4[] l(lv4[] lv4VarArr) {
        lv4[] lv4VarArr2 = (lv4[]) lv4VarArr.clone();
        if (((kw4) this.e) != null) {
            for (int i = 0; i < lv4VarArr2.length; i++) {
                kw4 kw4Var = (kw4) this.e;
                lv4 lv4Var = lv4VarArr2[i];
                lv4 c = kw4Var.c(lv4Var.a, lv4Var.c);
                if (c != null && c.c(lv4VarArr2[i])) {
                    lv4VarArr2[i] = c;
                }
            }
        }
        return lv4VarArr2;
    }

    public final void m(Runnable runnable) {
        zlb zlbVar = (zlb) this.b;
        if (zlbVar.a.getLooper().getThread().isAlive()) {
            zlbVar.e(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            l44 l44Var = (l44) this.d;
            if (l44Var == null) {
                l44Var = new l44();
                this.d = l44Var;
            }
            l44Var.c = colorStateList;
            l44Var.b = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        x1f.p(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        l44 l44Var = (l44) this.e;
        if (l44Var == null) {
            l44Var = new l44();
            this.e = l44Var;
        }
        l44Var.c = colorStateList;
        l44Var.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        l44 l44Var = (l44) this.e;
        if (l44Var == null) {
            l44Var = new l44();
            this.e = l44Var;
        }
        l44Var.d = mode;
        l44Var.a = true;
        b();
    }

    public final boolean r() {
        return ((id8) this.b).b() && ((id8) this.c).b() && ((id8) this.d).b() && ((id8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f7, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fic s(int i) {
        kc4 kc4Var;
        vn3 vn3Var;
        String str;
        String str2;
        String str3;
        o37 o37Var = (o37) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = o37Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            kw4 kw4Var = (kw4) this.e;
            if (kw4Var != null && kw4Var.a.length == 0 && kw4Var.b.length == 0) {
                return null;
            }
            return k(new lv4[0], new lv4[0], new HashMap(), true, 0);
        }
        kc4 d = o37Var.d();
        if (((kw4) this.e) == null || i == 2 || d == null || (kc4Var = (kc4) this.f) == null || !d.a.equals(kc4Var.a)) {
            kw4 kw4Var2 = (kw4) this.e;
            if (kw4Var2 != null && d == null && i == 0 && ((jw4) this.c).equals(kw4Var2.d)) {
                long[] a = o37Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = o37Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                kw4 kw4Var3 = (kw4) this.e;
                lv4[] lv4VarArr = kw4Var3.a;
                lv4[] lv4VarArr2 = kw4Var3.b;
                long[] jArr = new long[lv4VarArr.length + lv4VarArr2.length];
                int length = lv4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = lv4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = lv4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = lv4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        vn3 b = o37Var.b("generation_modified > ?", new String[]{Long.toString(((kc4) this.f).b)});
        lv4[] lv4VarArr3 = (lv4[]) b.c;
        lv4[] lv4VarArr4 = (lv4[]) b.b;
        long[] a3 = o37Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = o37Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[lv4VarArr4.length + lv4VarArr3.length];
        int length3 = lv4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = lv4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = lv4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = lv4VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            o37 o37Var2 = o37Var;
            if (((kw4) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            o37Var = o37Var2;
        }
        o37 o37Var3 = o37Var;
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
                o37Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            o37 o37Var4 = o37Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                o37Var4 = o37Var4;
                o37Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            vn3Var = new vn3(arrayList3.toArray(new lv4[0]), arrayList6.toArray(new lv4[0]), (Object) hashMap, (byte) 5);
        } else {
            vn3Var = null;
        }
        lv4[] lv4VarArr5 = vn3Var != null ? (lv4[]) vn3Var.b : null;
        if (lv4VarArr5 != null && lv4VarArr5.length != 0) {
            lv4[] lv4VarArr6 = (lv4[]) Arrays.copyOf(lv4VarArr4, lv4VarArr4.length + lv4VarArr5.length);
            System.arraycopy(lv4VarArr5, 0, lv4VarArr6, lv4VarArr4.length, lv4VarArr5.length);
            lv4VarArr4 = lv4VarArr6;
        }
        lv4[] lv4VarArr7 = vn3Var != null ? (lv4[]) vn3Var.c : null;
        if (lv4VarArr7 != null && lv4VarArr7.length != 0) {
            lv4[] lv4VarArr8 = (lv4[]) Arrays.copyOf(lv4VarArr3, lv4VarArr3.length + lv4VarArr7.length);
            System.arraycopy(lv4VarArr7, 0, lv4VarArr8, lv4VarArr3.length, lv4VarArr7.length);
            lv4VarArr3 = lv4VarArr8;
        }
        lv4[] a5 = hkd.a(((kw4) this.e).a, lv4VarArr4, copyOf2);
        lv4[] a6 = hkd.a(((kw4) this.e).b, lv4VarArr3, copyOf2);
        int length6 = lv4VarArr4.length + lv4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((kw4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (vn3Var != null) {
            hashMap2.putAll((HashMap) vn3Var.d);
        }
        kw4 kw4Var4 = (kw4) this.e;
        if (a5 != kw4Var4.a || a6 != kw4Var4.b || !hashMap2.equals(kw4Var4.c) || !((jw4) this.c).equals(((kw4) this.e).d)) {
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
        z74 z74Var = ((q74) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        z74Var.y1();
        z74Var.l.h.b(40, intValue, 0).b();
        z74Var.m.e(21, new xd(intValue, (byte) 4));
    }

    public pw4(o37 o37Var, jw4 jw4Var, String str) {
        this.b = o37Var;
        this.c = jw4Var;
        this.d = str;
    }

    public pw4(mf9 mf9Var) {
        this.b = mf9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public pw4(Object obj, Looper looper, Looper looper2, xlb xlbVar, q74 q74Var) {
        this.b = xlbVar.a(looper, null);
        this.c = xlbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = q74Var;
    }

    public pw4(int[] iArr, x6c[] x6cVarArr, int[] iArr2, int[][][] iArr3, x6c x6cVar) {
        this.b = iArr;
        this.c = x6cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = x6cVar;
        this.a = iArr.length;
    }

    public pw4(View view) {
        this.a = -1;
        this.b = view;
        this.c = ep.a();
    }
}
