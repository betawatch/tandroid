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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class kx4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public kx4() {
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
            v2f.f(j != -9223372036854775807L);
            v2f.p(arrayList.isEmpty());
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
            if (((g54) this.d) != null) {
                g54 g54Var = (g54) this.f;
                if (g54Var == null) {
                    g54Var = new g54();
                    this.f = g54Var;
                }
                g54Var.c = null;
                g54Var.b = false;
                g54Var.d = null;
                g54Var.a = false;
                WeakHashMap weakHashMap = knc.a;
                ColorStateList c = cnc.c(view);
                if (c != null) {
                    g54Var.b = true;
                    g54Var.c = c;
                }
                PorterDuff.Mode d = cnc.d(view);
                if (d != null) {
                    g54Var.a = true;
                    g54Var.d = d;
                }
                if (g54Var.b || g54Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = sp.b;
                    gj9.n(background, g54Var, drawableState);
                    return;
                }
            }
            g54 g54Var2 = (g54) this.e;
            if (g54Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = sp.b;
                gj9.n(background, g54Var2, drawableState2);
            } else {
                g54 g54Var3 = (g54) this.d;
                if (g54Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = sp.b;
                    gj9.n(background, g54Var3, drawableState3);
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
        oo3 b = ((i47) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        fw4[] fw4VarArr = (fw4[]) b.b;
        fw4[] l = l(fw4VarArr);
        fw4[] fw4VarArr2 = (fw4[]) b.c;
        fw4[] l2 = l(fw4VarArr2);
        c23 c23Var = fw4.k;
        Arrays.sort(l, c23Var);
        Arrays.sort(l2, c23Var);
        int length = fw4VarArr.length + fw4VarArr2.length;
        this.f = ed4Var;
        fx4 fx4Var = (fx4) this.e;
        if (fx4Var != null && Arrays.equals(l, fx4Var.a) && Arrays.equals(l2, ((fx4) this.e).b) && hashMap.equals(((fx4) this.e).c) && ((ex4) this.c).equals(((fx4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        g54 g54Var = (g54) this.e;
        if (g54Var != null) {
            return (ColorStateList) g54Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        g54 g54Var = (g54) this.e;
        if (g54Var != null) {
            return (PorterDuff.Mode) g54Var.d;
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
                sp spVar = (sp) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (spVar) {
                    try {
                        i2 = spVar.a.i(context2, i3);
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
                cnc.g(view, et3.b(typedArray.getInt(2, -1), null));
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
        sp spVar = (sp) this.c;
        if (spVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (spVar) {
                colorStateList = spVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final djc k(fw4[] fw4VarArr, fw4[] fw4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (fw4 fw4Var : fw4VarArr) {
            hashMap2.put(Integer.valueOf(fw4Var.b), (String) hashMap.get(Integer.valueOf(fw4Var.b)));
        }
        for (fw4 fw4Var2 : fw4VarArr2) {
            hashMap2.put(Integer.valueOf(fw4Var2.b), (String) hashMap.get(Integer.valueOf(fw4Var2.b)));
        }
        this.a++;
        fx4 b = fx4.b(fw4VarArr, fw4VarArr2, hashMap2, (String) this.d, (ex4) this.c, (fx4) this.e);
        this.e = b;
        djc djcVar = new djc();
        djcVar.c = b;
        djcVar.a = z;
        djcVar.b = i;
        return djcVar;
    }

    public final fw4[] l(fw4[] fw4VarArr) {
        fw4[] fw4VarArr2 = (fw4[]) fw4VarArr.clone();
        if (((fx4) this.e) != null) {
            for (int i = 0; i < fw4VarArr2.length; i++) {
                fx4 fx4Var = (fx4) this.e;
                fw4 fw4Var = fw4VarArr2[i];
                fw4 c = fx4Var.c(fw4Var.a, fw4Var.c);
                if (c != null && c.c(fw4VarArr2[i])) {
                    fw4VarArr2[i] = c;
                }
            }
        }
        return fw4VarArr2;
    }

    public final void m(Runnable runnable) {
        tmb tmbVar = (tmb) this.b;
        if (tmbVar.a.getLooper().getThread().isAlive()) {
            tmbVar.e(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            g54 g54Var = (g54) this.d;
            if (g54Var == null) {
                g54Var = new g54();
                this.d = g54Var;
            }
            g54Var.c = colorStateList;
            g54Var.b = true;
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
        g54 g54Var = (g54) this.e;
        if (g54Var == null) {
            g54Var = new g54();
            this.e = g54Var;
        }
        g54Var.c = colorStateList;
        g54Var.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        g54 g54Var = (g54) this.e;
        if (g54Var == null) {
            g54Var = new g54();
            this.e = g54Var;
        }
        g54Var.d = mode;
        g54Var.a = true;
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
        oo3 oo3Var;
        String str;
        String str2;
        String str3;
        i47 i47Var = (i47) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = i47Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            fx4 fx4Var = (fx4) this.e;
            if (fx4Var != null && fx4Var.a.length == 0 && fx4Var.b.length == 0) {
                return null;
            }
            return k(new fw4[0], new fw4[0], new HashMap(), true, 0);
        }
        ed4 d = i47Var.d();
        if (((fx4) this.e) == null || i == 2 || d == null || (ed4Var = (ed4) this.f) == null || !d.a.equals(ed4Var.a)) {
            fx4 fx4Var2 = (fx4) this.e;
            if (fx4Var2 != null && d == null && i == 0 && ((ex4) this.c).equals(fx4Var2.d)) {
                long[] a = i47Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = i47Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                fx4 fx4Var3 = (fx4) this.e;
                fw4[] fw4VarArr = fx4Var3.a;
                fw4[] fw4VarArr2 = fx4Var3.b;
                long[] jArr = new long[fw4VarArr.length + fw4VarArr2.length];
                int length = fw4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = fw4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = fw4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = fw4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        oo3 b = i47Var.b("generation_modified > ?", new String[]{Long.toString(((ed4) this.f).b)});
        fw4[] fw4VarArr3 = (fw4[]) b.c;
        fw4[] fw4VarArr4 = (fw4[]) b.b;
        long[] a3 = i47Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = i47Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[fw4VarArr4.length + fw4VarArr3.length];
        int length3 = fw4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = fw4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = fw4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = fw4VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            i47 i47Var2 = i47Var;
            if (((fx4) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            i47Var = i47Var2;
        }
        i47 i47Var3 = i47Var;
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
                i47Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            i47 i47Var4 = i47Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                i47Var4 = i47Var4;
                i47Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            oo3Var = new oo3(arrayList3.toArray(new fw4[0]), arrayList6.toArray(new fw4[0]), (Object) hashMap, (byte) 5);
        } else {
            oo3Var = null;
        }
        fw4[] fw4VarArr5 = oo3Var != null ? (fw4[]) oo3Var.b : null;
        if (fw4VarArr5 != null && fw4VarArr5.length != 0) {
            fw4[] fw4VarArr6 = (fw4[]) Arrays.copyOf(fw4VarArr4, fw4VarArr4.length + fw4VarArr5.length);
            System.arraycopy(fw4VarArr5, 0, fw4VarArr6, fw4VarArr4.length, fw4VarArr5.length);
            fw4VarArr4 = fw4VarArr6;
        }
        fw4[] fw4VarArr7 = oo3Var != null ? (fw4[]) oo3Var.c : null;
        if (fw4VarArr7 != null && fw4VarArr7.length != 0) {
            fw4[] fw4VarArr8 = (fw4[]) Arrays.copyOf(fw4VarArr3, fw4VarArr3.length + fw4VarArr7.length);
            System.arraycopy(fw4VarArr7, 0, fw4VarArr8, fw4VarArr3.length, fw4VarArr7.length);
            fw4VarArr3 = fw4VarArr8;
        }
        fw4[] a5 = hld.a(((fx4) this.e).a, fw4VarArr4, copyOf2);
        fw4[] a6 = hld.a(((fx4) this.e).b, fw4VarArr3, copyOf2);
        int length6 = fw4VarArr4.length + fw4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((fx4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (oo3Var != null) {
            hashMap2.putAll((HashMap) oo3Var.d);
        }
        fx4 fx4Var4 = (fx4) this.e;
        if (a5 != fx4Var4.a || a6 != fx4Var4.b || !hashMap2.equals(fx4Var4.c) || !((ex4) this.c).equals(((fx4) this.e).d)) {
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
        u84 u84Var = ((l84) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        u84Var.y1();
        u84Var.l.h.b(40, intValue, 0).b();
        u84Var.m.e(21, new ge(intValue, (byte) 4));
    }

    public kx4(i47 i47Var, ex4 ex4Var, String str) {
        this.b = i47Var;
        this.c = ex4Var;
        this.d = str;
    }

    public kx4(dg9 dg9Var) {
        this.b = dg9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public kx4(Object obj, Looper looper, Looper looper2, rmb rmbVar, l84 l84Var) {
        this.b = rmbVar.a(looper, null);
        this.c = rmbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = l84Var;
    }

    public kx4(int[] iArr, s7c[] s7cVarArr, int[] iArr2, int[][][] iArr3, s7c s7cVar) {
        this.b = iArr;
        this.c = s7cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = s7cVar;
        this.a = iArr.length;
    }

    public kx4(View view) {
        this.a = -1;
        this.b = view;
        this.c = sp.a();
    }
}
