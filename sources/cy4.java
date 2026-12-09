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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class cy4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public cy4() {
        this.b = new tg8();
        this.c = new tg8();
        this.d = new tg8();
        this.e = new tg8();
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
    public final void a(long j, z58 z58Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                vi9 vi9Var = (vi9) priorityQueue.peek();
                String str = wkc.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            z58 z58Var2 = arrayDeque2.isEmpty() ? new z58() : (z58) arrayDeque2.pop();
            z58Var2.K(z58Var.a());
            System.arraycopy(z58Var.a, z58Var.b, z58Var2.a, 0, z58Var2.a());
            vi9 vi9Var2 = (vi9) this.f;
            if (vi9Var2 != null && j == vi9Var2.b) {
                vi9Var2.a.add(z58Var2);
                return;
            }
            vi9 vi9Var3 = arrayDeque.isEmpty() ? new vi9() : (vi9) arrayDeque.pop();
            ArrayList arrayList = vi9Var3.a;
            p5f.f(j != -9223372036854775807L);
            p5f.p(arrayList.isEmpty());
            vi9Var3.b = j;
            arrayList.add(z58Var2);
            priorityQueue.add(vi9Var3);
            this.f = vi9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((wi9) this.b).q(j, z58Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((o54) this.d) != null) {
                o54 o54Var = (o54) this.f;
                if (o54Var == null) {
                    o54Var = new o54();
                    this.f = o54Var;
                }
                o54Var.c = null;
                o54Var.b = false;
                o54Var.d = null;
                o54Var.a = false;
                WeakHashMap weakHashMap = aqc.a;
                ColorStateList c = spc.c(view);
                if (c != null) {
                    o54Var.b = true;
                    o54Var.c = c;
                }
                PorterDuff.Mode d = spc.d(view);
                if (d != null) {
                    o54Var.a = true;
                    o54Var.d = d;
                }
                if (o54Var.b || o54Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = eq.b;
                    rl9.n(background, o54Var, drawableState);
                    return;
                }
            }
            o54 o54Var2 = (o54) this.e;
            if (o54Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = eq.b;
                rl9.n(background, o54Var2, drawableState2);
            } else {
                o54 o54Var3 = (o54) this.d;
                if (o54Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = eq.b;
                    rl9.n(background, o54Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        tg8 tg8Var = (tg8) this.b;
        if (tg8Var.f == null) {
            tg8Var.a();
        }
        float[] fArr = tg8Var.f;
        tg8 tg8Var2 = (tg8) this.c;
        if (tg8Var2.f == null) {
            tg8Var2.a();
        }
        float[] fArr2 = tg8Var2.f;
        tg8 tg8Var3 = (tg8) this.d;
        if (tg8Var3.f == null) {
            tg8Var3.a();
        }
        float[] fArr3 = tg8Var3.f;
        tg8 tg8Var4 = (tg8) this.e;
        if (tg8Var4.f == null) {
            tg8Var4.a();
        }
        float[] fArr4 = tg8Var4.f;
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
            vi9 vi9Var = (vi9) priorityQueue.poll();
            String str = wkc.a;
            int i2 = 0;
            while (true) {
                arrayList = vi9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((wi9) this.b).q(vi9Var.b, (z58) arrayList.get(i2));
                ((ArrayDeque) this.c).push((z58) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            vi9 vi9Var2 = (vi9) this.f;
            if (vi9Var2 != null && vi9Var2.b == vi9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(vi9Var);
        }
    }

    public final tlc e(wd4 wd4Var) {
        xo3 b = ((c67) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        xw4[] xw4VarArr = (xw4[]) b.b;
        xw4[] l = l(xw4VarArr);
        xw4[] xw4VarArr2 = (xw4[]) b.c;
        xw4[] l2 = l(xw4VarArr2);
        l23 l23Var = xw4.k;
        Arrays.sort(l, l23Var);
        Arrays.sort(l2, l23Var);
        int length = xw4VarArr.length + xw4VarArr2.length;
        this.f = wd4Var;
        xx4 xx4Var = (xx4) this.e;
        if (xx4Var != null && Arrays.equals(l, xx4Var.a) && Arrays.equals(l2, ((xx4) this.e).b) && hashMap.equals(((xx4) this.e).c) && ((wx4) this.c).equals(((xx4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        o54 o54Var = (o54) this.e;
        if (o54Var != null) {
            return (ColorStateList) o54Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        o54 o54Var = (o54) this.e;
        if (o54Var != null) {
            return (PorterDuff.Mode) o54Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = da9.z;
        kv9 v = kv9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        aqc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                eq eqVar = (eq) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (eqVar) {
                    try {
                        i2 = eqVar.a.i(context2, i3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                spc.f(view, v.l(1));
            }
            if (typedArray.hasValue(2)) {
                spc.g(view, nt3.b(typedArray.getInt(2, -1), null));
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
        eq eqVar = (eq) this.c;
        if (eqVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (eqVar) {
                colorStateList = eqVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final tlc k(xw4[] xw4VarArr, xw4[] xw4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (xw4 xw4Var : xw4VarArr) {
            hashMap2.put(Integer.valueOf(xw4Var.b), (String) hashMap.get(Integer.valueOf(xw4Var.b)));
        }
        for (xw4 xw4Var2 : xw4VarArr2) {
            hashMap2.put(Integer.valueOf(xw4Var2.b), (String) hashMap.get(Integer.valueOf(xw4Var2.b)));
        }
        this.a++;
        xx4 b = xx4.b(xw4VarArr, xw4VarArr2, hashMap2, (String) this.d, (wx4) this.c, (xx4) this.e);
        this.e = b;
        tlc tlcVar = new tlc();
        tlcVar.c = b;
        tlcVar.a = z;
        tlcVar.b = i;
        return tlcVar;
    }

    public final xw4[] l(xw4[] xw4VarArr) {
        xw4[] xw4VarArr2 = (xw4[]) xw4VarArr.clone();
        if (((xx4) this.e) != null) {
            for (int i = 0; i < xw4VarArr2.length; i++) {
                xx4 xx4Var = (xx4) this.e;
                xw4 xw4Var = xw4VarArr2[i];
                xw4 c = xx4Var.c(xw4Var.a, xw4Var.c);
                if (c != null && c.c(xw4VarArr2[i])) {
                    xw4VarArr2[i] = c;
                }
            }
        }
        return xw4VarArr2;
    }

    public final void m(Runnable runnable) {
        kpb kpbVar = (kpb) this.b;
        if (kpbVar.a.getLooper().getThread().isAlive()) {
            kpbVar.e(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            o54 o54Var = (o54) this.d;
            if (o54Var == null) {
                o54Var = new o54();
                this.d = o54Var;
            }
            o54Var.c = colorStateList;
            o54Var.b = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        p5f.p(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        o54 o54Var = (o54) this.e;
        if (o54Var == null) {
            o54Var = new o54();
            this.e = o54Var;
        }
        o54Var.c = colorStateList;
        o54Var.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        o54 o54Var = (o54) this.e;
        if (o54Var == null) {
            o54Var = new o54();
            this.e = o54Var;
        }
        o54Var.d = mode;
        o54Var.a = true;
        b();
    }

    public final boolean r() {
        return ((tg8) this.b).b() && ((tg8) this.c).b() && ((tg8) this.d).b() && ((tg8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f7, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tlc s(int i) {
        wd4 wd4Var;
        xo3 xo3Var;
        String str;
        String str2;
        String str3;
        c67 c67Var = (c67) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = c67Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            xx4 xx4Var = (xx4) this.e;
            if (xx4Var != null && xx4Var.a.length == 0 && xx4Var.b.length == 0) {
                return null;
            }
            return k(new xw4[0], new xw4[0], new HashMap(), true, 0);
        }
        wd4 d = c67Var.d();
        if (((xx4) this.e) == null || i == 2 || d == null || (wd4Var = (wd4) this.f) == null || !d.a.equals(wd4Var.a)) {
            xx4 xx4Var2 = (xx4) this.e;
            if (xx4Var2 != null && d == null && i == 0 && ((wx4) this.c).equals(xx4Var2.d)) {
                long[] a = c67Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = c67Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                xx4 xx4Var3 = (xx4) this.e;
                xw4[] xw4VarArr = xx4Var3.a;
                xw4[] xw4VarArr2 = xx4Var3.b;
                long[] jArr = new long[xw4VarArr.length + xw4VarArr2.length];
                int length = xw4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = xw4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = xw4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = xw4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        xo3 b = c67Var.b("generation_modified > ?", new String[]{Long.toString(((wd4) this.f).b)});
        xw4[] xw4VarArr3 = (xw4[]) b.c;
        xw4[] xw4VarArr4 = (xw4[]) b.b;
        long[] a3 = c67Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = c67Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[xw4VarArr4.length + xw4VarArr3.length];
        int length3 = xw4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = xw4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = xw4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = xw4VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            c67 c67Var2 = c67Var;
            if (((xx4) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            c67Var = c67Var2;
        }
        c67 c67Var3 = c67Var;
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
                c67Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            c67 c67Var4 = c67Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                c67Var4 = c67Var4;
                c67Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            xo3Var = new xo3(arrayList3.toArray(new xw4[0]), arrayList6.toArray(new xw4[0]), (Object) hashMap, (byte) 5);
        } else {
            xo3Var = null;
        }
        xw4[] xw4VarArr5 = xo3Var != null ? (xw4[]) xo3Var.b : null;
        if (xw4VarArr5 != null && xw4VarArr5.length != 0) {
            xw4[] xw4VarArr6 = (xw4[]) Arrays.copyOf(xw4VarArr4, xw4VarArr4.length + xw4VarArr5.length);
            System.arraycopy(xw4VarArr5, 0, xw4VarArr6, xw4VarArr4.length, xw4VarArr5.length);
            xw4VarArr4 = xw4VarArr6;
        }
        xw4[] xw4VarArr7 = xo3Var != null ? (xw4[]) xo3Var.c : null;
        if (xw4VarArr7 != null && xw4VarArr7.length != 0) {
            xw4[] xw4VarArr8 = (xw4[]) Arrays.copyOf(xw4VarArr3, xw4VarArr3.length + xw4VarArr7.length);
            System.arraycopy(xw4VarArr7, 0, xw4VarArr8, xw4VarArr3.length, xw4VarArr7.length);
            xw4VarArr3 = xw4VarArr8;
        }
        xw4[] a5 = vnd.a(((xx4) this.e).a, xw4VarArr4, copyOf2);
        xw4[] a6 = vnd.a(((xx4) this.e).b, xw4VarArr3, copyOf2);
        int length6 = xw4VarArr4.length + xw4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((xx4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (xo3Var != null) {
            hashMap2.putAll((HashMap) xo3Var.d);
        }
        xx4 xx4Var4 = (xx4) this.e;
        if (a5 != xx4Var4.a || a6 != xx4Var4.b || !hashMap2.equals(xx4Var4.c) || !((wx4) this.c).equals(((xx4) this.e).d)) {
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
        b94 b94Var = ((s84) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        b94Var.y1();
        b94Var.l.h.b(40, intValue, 0).b();
        b94Var.m.e(21, new te(intValue, (byte) 4));
    }

    public cy4(c67 c67Var, wx4 wx4Var, String str) {
        this.b = c67Var;
        this.c = wx4Var;
        this.d = str;
    }

    public cy4(wi9 wi9Var) {
        this.b = wi9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public cy4(Object obj, Looper looper, Looper looper2, ipb ipbVar, s84 s84Var) {
        this.b = ipbVar.a(looper, null);
        this.c = ipbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = s84Var;
    }

    public cy4(int[] iArr, gac[] gacVarArr, int[] iArr2, int[][][] iArr3, gac gacVar) {
        this.b = iArr;
        this.c = gacVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = gacVar;
        this.a = iArr.length;
    }

    public cy4(View view) {
        this.a = -1;
        this.b = view;
        this.c = eq.a();
    }
}
