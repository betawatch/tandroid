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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sv4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public sv4() {
        this.b = new ib8();
        this.c = new ib8();
        this.d = new ib8();
        this.e = new ib8();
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
    public final void a(long j, n08 n08Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                kd9 kd9Var = (kd9) priorityQueue.peek();
                String str = ifc.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            n08 n08Var2 = arrayDeque2.isEmpty() ? new n08() : (n08) arrayDeque2.pop();
            n08Var2.K(n08Var.a());
            System.arraycopy(n08Var.a, n08Var.b, n08Var2.a, 0, n08Var2.a());
            kd9 kd9Var2 = (kd9) this.f;
            if (kd9Var2 != null && j == kd9Var2.b) {
                kd9Var2.a.add(n08Var2);
                return;
            }
            kd9 kd9Var3 = arrayDeque.isEmpty() ? new kd9() : (kd9) arrayDeque.pop();
            ArrayList arrayList = kd9Var3.a;
            kze.f(j != -9223372036854775807L);
            kze.p(arrayList.isEmpty());
            kd9Var3.b = j;
            arrayList.add(n08Var2);
            priorityQueue.add(kd9Var3);
            this.f = kd9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((ld9) this.b).o(j, n08Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((h44) this.d) != null) {
                h44 h44Var = (h44) this.f;
                if (h44Var == null) {
                    h44Var = new h44();
                    this.f = h44Var;
                }
                h44Var.c = null;
                h44Var.b = false;
                h44Var.d = null;
                h44Var.a = false;
                WeakHashMap weakHashMap = lkc.a;
                ColorStateList c = dkc.c(view);
                if (c != null) {
                    h44Var.b = true;
                    h44Var.c = c;
                }
                PorterDuff.Mode d = dkc.d(view);
                if (d != null) {
                    h44Var.a = true;
                    h44Var.d = d;
                }
                if (h44Var.b || h44Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = fq.b;
                    pg9.n(background, h44Var, drawableState);
                    return;
                }
            }
            h44 h44Var2 = (h44) this.e;
            if (h44Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = fq.b;
                pg9.n(background, h44Var2, drawableState2);
            } else {
                h44 h44Var3 = (h44) this.d;
                if (h44Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = fq.b;
                    pg9.n(background, h44Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        ib8 ib8Var = (ib8) this.b;
        if (ib8Var.f == null) {
            ib8Var.a();
        }
        float[] fArr = ib8Var.f;
        ib8 ib8Var2 = (ib8) this.c;
        if (ib8Var2.f == null) {
            ib8Var2.a();
        }
        float[] fArr2 = ib8Var2.f;
        ib8 ib8Var3 = (ib8) this.d;
        if (ib8Var3.f == null) {
            ib8Var3.a();
        }
        float[] fArr3 = ib8Var3.f;
        ib8 ib8Var4 = (ib8) this.e;
        if (ib8Var4.f == null) {
            ib8Var4.a();
        }
        float[] fArr4 = ib8Var4.f;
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
            kd9 kd9Var = (kd9) priorityQueue.poll();
            String str = ifc.a;
            int i2 = 0;
            while (true) {
                arrayList = kd9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((ld9) this.b).o(kd9Var.b, (n08) arrayList.get(i2));
                ((ArrayDeque) this.c).push((n08) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            kd9 kd9Var2 = (kd9) this.f;
            if (kd9Var2 != null && kd9Var2.b == kd9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(kd9Var);
        }
    }

    public final egc e(pb4 pb4Var) {
        wn3 b = ((h27) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        ou4[] ou4VarArr = (ou4[]) b.b;
        ou4[] l = l(ou4VarArr);
        ou4[] ou4VarArr2 = (ou4[]) b.c;
        ou4[] l2 = l(ou4VarArr2);
        k13 k13Var = ou4.k;
        Arrays.sort(l, k13Var);
        Arrays.sort(l2, k13Var);
        int length = ou4VarArr.length + ou4VarArr2.length;
        this.f = pb4Var;
        nv4 nv4Var = (nv4) this.e;
        if (nv4Var != null && Arrays.equals(l, nv4Var.a) && Arrays.equals(l2, ((nv4) this.e).b) && hashMap.equals(((nv4) this.e).c) && ((mv4) this.c).equals(((nv4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        h44 h44Var = (h44) this.e;
        if (h44Var != null) {
            return (ColorStateList) h44Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        h44 h44Var = (h44) this.e;
        if (h44Var != null) {
            return (PorterDuff.Mode) h44Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = l49.z;
        gq9 v = gq9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        lkc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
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
                dkc.f(view, v.n(1));
            }
            if (typedArray.hasValue(2)) {
                dkc.g(view, js3.b(typedArray.getInt(2, -1), null));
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

    public final egc k(ou4[] ou4VarArr, ou4[] ou4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (ou4 ou4Var : ou4VarArr) {
            hashMap2.put(Integer.valueOf(ou4Var.b), (String) hashMap.get(Integer.valueOf(ou4Var.b)));
        }
        for (ou4 ou4Var2 : ou4VarArr2) {
            hashMap2.put(Integer.valueOf(ou4Var2.b), (String) hashMap.get(Integer.valueOf(ou4Var2.b)));
        }
        this.a++;
        nv4 a = nv4.a(ou4VarArr, ou4VarArr2, hashMap2, (String) this.d, (mv4) this.c, (nv4) this.e);
        this.e = a;
        return new egc(a, z, i);
    }

    public final ou4[] l(ou4[] ou4VarArr) {
        ou4[] ou4VarArr2 = (ou4[]) ou4VarArr.clone();
        if (((nv4) this.e) != null) {
            for (int i = 0; i < ou4VarArr2.length; i++) {
                nv4 nv4Var = (nv4) this.e;
                ou4 ou4Var = ou4VarArr2[i];
                ou4 b = nv4Var.b(ou4Var.a, ou4Var.c);
                if (b != null && b.c(ou4VarArr2[i])) {
                    ou4VarArr2[i] = b;
                }
            }
        }
        return ou4VarArr2;
    }

    public final void m(Runnable runnable) {
        xjb xjbVar = (xjb) this.b;
        if (xjbVar.a.getLooper().getThread().isAlive()) {
            xjbVar.e(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            h44 h44Var = (h44) this.d;
            if (h44Var == null) {
                h44Var = new h44();
                this.d = h44Var;
            }
            h44Var.c = colorStateList;
            h44Var.b = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        kze.p(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        h44 h44Var = (h44) this.e;
        if (h44Var == null) {
            h44Var = new h44();
            this.e = h44Var;
        }
        h44Var.c = colorStateList;
        h44Var.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        h44 h44Var = (h44) this.e;
        if (h44Var == null) {
            h44Var = new h44();
            this.e = h44Var;
        }
        h44Var.d = mode;
        h44Var.a = true;
        b();
    }

    public final boolean r() {
        return ((ib8) this.b).b() && ((ib8) this.c).b() && ((ib8) this.d).b() && ((ib8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f7, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final egc s(int i) {
        pb4 pb4Var;
        wn3 wn3Var;
        String str;
        String str2;
        String str3;
        h27 h27Var = (h27) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = h27Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            nv4 nv4Var = (nv4) this.e;
            if (nv4Var != null && nv4Var.a.length == 0 && nv4Var.b.length == 0) {
                return null;
            }
            return k(new ou4[0], new ou4[0], new HashMap(), true, 0);
        }
        pb4 d = h27Var.d();
        if (((nv4) this.e) == null || i == 2 || d == null || (pb4Var = (pb4) this.f) == null || !d.a.equals(pb4Var.a)) {
            nv4 nv4Var2 = (nv4) this.e;
            if (nv4Var2 != null && d == null && i == 0 && ((mv4) this.c).equals(nv4Var2.d)) {
                long[] a = h27Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = h27Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                nv4 nv4Var3 = (nv4) this.e;
                ou4[] ou4VarArr = nv4Var3.a;
                ou4[] ou4VarArr2 = nv4Var3.b;
                long[] jArr = new long[ou4VarArr.length + ou4VarArr2.length];
                int length = ou4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = ou4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = ou4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = ou4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        wn3 b = h27Var.b("generation_modified > ?", new String[]{Long.toString(((pb4) this.f).b)});
        ou4[] ou4VarArr3 = (ou4[]) b.c;
        ou4[] ou4VarArr4 = (ou4[]) b.b;
        long[] a3 = h27Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = h27Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[ou4VarArr4.length + ou4VarArr3.length];
        int length3 = ou4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = ou4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = ou4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = ou4VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            h27 h27Var2 = h27Var;
            if (((nv4) this.e).b((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            h27Var = h27Var2;
        }
        h27 h27Var3 = h27Var;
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
                h27Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            h27 h27Var4 = h27Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                h27Var4 = h27Var4;
                h27Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            wn3Var = new wn3(arrayList3.toArray(new ou4[0]), arrayList6.toArray(new ou4[0]), (Object) hashMap, (byte) 5);
        } else {
            wn3Var = null;
        }
        ou4[] ou4VarArr5 = wn3Var != null ? (ou4[]) wn3Var.b : null;
        if (ou4VarArr5 != null && ou4VarArr5.length != 0) {
            ou4[] ou4VarArr6 = (ou4[]) Arrays.copyOf(ou4VarArr4, ou4VarArr4.length + ou4VarArr5.length);
            System.arraycopy(ou4VarArr5, 0, ou4VarArr6, ou4VarArr4.length, ou4VarArr5.length);
            ou4VarArr4 = ou4VarArr6;
        }
        ou4[] ou4VarArr7 = wn3Var != null ? (ou4[]) wn3Var.c : null;
        if (ou4VarArr7 != null && ou4VarArr7.length != 0) {
            ou4[] ou4VarArr8 = (ou4[]) Arrays.copyOf(ou4VarArr3, ou4VarArr3.length + ou4VarArr7.length);
            System.arraycopy(ou4VarArr7, 0, ou4VarArr8, ou4VarArr3.length, ou4VarArr7.length);
            ou4VarArr3 = ou4VarArr8;
        }
        ou4[] a5 = yhd.a(((nv4) this.e).a, ou4VarArr4, copyOf2);
        ou4[] a6 = yhd.a(((nv4) this.e).b, ou4VarArr3, copyOf2);
        int length6 = ou4VarArr4.length + ou4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((nv4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (wn3Var != null) {
            hashMap2.putAll((HashMap) wn3Var.d);
        }
        nv4 nv4Var4 = (nv4) this.e;
        if (a5 != nv4Var4.a || a6 != nv4Var4.b || !hashMap2.equals(nv4Var4.c) || !((mv4) this.c).equals(((nv4) this.e).d)) {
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
        v74 v74Var = ((m74) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        v74Var.y1();
        v74Var.l.h.b(40, intValue, 0).b();
        v74Var.m.e(21, new ye(intValue, (byte) 4));
    }

    public sv4(h27 h27Var, mv4 mv4Var, String str) {
        this.b = h27Var;
        this.c = mv4Var;
        this.d = str;
    }

    public sv4(ld9 ld9Var) {
        this.b = ld9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public sv4(Object obj, Looper looper, Looper looper2, vjb vjbVar, m74 m74Var) {
        this.b = vjbVar.a(looper, null);
        this.c = vjbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = m74Var;
    }

    public sv4(int[] iArr, v4c[] v4cVarArr, int[] iArr2, int[][][] iArr3, v4c v4cVar) {
        this.b = iArr;
        this.c = v4cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = v4cVar;
        this.a = iArr.length;
    }

    public sv4(View view) {
        this.a = -1;
        this.b = view;
        this.c = fq.a();
    }
}
