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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tz4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public tz4() {
        this.b = new zi8();
        this.c = new zi8();
        this.d = new zi8();
        this.e = new zi8();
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
    public final void a(long j, r88 r88Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                qk9 qk9Var = (qk9) priorityQueue.peek();
                String str = lbf.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            r88 r88Var2 = arrayDeque2.isEmpty() ? new r88() : (r88) arrayDeque2.pop();
            r88Var2.K(r88Var.a());
            System.arraycopy(r88Var.a, r88Var.b, r88Var2.a, 0, r88Var2.a());
            qk9 qk9Var2 = (qk9) this.f;
            if (qk9Var2 != null && j == qk9Var2.b) {
                qk9Var2.a.add(r88Var2);
                return;
            }
            qk9 qk9Var3 = arrayDeque.isEmpty() ? new qk9() : (qk9) arrayDeque.pop();
            ArrayList arrayList = qk9Var3.a;
            wyh.f(j != -9223372036854775807L);
            wyh.q(arrayList.isEmpty());
            qk9Var3.b = j;
            arrayList.add(r88Var2);
            priorityQueue.add(qk9Var3);
            this.f = qk9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((rk9) this.b).s(j, r88Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((i64) this.d) != null) {
                i64 i64Var = (i64) this.f;
                if (i64Var == null) {
                    i64Var = new i64();
                    this.f = i64Var;
                }
                i64Var.d = null;
                i64Var.c = false;
                i64Var.e = null;
                i64Var.b = false;
                WeakHashMap weakHashMap = cif.a;
                ColorStateList c = uhf.c(view);
                if (c != null) {
                    i64Var.c = true;
                    i64Var.d = c;
                }
                PorterDuff.Mode d = uhf.d(view);
                if (d != null) {
                    i64Var.b = true;
                    i64Var.e = d;
                }
                if (i64Var.c || i64Var.b) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = rq.b;
                    pn9.n(background, i64Var, drawableState);
                    return;
                }
            }
            i64 i64Var2 = (i64) this.e;
            if (i64Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = rq.b;
                pn9.n(background, i64Var2, drawableState2);
            } else {
                i64 i64Var3 = (i64) this.d;
                if (i64Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = rq.b;
                    pn9.n(background, i64Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        zi8 zi8Var = (zi8) this.b;
        if (zi8Var.f == null) {
            zi8Var.a();
        }
        float[] fArr = zi8Var.f;
        zi8 zi8Var2 = (zi8) this.c;
        if (zi8Var2.f == null) {
            zi8Var2.a();
        }
        float[] fArr2 = zi8Var2.f;
        zi8 zi8Var3 = (zi8) this.d;
        if (zi8Var3.f == null) {
            zi8Var3.a();
        }
        float[] fArr3 = zi8Var3.f;
        zi8 zi8Var4 = (zi8) this.e;
        if (zi8Var4.f == null) {
            zi8Var4.a();
        }
        float[] fArr4 = zi8Var4.f;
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
            qk9 qk9Var = (qk9) priorityQueue.poll();
            String str = lbf.a;
            int i2 = 0;
            while (true) {
                arrayList = qk9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((rk9) this.b).s(qk9Var.b, (r88) arrayList.get(i2));
                ((ArrayDeque) this.c).push((r88) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            qk9 qk9Var2 = (qk9) this.f;
            if (qk9Var2 != null && qk9Var2.b == qk9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(qk9Var);
        }
    }

    public final hcf e(ef4 ef4Var) {
        cl2 b = ((w77) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        py4[] py4VarArr = (py4[]) b.b;
        py4[] l = l(py4VarArr);
        py4[] py4VarArr2 = (py4[]) b.c;
        py4[] l2 = l(py4VarArr2);
        b23 b23Var = py4.k;
        Arrays.sort(l, b23Var);
        Arrays.sort(l2, b23Var);
        int length = py4VarArr.length + py4VarArr2.length;
        this.f = ef4Var;
        oz4 oz4Var = (oz4) this.e;
        if (oz4Var != null && Arrays.equals(l, oz4Var.a) && Arrays.equals(l2, ((oz4) this.e).b) && hashMap.equals(((oz4) this.e).c) && ((nz4) this.c).equals(((oz4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        i64 i64Var = (i64) this.e;
        if (i64Var != null) {
            return (ColorStateList) i64Var.d;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        i64 i64Var = (i64) this.e;
        if (i64Var != null) {
            return (PorterDuff.Mode) i64Var.e;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = dc9.z;
        cc7 L = cc7.L(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) L.c;
        View view2 = (View) this.b;
        cif.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) L.c, i);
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
                uhf.f(view, L.x(1));
            }
            if (typedArray.hasValue(2)) {
                uhf.g(view, tu3.b(typedArray.getInt(2, -1), null));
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

    public final hcf k(py4[] py4VarArr, py4[] py4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (py4 py4Var : py4VarArr) {
            hashMap2.put(Integer.valueOf(py4Var.b), (String) hashMap.get(Integer.valueOf(py4Var.b)));
        }
        for (py4 py4Var2 : py4VarArr2) {
            hashMap2.put(Integer.valueOf(py4Var2.b), (String) hashMap.get(Integer.valueOf(py4Var2.b)));
        }
        this.a++;
        oz4 b = oz4.b(py4VarArr, py4VarArr2, hashMap2, (String) this.d, (nz4) this.c, (oz4) this.e);
        this.e = b;
        hcf hcfVar = new hcf();
        hcfVar.c = b;
        hcfVar.a = z;
        hcfVar.b = i;
        return hcfVar;
    }

    public final py4[] l(py4[] py4VarArr) {
        py4[] py4VarArr2 = (py4[]) py4VarArr.clone();
        if (((oz4) this.e) != null) {
            for (int i = 0; i < py4VarArr2.length; i++) {
                oz4 oz4Var = (oz4) this.e;
                py4 py4Var = py4VarArr2[i];
                py4 c = oz4Var.c(py4Var.a, py4Var.c);
                if (c != null && c.c(py4VarArr2[i])) {
                    py4VarArr2[i] = c;
                }
            }
        }
        return py4VarArr2;
    }

    public final void m(Runnable runnable) {
        krb krbVar = (krb) this.b;
        if (krbVar.a.getLooper().getThread().isAlive()) {
            krbVar.f(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            i64 i64Var = (i64) this.d;
            if (i64Var == null) {
                i64Var = new i64();
                this.d = i64Var;
            }
            i64Var.d = colorStateList;
            i64Var.c = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        wyh.q(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        i64 i64Var = (i64) this.e;
        if (i64Var == null) {
            i64Var = new i64();
            this.e = i64Var;
        }
        i64Var.d = colorStateList;
        i64Var.c = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        i64 i64Var = (i64) this.e;
        if (i64Var == null) {
            i64Var = new i64();
            this.e = i64Var;
        }
        i64Var.e = mode;
        i64Var.b = true;
        b();
    }

    public final boolean r() {
        return ((zi8) this.b).b() && ((zi8) this.c).b() && ((zi8) this.d).b() && ((zi8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f8, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hcf s(int i) {
        ef4 ef4Var;
        cl2 cl2Var;
        String str;
        String str2;
        String str3;
        w77 w77Var = (w77) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = w77Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            oz4 oz4Var = (oz4) this.e;
            if (oz4Var != null && oz4Var.a.length == 0 && oz4Var.b.length == 0) {
                return null;
            }
            return k(new py4[0], new py4[0], new HashMap(), true, 0);
        }
        ef4 d = w77Var.d();
        if (((oz4) this.e) == null || i == 2 || d == null || (ef4Var = (ef4) this.f) == null || !d.a.equals(ef4Var.a)) {
            oz4 oz4Var2 = (oz4) this.e;
            if (oz4Var2 != null && d == null && i == 0 && ((nz4) this.c).equals(oz4Var2.d)) {
                long[] a = w77Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = w77Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                oz4 oz4Var3 = (oz4) this.e;
                py4[] py4VarArr = oz4Var3.a;
                py4[] py4VarArr2 = oz4Var3.b;
                long[] jArr = new long[py4VarArr.length + py4VarArr2.length];
                int length = py4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = py4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = py4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = py4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        cl2 b = w77Var.b("generation_modified > ?", new String[]{Long.toString(((ef4) this.f).b)});
        py4[] py4VarArr3 = (py4[]) b.c;
        py4[] py4VarArr4 = (py4[]) b.b;
        long[] a3 = w77Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = w77Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[py4VarArr4.length + py4VarArr3.length];
        int length3 = py4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = py4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = py4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = py4VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            w77 w77Var2 = w77Var;
            if (((oz4) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            w77Var = w77Var2;
        }
        w77 w77Var3 = w77Var;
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
                w77Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            w77 w77Var4 = w77Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                w77Var4 = w77Var4;
                w77Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            cl2Var = new cl2(arrayList3.toArray(new py4[0]), arrayList6.toArray(new py4[0]), (Object) hashMap, (byte) 13);
        } else {
            cl2Var = null;
        }
        py4[] py4VarArr5 = cl2Var != null ? (py4[]) cl2Var.b : null;
        if (py4VarArr5 != null && py4VarArr5.length != 0) {
            py4[] py4VarArr6 = (py4[]) Arrays.copyOf(py4VarArr4, py4VarArr4.length + py4VarArr5.length);
            System.arraycopy(py4VarArr5, 0, py4VarArr6, py4VarArr4.length, py4VarArr5.length);
            py4VarArr4 = py4VarArr6;
        }
        py4[] py4VarArr7 = cl2Var != null ? (py4[]) cl2Var.c : null;
        if (py4VarArr7 != null && py4VarArr7.length != 0) {
            py4[] py4VarArr8 = (py4[]) Arrays.copyOf(py4VarArr3, py4VarArr3.length + py4VarArr7.length);
            System.arraycopy(py4VarArr7, 0, py4VarArr8, py4VarArr3.length, py4VarArr7.length);
            py4VarArr3 = py4VarArr8;
        }
        py4[] a5 = zfg.a(((oz4) this.e).a, py4VarArr4, copyOf2);
        py4[] a6 = zfg.a(((oz4) this.e).b, py4VarArr3, copyOf2);
        int length6 = py4VarArr4.length + py4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((oz4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (cl2Var != null) {
            hashMap2.putAll((HashMap) cl2Var.d);
        }
        oz4 oz4Var4 = (oz4) this.e;
        if (a5 != oz4Var4.a || a6 != oz4Var4.b || !hashMap2.equals(oz4Var4.c) || !((nz4) this.c).equals(((oz4) this.e).d)) {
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
        fa4 fa4Var = ((v94) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        fa4Var.B1();
        fa4Var.l.h.b(40, intValue, 0).b();
        fa4Var.m.e(21, new xf(intValue, (byte) 5));
    }

    public tz4(w77 w77Var, nz4 nz4Var, String str) {
        this.b = w77Var;
        this.c = nz4Var;
        this.d = str;
    }

    public tz4(rk9 rk9Var) {
        this.b = rk9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public tz4(Object obj, Looper looper, Looper looper2, irb irbVar, v94 v94Var) {
        this.b = irbVar.a(looper, null);
        this.c = irbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = v94Var;
    }

    public tz4(int[] iArr, b0f[] b0fVarArr, int[] iArr2, int[][][] iArr3, b0f b0fVar) {
        this.b = iArr;
        this.c = b0fVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = b0fVar;
        this.a = iArr.length;
    }

    public tz4(View view) {
        this.a = -1;
        this.b = view;
        this.c = rq.a();
    }
}
