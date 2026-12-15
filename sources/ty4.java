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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ty4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ty4() {
        this.b = new rh8();
        this.c = new rh8();
        this.d = new rh8();
        this.e = new rh8();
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
    public final void a(long j, v68 v68Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                uj9 uj9Var = (uj9) priorityQueue.peek();
                String str = smc.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            v68 v68Var2 = arrayDeque2.isEmpty() ? new v68() : (v68) arrayDeque2.pop();
            v68Var2.K(v68Var.a());
            System.arraycopy(v68Var.a, v68Var.b, v68Var2.a, 0, v68Var2.a());
            uj9 uj9Var2 = (uj9) this.f;
            if (uj9Var2 != null && j == uj9Var2.b) {
                uj9Var2.a.add(v68Var2);
                return;
            }
            uj9 uj9Var3 = arrayDeque.isEmpty() ? new uj9() : (uj9) arrayDeque.pop();
            ArrayList arrayList = uj9Var3.a;
            o7f.f(j != -9223372036854775807L);
            o7f.p(arrayList.isEmpty());
            uj9Var3.b = j;
            arrayList.add(v68Var2);
            priorityQueue.add(uj9Var3);
            this.f = uj9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((vj9) this.b).u(j, v68Var);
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
                WeakHashMap weakHashMap = vrc.a;
                ColorStateList c = nrc.c(view);
                if (c != null) {
                    d64Var.b = true;
                    d64Var.c = c;
                }
                PorterDuff.Mode d = nrc.d(view);
                if (d != null) {
                    d64Var.a = true;
                    d64Var.d = d;
                }
                if (d64Var.b || d64Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = fq.b;
                    sm9.n(background, d64Var, drawableState);
                    return;
                }
            }
            d64 d64Var2 = (d64) this.e;
            if (d64Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = fq.b;
                sm9.n(background, d64Var2, drawableState2);
            } else {
                d64 d64Var3 = (d64) this.d;
                if (d64Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = fq.b;
                    sm9.n(background, d64Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        rh8 rh8Var = (rh8) this.b;
        if (rh8Var.f == null) {
            rh8Var.a();
        }
        float[] fArr = rh8Var.f;
        rh8 rh8Var2 = (rh8) this.c;
        if (rh8Var2.f == null) {
            rh8Var2.a();
        }
        float[] fArr2 = rh8Var2.f;
        rh8 rh8Var3 = (rh8) this.d;
        if (rh8Var3.f == null) {
            rh8Var3.a();
        }
        float[] fArr3 = rh8Var3.f;
        rh8 rh8Var4 = (rh8) this.e;
        if (rh8Var4.f == null) {
            rh8Var4.a();
        }
        float[] fArr4 = rh8Var4.f;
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
            uj9 uj9Var = (uj9) priorityQueue.poll();
            String str = smc.a;
            int i2 = 0;
            while (true) {
                arrayList = uj9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((vj9) this.b).u(uj9Var.b, (v68) arrayList.get(i2));
                ((ArrayDeque) this.c).push((v68) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            uj9 uj9Var2 = (uj9) this.f;
            if (uj9Var2 != null && uj9Var2.b == uj9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(uj9Var);
        }
    }

    public final pnc e(me4 me4Var) {
        lp3 b = ((r67) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        nx4[] nx4VarArr = (nx4[]) b.b;
        nx4[] l = l(nx4VarArr);
        nx4[] nx4VarArr2 = (nx4[]) b.c;
        nx4[] l2 = l(nx4VarArr2);
        v23 v23Var = nx4.k;
        Arrays.sort(l, v23Var);
        Arrays.sort(l2, v23Var);
        int length = nx4VarArr.length + nx4VarArr2.length;
        this.f = me4Var;
        oy4 oy4Var = (oy4) this.e;
        if (oy4Var != null && Arrays.equals(l, oy4Var.a) && Arrays.equals(l2, ((oy4) this.e).b) && hashMap.equals(((oy4) this.e).c) && ((ny4) this.c).equals(((oy4) this.e).d)) {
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
        int[] iArr = bb9.z;
        en9 v = en9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        vrc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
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
                nrc.f(view, v.m(1));
            }
            if (typedArray.hasValue(2)) {
                nrc.g(view, cu3.b(typedArray.getInt(2, -1), null));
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

    public final pnc k(nx4[] nx4VarArr, nx4[] nx4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (nx4 nx4Var : nx4VarArr) {
            hashMap2.put(Integer.valueOf(nx4Var.b), (String) hashMap.get(Integer.valueOf(nx4Var.b)));
        }
        for (nx4 nx4Var2 : nx4VarArr2) {
            hashMap2.put(Integer.valueOf(nx4Var2.b), (String) hashMap.get(Integer.valueOf(nx4Var2.b)));
        }
        this.a++;
        oy4 b = oy4.b(nx4VarArr, nx4VarArr2, hashMap2, (String) this.d, (ny4) this.c, (oy4) this.e);
        this.e = b;
        pnc pncVar = new pnc();
        pncVar.c = b;
        pncVar.a = z;
        pncVar.b = i;
        return pncVar;
    }

    public final nx4[] l(nx4[] nx4VarArr) {
        nx4[] nx4VarArr2 = (nx4[]) nx4VarArr.clone();
        if (((oy4) this.e) != null) {
            for (int i = 0; i < nx4VarArr2.length; i++) {
                oy4 oy4Var = (oy4) this.e;
                nx4 nx4Var = nx4VarArr2[i];
                nx4 c = oy4Var.c(nx4Var.a, nx4Var.c);
                if (c != null && c.c(nx4VarArr2[i])) {
                    nx4VarArr2[i] = c;
                }
            }
        }
        return nx4VarArr2;
    }

    public final void m(Runnable runnable) {
        erb erbVar = (erb) this.b;
        if (erbVar.a.getLooper().getThread().isAlive()) {
            erbVar.e(runnable);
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
        o7f.p(i >= 0);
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
        return ((rh8) this.b).b() && ((rh8) this.c).b() && ((rh8) this.d).b() && ((rh8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f7, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pnc s(int i) {
        me4 me4Var;
        lp3 lp3Var;
        String str;
        String str2;
        String str3;
        r67 r67Var = (r67) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = r67Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            oy4 oy4Var = (oy4) this.e;
            if (oy4Var != null && oy4Var.a.length == 0 && oy4Var.b.length == 0) {
                return null;
            }
            return k(new nx4[0], new nx4[0], new HashMap(), true, 0);
        }
        me4 d = r67Var.d();
        if (((oy4) this.e) == null || i == 2 || d == null || (me4Var = (me4) this.f) == null || !d.a.equals(me4Var.a)) {
            oy4 oy4Var2 = (oy4) this.e;
            if (oy4Var2 != null && d == null && i == 0 && ((ny4) this.c).equals(oy4Var2.d)) {
                long[] a = r67Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = r67Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                oy4 oy4Var3 = (oy4) this.e;
                nx4[] nx4VarArr = oy4Var3.a;
                nx4[] nx4VarArr2 = oy4Var3.b;
                long[] jArr = new long[nx4VarArr.length + nx4VarArr2.length];
                int length = nx4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = nx4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = nx4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = nx4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        lp3 b = r67Var.b("generation_modified > ?", new String[]{Long.toString(((me4) this.f).b)});
        nx4[] nx4VarArr3 = (nx4[]) b.c;
        nx4[] nx4VarArr4 = (nx4[]) b.b;
        long[] a3 = r67Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = r67Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[nx4VarArr4.length + nx4VarArr3.length];
        int length3 = nx4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = nx4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = nx4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = nx4VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            r67 r67Var2 = r67Var;
            if (((oy4) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            r67Var = r67Var2;
        }
        r67 r67Var3 = r67Var;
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
                r67Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            r67 r67Var4 = r67Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                r67Var4 = r67Var4;
                r67Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            lp3Var = new lp3(arrayList3.toArray(new nx4[0]), arrayList6.toArray(new nx4[0]), (Object) hashMap, (byte) 5);
        } else {
            lp3Var = null;
        }
        nx4[] nx4VarArr5 = lp3Var != null ? (nx4[]) lp3Var.b : null;
        if (nx4VarArr5 != null && nx4VarArr5.length != 0) {
            nx4[] nx4VarArr6 = (nx4[]) Arrays.copyOf(nx4VarArr4, nx4VarArr4.length + nx4VarArr5.length);
            System.arraycopy(nx4VarArr5, 0, nx4VarArr6, nx4VarArr4.length, nx4VarArr5.length);
            nx4VarArr4 = nx4VarArr6;
        }
        nx4[] nx4VarArr7 = lp3Var != null ? (nx4[]) lp3Var.c : null;
        if (nx4VarArr7 != null && nx4VarArr7.length != 0) {
            nx4[] nx4VarArr8 = (nx4[]) Arrays.copyOf(nx4VarArr3, nx4VarArr3.length + nx4VarArr7.length);
            System.arraycopy(nx4VarArr7, 0, nx4VarArr8, nx4VarArr3.length, nx4VarArr7.length);
            nx4VarArr3 = nx4VarArr8;
        }
        nx4[] a5 = upd.a(((oy4) this.e).a, nx4VarArr4, copyOf2);
        nx4[] a6 = upd.a(((oy4) this.e).b, nx4VarArr3, copyOf2);
        int length6 = nx4VarArr4.length + nx4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((oy4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (lp3Var != null) {
            hashMap2.putAll((HashMap) lp3Var.d);
        }
        oy4 oy4Var4 = (oy4) this.e;
        if (a5 != oy4Var4.a || a6 != oy4Var4.b || !hashMap2.equals(oy4Var4.c) || !((ny4) this.c).equals(((oy4) this.e).d)) {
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

    public ty4(r67 r67Var, ny4 ny4Var, String str) {
        this.b = r67Var;
        this.c = ny4Var;
        this.d = str;
    }

    public ty4(vj9 vj9Var) {
        this.b = vj9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public ty4(Object obj, Looper looper, Looper looper2, crb crbVar, i94 i94Var) {
        this.b = crbVar.a(looper, null);
        this.c = crbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = i94Var;
    }

    public ty4(int[] iArr, ecc[] eccVarArr, int[] iArr2, int[][][] iArr3, ecc eccVar) {
        this.b = iArr;
        this.c = eccVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = eccVar;
        this.a = iArr.length;
    }

    public ty4(View view) {
        this.a = -1;
        this.b = view;
        this.c = fq.a();
    }
}
