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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ix4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ix4() {
        this.b = new yd8();
        this.c = new yd8();
        this.d = new yd8();
        this.e = new yd8();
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
    public final void a(long j, c38 c38Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                bg9 bg9Var = (bg9) priorityQueue.peek();
                String str = gic.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            c38 c38Var2 = arrayDeque2.isEmpty() ? new c38() : (c38) arrayDeque2.pop();
            c38Var2.K(c38Var.a());
            System.arraycopy(c38Var.a, c38Var.b, c38Var2.a, 0, c38Var2.a());
            bg9 bg9Var2 = (bg9) this.f;
            if (bg9Var2 != null && j == bg9Var2.b) {
                bg9Var2.a.add(c38Var2);
                return;
            }
            bg9 bg9Var3 = arrayDeque.isEmpty() ? new bg9() : (bg9) arrayDeque.pop();
            ArrayList arrayList = bg9Var3.a;
            v2f.f(j != -9223372036854775807L);
            v2f.p(arrayList.isEmpty());
            bg9Var3.b = j;
            arrayList.add(c38Var2);
            priorityQueue.add(bg9Var3);
            this.f = bg9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((cg9) this.b).q(j, c38Var);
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
                WeakHashMap weakHashMap = jnc.a;
                ColorStateList c = bnc.c(view);
                if (c != null) {
                    f54Var.b = true;
                    f54Var.c = c;
                }
                PorterDuff.Mode d = bnc.d(view);
                if (d != null) {
                    f54Var.a = true;
                    f54Var.d = d;
                }
                if (f54Var.b || f54Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = rp.b;
                    fj9.n(background, f54Var, drawableState);
                    return;
                }
            }
            f54 f54Var2 = (f54) this.e;
            if (f54Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = rp.b;
                fj9.n(background, f54Var2, drawableState2);
            } else {
                f54 f54Var3 = (f54) this.d;
                if (f54Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = rp.b;
                    fj9.n(background, f54Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        yd8 yd8Var = (yd8) this.b;
        if (yd8Var.f == null) {
            yd8Var.a();
        }
        float[] fArr = yd8Var.f;
        yd8 yd8Var2 = (yd8) this.c;
        if (yd8Var2.f == null) {
            yd8Var2.a();
        }
        float[] fArr2 = yd8Var2.f;
        yd8 yd8Var3 = (yd8) this.d;
        if (yd8Var3.f == null) {
            yd8Var3.a();
        }
        float[] fArr3 = yd8Var3.f;
        yd8 yd8Var4 = (yd8) this.e;
        if (yd8Var4.f == null) {
            yd8Var4.a();
        }
        float[] fArr4 = yd8Var4.f;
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
            bg9 bg9Var = (bg9) priorityQueue.poll();
            String str = gic.a;
            int i2 = 0;
            while (true) {
                arrayList = bg9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((cg9) this.b).q(bg9Var.b, (c38) arrayList.get(i2));
                ((ArrayDeque) this.c).push((c38) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            bg9 bg9Var2 = (bg9) this.f;
            if (bg9Var2 != null && bg9Var2.b == bg9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(bg9Var);
        }
    }

    public final cjc e(dd4 dd4Var) {
        no3 b = ((g47) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        dw4[] dw4VarArr = (dw4[]) b.b;
        dw4[] l = l(dw4VarArr);
        dw4[] dw4VarArr2 = (dw4[]) b.c;
        dw4[] l2 = l(dw4VarArr2);
        b23 b23Var = dw4.k;
        Arrays.sort(l, b23Var);
        Arrays.sort(l2, b23Var);
        int length = dw4VarArr.length + dw4VarArr2.length;
        this.f = dd4Var;
        dx4 dx4Var = (dx4) this.e;
        if (dx4Var != null && Arrays.equals(l, dx4Var.a) && Arrays.equals(l2, ((dx4) this.e).b) && hashMap.equals(((dx4) this.e).c) && ((cx4) this.c).equals(((dx4) this.e).d)) {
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
        int[] iArr = f79.z;
        xs9 v = xs9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        jnc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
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
                bnc.f(view, v.n(1));
            }
            if (typedArray.hasValue(2)) {
                bnc.g(view, dt3.b(typedArray.getInt(2, -1), null));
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

    public final cjc k(dw4[] dw4VarArr, dw4[] dw4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (dw4 dw4Var : dw4VarArr) {
            hashMap2.put(Integer.valueOf(dw4Var.b), (String) hashMap.get(Integer.valueOf(dw4Var.b)));
        }
        for (dw4 dw4Var2 : dw4VarArr2) {
            hashMap2.put(Integer.valueOf(dw4Var2.b), (String) hashMap.get(Integer.valueOf(dw4Var2.b)));
        }
        this.a++;
        dx4 b = dx4.b(dw4VarArr, dw4VarArr2, hashMap2, (String) this.d, (cx4) this.c, (dx4) this.e);
        this.e = b;
        cjc cjcVar = new cjc();
        cjcVar.c = b;
        cjcVar.a = z;
        cjcVar.b = i;
        return cjcVar;
    }

    public final dw4[] l(dw4[] dw4VarArr) {
        dw4[] dw4VarArr2 = (dw4[]) dw4VarArr.clone();
        if (((dx4) this.e) != null) {
            for (int i = 0; i < dw4VarArr2.length; i++) {
                dx4 dx4Var = (dx4) this.e;
                dw4 dw4Var = dw4VarArr2[i];
                dw4 c = dx4Var.c(dw4Var.a, dw4Var.c);
                if (c != null && c.c(dw4VarArr2[i])) {
                    dw4VarArr2[i] = c;
                }
            }
        }
        return dw4VarArr2;
    }

    public final void m(Runnable runnable) {
        smb smbVar = (smb) this.b;
        if (smbVar.a.getLooper().getThread().isAlive()) {
            smbVar.e(runnable);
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
        v2f.p(i >= 0);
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
        return ((yd8) this.b).b() && ((yd8) this.c).b() && ((yd8) this.d).b() && ((yd8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f7, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cjc s(int i) {
        dd4 dd4Var;
        no3 no3Var;
        String str;
        String str2;
        String str3;
        g47 g47Var = (g47) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = g47Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            dx4 dx4Var = (dx4) this.e;
            if (dx4Var != null && dx4Var.a.length == 0 && dx4Var.b.length == 0) {
                return null;
            }
            return k(new dw4[0], new dw4[0], new HashMap(), true, 0);
        }
        dd4 d = g47Var.d();
        if (((dx4) this.e) == null || i == 2 || d == null || (dd4Var = (dd4) this.f) == null || !d.a.equals(dd4Var.a)) {
            dx4 dx4Var2 = (dx4) this.e;
            if (dx4Var2 != null && d == null && i == 0 && ((cx4) this.c).equals(dx4Var2.d)) {
                long[] a = g47Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = g47Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                dx4 dx4Var3 = (dx4) this.e;
                dw4[] dw4VarArr = dx4Var3.a;
                dw4[] dw4VarArr2 = dx4Var3.b;
                long[] jArr = new long[dw4VarArr.length + dw4VarArr2.length];
                int length = dw4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = dw4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = dw4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = dw4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        no3 b = g47Var.b("generation_modified > ?", new String[]{Long.toString(((dd4) this.f).b)});
        dw4[] dw4VarArr3 = (dw4[]) b.c;
        dw4[] dw4VarArr4 = (dw4[]) b.b;
        long[] a3 = g47Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = g47Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[dw4VarArr4.length + dw4VarArr3.length];
        int length3 = dw4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = dw4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = dw4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = dw4VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            g47 g47Var2 = g47Var;
            if (((dx4) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            g47Var = g47Var2;
        }
        g47 g47Var3 = g47Var;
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
                g47Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            g47 g47Var4 = g47Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                g47Var4 = g47Var4;
                g47Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            no3Var = new no3(arrayList3.toArray(new dw4[0]), arrayList6.toArray(new dw4[0]), (Object) hashMap, (byte) 5);
        } else {
            no3Var = null;
        }
        dw4[] dw4VarArr5 = no3Var != null ? (dw4[]) no3Var.b : null;
        if (dw4VarArr5 != null && dw4VarArr5.length != 0) {
            dw4[] dw4VarArr6 = (dw4[]) Arrays.copyOf(dw4VarArr4, dw4VarArr4.length + dw4VarArr5.length);
            System.arraycopy(dw4VarArr5, 0, dw4VarArr6, dw4VarArr4.length, dw4VarArr5.length);
            dw4VarArr4 = dw4VarArr6;
        }
        dw4[] dw4VarArr7 = no3Var != null ? (dw4[]) no3Var.c : null;
        if (dw4VarArr7 != null && dw4VarArr7.length != 0) {
            dw4[] dw4VarArr8 = (dw4[]) Arrays.copyOf(dw4VarArr3, dw4VarArr3.length + dw4VarArr7.length);
            System.arraycopy(dw4VarArr7, 0, dw4VarArr8, dw4VarArr3.length, dw4VarArr7.length);
            dw4VarArr3 = dw4VarArr8;
        }
        dw4[] a5 = hld.a(((dx4) this.e).a, dw4VarArr4, copyOf2);
        dw4[] a6 = hld.a(((dx4) this.e).b, dw4VarArr3, copyOf2);
        int length6 = dw4VarArr4.length + dw4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((dx4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (no3Var != null) {
            hashMap2.putAll((HashMap) no3Var.d);
        }
        dx4 dx4Var4 = (dx4) this.e;
        if (a5 != dx4Var4.a || a6 != dx4Var4.b || !hashMap2.equals(dx4Var4.c) || !((cx4) this.c).equals(((dx4) this.e).d)) {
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

    public ix4(g47 g47Var, cx4 cx4Var, String str) {
        this.b = g47Var;
        this.c = cx4Var;
        this.d = str;
    }

    public ix4(cg9 cg9Var) {
        this.b = cg9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public ix4(Object obj, Looper looper, Looper looper2, qmb qmbVar, k84 k84Var) {
        this.b = qmbVar.a(looper, null);
        this.c = qmbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = k84Var;
    }

    public ix4(int[] iArr, r7c[] r7cVarArr, int[] iArr2, int[][][] iArr3, r7c r7cVar) {
        this.b = iArr;
        this.c = r7cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = r7cVar;
        this.a = iArr.length;
    }

    public ix4(View view) {
        this.a = -1;
        this.b = view;
        this.c = rp.a();
    }
}
