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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sx4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public sx4() {
        this.b = new hf8();
        this.c = new hf8();
        this.d = new hf8();
        this.e = new hf8();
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
    public final void a(long j, l48 l48Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                hh9 hh9Var = (hh9) priorityQueue.peek();
                String str = wjc.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            l48 l48Var2 = arrayDeque2.isEmpty() ? new l48() : (l48) arrayDeque2.pop();
            l48Var2.K(l48Var.a());
            System.arraycopy(l48Var.a, l48Var.b, l48Var2.a, 0, l48Var2.a());
            hh9 hh9Var2 = (hh9) this.f;
            if (hh9Var2 != null && j == hh9Var2.b) {
                hh9Var2.a.add(l48Var2);
                return;
            }
            hh9 hh9Var3 = arrayDeque.isEmpty() ? new hh9() : (hh9) arrayDeque.pop();
            ArrayList arrayList = hh9Var3.a;
            q4f.f(j != -9223372036854775807L);
            q4f.p(arrayList.isEmpty());
            hh9Var3.b = j;
            arrayList.add(l48Var2);
            priorityQueue.add(hh9Var3);
            this.f = hh9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((ih9) this.b).q(j, l48Var);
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
                WeakHashMap weakHashMap = zoc.a;
                ColorStateList c = roc.c(view);
                if (c != null) {
                    g54Var.b = true;
                    g54Var.c = c;
                }
                PorterDuff.Mode d = roc.d(view);
                if (d != null) {
                    g54Var.a = true;
                    g54Var.d = d;
                }
                if (g54Var.b || g54Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = sp.b;
                    mk9.n(background, g54Var, drawableState);
                    return;
                }
            }
            g54 g54Var2 = (g54) this.e;
            if (g54Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = sp.b;
                mk9.n(background, g54Var2, drawableState2);
            } else {
                g54 g54Var3 = (g54) this.d;
                if (g54Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = sp.b;
                    mk9.n(background, g54Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        hf8 hf8Var = (hf8) this.b;
        if (hf8Var.f == null) {
            hf8Var.a();
        }
        float[] fArr = hf8Var.f;
        hf8 hf8Var2 = (hf8) this.c;
        if (hf8Var2.f == null) {
            hf8Var2.a();
        }
        float[] fArr2 = hf8Var2.f;
        hf8 hf8Var3 = (hf8) this.d;
        if (hf8Var3.f == null) {
            hf8Var3.a();
        }
        float[] fArr3 = hf8Var3.f;
        hf8 hf8Var4 = (hf8) this.e;
        if (hf8Var4.f == null) {
            hf8Var4.a();
        }
        float[] fArr4 = hf8Var4.f;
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
            hh9 hh9Var = (hh9) priorityQueue.poll();
            String str = wjc.a;
            int i2 = 0;
            while (true) {
                arrayList = hh9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((ih9) this.b).q(hh9Var.b, (l48) arrayList.get(i2));
                ((ArrayDeque) this.c).push((l48) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            hh9 hh9Var2 = (hh9) this.f;
            if (hh9Var2 != null && hh9Var2.b == hh9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(hh9Var);
        }
    }

    public final skc e(od4 od4Var) {
        oo3 b = ((s47) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        nw4[] nw4VarArr = (nw4[]) b.b;
        nw4[] l = l(nw4VarArr);
        nw4[] nw4VarArr2 = (nw4[]) b.c;
        nw4[] l2 = l(nw4VarArr2);
        b23 b23Var = nw4.k;
        Arrays.sort(l, b23Var);
        Arrays.sort(l2, b23Var);
        int length = nw4VarArr.length + nw4VarArr2.length;
        this.f = od4Var;
        nx4 nx4Var = (nx4) this.e;
        if (nx4Var != null && Arrays.equals(l, nx4Var.a) && Arrays.equals(l2, ((nx4) this.e).b) && hashMap.equals(((nx4) this.e).c) && ((mx4) this.c).equals(((nx4) this.e).d)) {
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
        int[] iArr = p89.z;
        du9 u = du9.u(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) u.c;
        View view2 = (View) this.b;
        zoc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) u.c, i);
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
                roc.f(view, u.j(1));
            }
            if (typedArray.hasValue(2)) {
                roc.g(view, ft3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            u.x();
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

    public final skc k(nw4[] nw4VarArr, nw4[] nw4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (nw4 nw4Var : nw4VarArr) {
            hashMap2.put(Integer.valueOf(nw4Var.b), (String) hashMap.get(Integer.valueOf(nw4Var.b)));
        }
        for (nw4 nw4Var2 : nw4VarArr2) {
            hashMap2.put(Integer.valueOf(nw4Var2.b), (String) hashMap.get(Integer.valueOf(nw4Var2.b)));
        }
        this.a++;
        nx4 b = nx4.b(nw4VarArr, nw4VarArr2, hashMap2, (String) this.d, (mx4) this.c, (nx4) this.e);
        this.e = b;
        skc skcVar = new skc();
        skcVar.c = b;
        skcVar.a = z;
        skcVar.b = i;
        return skcVar;
    }

    public final nw4[] l(nw4[] nw4VarArr) {
        nw4[] nw4VarArr2 = (nw4[]) nw4VarArr.clone();
        if (((nx4) this.e) != null) {
            for (int i = 0; i < nw4VarArr2.length; i++) {
                nx4 nx4Var = (nx4) this.e;
                nw4 nw4Var = nw4VarArr2[i];
                nw4 c = nx4Var.c(nw4Var.a, nw4Var.c);
                if (c != null && c.c(nw4VarArr2[i])) {
                    nw4VarArr2[i] = c;
                }
            }
        }
        return nw4VarArr2;
    }

    public final void m(Runnable runnable) {
        gob gobVar = (gob) this.b;
        if (gobVar.a.getLooper().getThread().isAlive()) {
            gobVar.e(runnable);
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
        q4f.p(i >= 0);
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
        return ((hf8) this.b).b() && ((hf8) this.c).b() && ((hf8) this.d).b() && ((hf8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f7, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final skc s(int i) {
        od4 od4Var;
        oo3 oo3Var;
        String str;
        String str2;
        String str3;
        s47 s47Var = (s47) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = s47Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            nx4 nx4Var = (nx4) this.e;
            if (nx4Var != null && nx4Var.a.length == 0 && nx4Var.b.length == 0) {
                return null;
            }
            return k(new nw4[0], new nw4[0], new HashMap(), true, 0);
        }
        od4 d = s47Var.d();
        if (((nx4) this.e) == null || i == 2 || d == null || (od4Var = (od4) this.f) == null || !d.a.equals(od4Var.a)) {
            nx4 nx4Var2 = (nx4) this.e;
            if (nx4Var2 != null && d == null && i == 0 && ((mx4) this.c).equals(nx4Var2.d)) {
                long[] a = s47Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = s47Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                nx4 nx4Var3 = (nx4) this.e;
                nw4[] nw4VarArr = nx4Var3.a;
                nw4[] nw4VarArr2 = nx4Var3.b;
                long[] jArr = new long[nw4VarArr.length + nw4VarArr2.length];
                int length = nw4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = nw4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = nw4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = nw4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        oo3 b = s47Var.b("generation_modified > ?", new String[]{Long.toString(((od4) this.f).b)});
        nw4[] nw4VarArr3 = (nw4[]) b.c;
        nw4[] nw4VarArr4 = (nw4[]) b.b;
        long[] a3 = s47Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = s47Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[nw4VarArr4.length + nw4VarArr3.length];
        int length3 = nw4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = nw4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = nw4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = nw4VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            s47 s47Var2 = s47Var;
            if (((nx4) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            s47Var = s47Var2;
        }
        s47 s47Var3 = s47Var;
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
                s47Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            s47 s47Var4 = s47Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                s47Var4 = s47Var4;
                s47Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            oo3Var = new oo3(arrayList3.toArray(new nw4[0]), arrayList6.toArray(new nw4[0]), (Object) hashMap, (byte) 5);
        } else {
            oo3Var = null;
        }
        nw4[] nw4VarArr5 = oo3Var != null ? (nw4[]) oo3Var.b : null;
        if (nw4VarArr5 != null && nw4VarArr5.length != 0) {
            nw4[] nw4VarArr6 = (nw4[]) Arrays.copyOf(nw4VarArr4, nw4VarArr4.length + nw4VarArr5.length);
            System.arraycopy(nw4VarArr5, 0, nw4VarArr6, nw4VarArr4.length, nw4VarArr5.length);
            nw4VarArr4 = nw4VarArr6;
        }
        nw4[] nw4VarArr7 = oo3Var != null ? (nw4[]) oo3Var.c : null;
        if (nw4VarArr7 != null && nw4VarArr7.length != 0) {
            nw4[] nw4VarArr8 = (nw4[]) Arrays.copyOf(nw4VarArr3, nw4VarArr3.length + nw4VarArr7.length);
            System.arraycopy(nw4VarArr7, 0, nw4VarArr8, nw4VarArr3.length, nw4VarArr7.length);
            nw4VarArr3 = nw4VarArr8;
        }
        nw4[] a5 = xmd.a(((nx4) this.e).a, nw4VarArr4, copyOf2);
        nw4[] a6 = xmd.a(((nx4) this.e).b, nw4VarArr3, copyOf2);
        int length6 = nw4VarArr4.length + nw4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((nx4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (oo3Var != null) {
            hashMap2.putAll((HashMap) oo3Var.d);
        }
        nx4 nx4Var4 = (nx4) this.e;
        if (a5 != nx4Var4.a || a6 != nx4Var4.b || !hashMap2.equals(nx4Var4.c) || !((mx4) this.c).equals(((nx4) this.e).d)) {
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
        t84Var.m.e(21, new ge(intValue, (byte) 4));
    }

    public sx4(s47 s47Var, mx4 mx4Var, String str) {
        this.b = s47Var;
        this.c = mx4Var;
        this.d = str;
    }

    public sx4(ih9 ih9Var) {
        this.b = ih9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public sx4(Object obj, Looper looper, Looper looper2, eob eobVar, k84 k84Var) {
        this.b = eobVar.a(looper, null);
        this.c = eobVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = k84Var;
    }

    public sx4(int[] iArr, g9c[] g9cVarArr, int[] iArr2, int[][][] iArr3, g9c g9cVar) {
        this.b = iArr;
        this.c = g9cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = g9cVar;
        this.a = iArr.length;
    }

    public sx4(View view) {
        this.a = -1;
        this.b = view;
        this.c = sp.a();
    }
}
