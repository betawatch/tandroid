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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sv4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public sv4() {
        this.b = new fc8();
        this.c = new fc8();
        this.d = new fc8();
        this.e = new fc8();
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
    public final void a(long j, i18 i18Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                he9 he9Var = (he9) priorityQueue.peek();
                String str = egc.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            i18 i18Var2 = arrayDeque2.isEmpty() ? new i18() : (i18) arrayDeque2.pop();
            i18Var2.K(i18Var.a());
            System.arraycopy(i18Var.a, i18Var.b, i18Var2.a, 0, i18Var2.a());
            he9 he9Var2 = (he9) this.f;
            if (he9Var2 != null && j == he9Var2.b) {
                he9Var2.a.add(i18Var2);
                return;
            }
            he9 he9Var3 = arrayDeque.isEmpty() ? new he9() : (he9) arrayDeque.pop();
            ArrayList arrayList = he9Var3.a;
            u0f.f(j != -9223372036854775807L);
            u0f.p(arrayList.isEmpty());
            he9Var3.b = j;
            arrayList.add(i18Var2);
            priorityQueue.add(he9Var3);
            this.f = he9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((ie9) this.b).v(j, i18Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((o34) this.d) != null) {
                o34 o34Var = (o34) this.f;
                if (o34Var == null) {
                    o34Var = new o34();
                    this.f = o34Var;
                }
                o34Var.c = null;
                o34Var.b = false;
                o34Var.d = null;
                o34Var.a = false;
                WeakHashMap weakHashMap = hlc.a;
                ColorStateList c = zkc.c(view);
                if (c != null) {
                    o34Var.b = true;
                    o34Var.c = c;
                }
                PorterDuff.Mode d = zkc.d(view);
                if (d != null) {
                    o34Var.a = true;
                    o34Var.d = d;
                }
                if (o34Var.b || o34Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = fp.b;
                    mh9.n(background, o34Var, drawableState);
                    return;
                }
            }
            o34 o34Var2 = (o34) this.e;
            if (o34Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = fp.b;
                mh9.n(background, o34Var2, drawableState2);
            } else {
                o34 o34Var3 = (o34) this.d;
                if (o34Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = fp.b;
                    mh9.n(background, o34Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        fc8 fc8Var = (fc8) this.b;
        if (fc8Var.f == null) {
            fc8Var.a();
        }
        float[] fArr = fc8Var.f;
        fc8 fc8Var2 = (fc8) this.c;
        if (fc8Var2.f == null) {
            fc8Var2.a();
        }
        float[] fArr2 = fc8Var2.f;
        fc8 fc8Var3 = (fc8) this.d;
        if (fc8Var3.f == null) {
            fc8Var3.a();
        }
        float[] fArr3 = fc8Var3.f;
        fc8 fc8Var4 = (fc8) this.e;
        if (fc8Var4.f == null) {
            fc8Var4.a();
        }
        float[] fArr4 = fc8Var4.f;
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
            he9 he9Var = (he9) priorityQueue.poll();
            String str = egc.a;
            int i2 = 0;
            while (true) {
                arrayList = he9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((ie9) this.b).v(he9Var.b, (i18) arrayList.get(i2));
                ((ArrayDeque) this.c).push((i18) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            he9 he9Var2 = (he9) this.f;
            if (he9Var2 != null && he9Var2.b == he9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(he9Var);
        }
    }

    public final ahc e(ob4 ob4Var) {
        cn3 b = ((p27) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        ou4[] ou4VarArr = (ou4[]) b.b;
        ou4[] l = l(ou4VarArr);
        ou4[] ou4VarArr2 = (ou4[]) b.c;
        ou4[] l2 = l(ou4VarArr2);
        p03 p03Var = ou4.k;
        Arrays.sort(l, p03Var);
        Arrays.sort(l2, p03Var);
        int length = ou4VarArr.length + ou4VarArr2.length;
        this.f = ob4Var;
        nv4 nv4Var = (nv4) this.e;
        if (nv4Var != null && Arrays.equals(l, nv4Var.a) && Arrays.equals(l2, ((nv4) this.e).b) && hashMap.equals(((nv4) this.e).c) && ((mv4) this.c).equals(((nv4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        o34 o34Var = (o34) this.e;
        if (o34Var != null) {
            return (ColorStateList) o34Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        o34 o34Var = (o34) this.e;
        if (o34Var != null) {
            return (PorterDuff.Mode) o34Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = k59.z;
        er9 v = er9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        hlc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                fp fpVar = (fp) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (fpVar) {
                    try {
                        i2 = fpVar.a.i(context2, i3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                zkc.f(view, v.n(1));
            }
            if (typedArray.hasValue(2)) {
                zkc.g(view, pr3.b(typedArray.getInt(2, -1), null));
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
        fp fpVar = (fp) this.c;
        if (fpVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (fpVar) {
                colorStateList = fpVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final ahc k(ou4[] ou4VarArr, ou4[] ou4VarArr2, HashMap hashMap, boolean z, int i) {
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
        return new ahc(a, z, i);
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
        ukb ukbVar = (ukb) this.b;
        if (ukbVar.a.getLooper().getThread().isAlive()) {
            ukbVar.e(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            o34 o34Var = (o34) this.d;
            if (o34Var == null) {
                o34Var = new o34();
                this.d = o34Var;
            }
            o34Var.c = colorStateList;
            o34Var.b = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        u0f.p(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        o34 o34Var = (o34) this.e;
        if (o34Var == null) {
            o34Var = new o34();
            this.e = o34Var;
        }
        o34Var.c = colorStateList;
        o34Var.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        o34 o34Var = (o34) this.e;
        if (o34Var == null) {
            o34Var = new o34();
            this.e = o34Var;
        }
        o34Var.d = mode;
        o34Var.a = true;
        b();
    }

    public final boolean r() {
        return ((fc8) this.b).b() && ((fc8) this.c).b() && ((fc8) this.d).b() && ((fc8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f7, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ahc s(int i) {
        ob4 ob4Var;
        cn3 cn3Var;
        String str;
        String str2;
        String str3;
        p27 p27Var = (p27) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = p27Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            nv4 nv4Var = (nv4) this.e;
            if (nv4Var != null && nv4Var.a.length == 0 && nv4Var.b.length == 0) {
                return null;
            }
            return k(new ou4[0], new ou4[0], new HashMap(), true, 0);
        }
        ob4 d = p27Var.d();
        if (((nv4) this.e) == null || i == 2 || d == null || (ob4Var = (ob4) this.f) == null || !d.a.equals(ob4Var.a)) {
            nv4 nv4Var2 = (nv4) this.e;
            if (nv4Var2 != null && d == null && i == 0 && ((mv4) this.c).equals(nv4Var2.d)) {
                long[] a = p27Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = p27Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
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
        cn3 b = p27Var.b("generation_modified > ?", new String[]{Long.toString(((ob4) this.f).b)});
        ou4[] ou4VarArr3 = (ou4[]) b.c;
        ou4[] ou4VarArr4 = (ou4[]) b.b;
        long[] a3 = p27Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = p27Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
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
            p27 p27Var2 = p27Var;
            if (((nv4) this.e).b((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            p27Var = p27Var2;
        }
        p27 p27Var3 = p27Var;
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
                p27Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            p27 p27Var4 = p27Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                p27Var4 = p27Var4;
                p27Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            cn3Var = new cn3(arrayList3.toArray(new ou4[0]), arrayList6.toArray(new ou4[0]), (Object) hashMap, (byte) 5);
        } else {
            cn3Var = null;
        }
        ou4[] ou4VarArr5 = cn3Var != null ? (ou4[]) cn3Var.b : null;
        if (ou4VarArr5 != null && ou4VarArr5.length != 0) {
            ou4[] ou4VarArr6 = (ou4[]) Arrays.copyOf(ou4VarArr4, ou4VarArr4.length + ou4VarArr5.length);
            System.arraycopy(ou4VarArr5, 0, ou4VarArr6, ou4VarArr4.length, ou4VarArr5.length);
            ou4VarArr4 = ou4VarArr6;
        }
        ou4[] ou4VarArr7 = cn3Var != null ? (ou4[]) cn3Var.c : null;
        if (ou4VarArr7 != null && ou4VarArr7.length != 0) {
            ou4[] ou4VarArr8 = (ou4[]) Arrays.copyOf(ou4VarArr3, ou4VarArr3.length + ou4VarArr7.length);
            System.arraycopy(ou4VarArr7, 0, ou4VarArr8, ou4VarArr3.length, ou4VarArr7.length);
            ou4VarArr3 = ou4VarArr8;
        }
        ou4[] a5 = ejd.a(((nv4) this.e).a, ou4VarArr4, copyOf2);
        ou4[] a6 = ejd.a(((nv4) this.e).b, ou4VarArr3, copyOf2);
        int length6 = ou4VarArr4.length + ou4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((nv4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (cn3Var != null) {
            hashMap2.putAll((HashMap) cn3Var.d);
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
        d74 d74Var = ((u64) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        d74Var.y1();
        d74Var.l.h.b(40, intValue, 0).b();
        d74Var.m.e(21, new yd(intValue, (byte) 4));
    }

    public sv4(p27 p27Var, mv4 mv4Var, String str) {
        this.b = p27Var;
        this.c = mv4Var;
        this.d = str;
    }

    public sv4(ie9 ie9Var) {
        this.b = ie9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public sv4(Object obj, Looper looper, Looper looper2, skb skbVar, u64 u64Var) {
        this.b = skbVar.a(looper, null);
        this.c = skbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = u64Var;
    }

    public sv4(int[] iArr, s5c[] s5cVarArr, int[] iArr2, int[][][] iArr3, s5c s5cVar) {
        this.b = iArr;
        this.c = s5cVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = s5cVar;
        this.a = iArr.length;
    }

    public sv4(View view) {
        this.a = -1;
        this.b = view;
        this.c = fp.a();
    }
}
