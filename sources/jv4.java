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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jv4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public jv4() {
        this.b = new lb8();
        this.c = new lb8();
        this.d = new lb8();
        this.e = new lb8();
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
    public final void a(long j, r18 r18Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                nb9 nb9Var = (nb9) priorityQueue.peek();
                String str = ojf.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            r18 r18Var2 = arrayDeque2.isEmpty() ? new r18() : (r18) arrayDeque2.pop();
            r18Var2.K(r18Var.a());
            System.arraycopy(r18Var.a, r18Var.b, r18Var2.a, 0, r18Var2.a());
            nb9 nb9Var2 = (nb9) this.f;
            if (nb9Var2 != null && j == nb9Var2.b) {
                nb9Var2.a.add(r18Var2);
                return;
            }
            nb9 nb9Var3 = arrayDeque.isEmpty() ? new nb9() : (nb9) arrayDeque.pop();
            ArrayList arrayList = nb9Var3.a;
            d7i.f(j != -9223372036854775807L);
            d7i.q(arrayList.isEmpty());
            nb9Var3.b = j;
            arrayList.add(r18Var2);
            priorityQueue.add(nb9Var3);
            this.f = nb9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((ob9) this.b).t(j, r18Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((s24) this.d) != null) {
                s24 s24Var = (s24) this.f;
                if (s24Var == null) {
                    s24Var = new s24();
                    this.f = s24Var;
                }
                s24Var.d = null;
                s24Var.c = false;
                s24Var.e = null;
                s24Var.b = false;
                WeakHashMap weakHashMap = eqf.a;
                ColorStateList c = wpf.c(view);
                if (c != null) {
                    s24Var.c = true;
                    s24Var.d = c;
                }
                PorterDuff.Mode d = wpf.d(view);
                if (d != null) {
                    s24Var.b = true;
                    s24Var.e = d;
                }
                if (s24Var.c || s24Var.b) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = tq.b;
                    he9.n(background, s24Var, drawableState);
                    return;
                }
            }
            s24 s24Var2 = (s24) this.e;
            if (s24Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = tq.b;
                he9.n(background, s24Var2, drawableState2);
            } else {
                s24 s24Var3 = (s24) this.d;
                if (s24Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = tq.b;
                    he9.n(background, s24Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        lb8 lb8Var = (lb8) this.b;
        if (lb8Var.f == null) {
            lb8Var.a();
        }
        float[] fArr = lb8Var.f;
        lb8 lb8Var2 = (lb8) this.c;
        if (lb8Var2.f == null) {
            lb8Var2.a();
        }
        float[] fArr2 = lb8Var2.f;
        lb8 lb8Var3 = (lb8) this.d;
        if (lb8Var3.f == null) {
            lb8Var3.a();
        }
        float[] fArr3 = lb8Var3.f;
        lb8 lb8Var4 = (lb8) this.e;
        if (lb8Var4.f == null) {
            lb8Var4.a();
        }
        float[] fArr4 = lb8Var4.f;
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
            nb9 nb9Var = (nb9) priorityQueue.poll();
            String str = ojf.a;
            int i2 = 0;
            while (true) {
                arrayList = nb9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((ob9) this.b).t(nb9Var.b, (r18) arrayList.get(i2));
                ((ArrayDeque) this.c).push((r18) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            nb9 nb9Var2 = (nb9) this.f;
            if (nb9Var2 != null && nb9Var2.b == nb9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(nb9Var);
        }
    }

    public final kkf e(ib4 ib4Var) {
        qg2 b = ((r17) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        fu4[] fu4VarArr = (fu4[]) b.b;
        fu4[] l = l(fu4VarArr);
        fu4[] fu4VarArr2 = (fu4[]) b.c;
        fu4[] l2 = l(fu4VarArr2);
        mz2 mz2Var = fu4.k;
        Arrays.sort(l, mz2Var);
        Arrays.sort(l2, mz2Var);
        int length = fu4VarArr.length + fu4VarArr2.length;
        this.f = ib4Var;
        ev4 ev4Var = (ev4) this.e;
        if (ev4Var != null && Arrays.equals(l, ev4Var.a) && Arrays.equals(l2, ((ev4) this.e).b) && hashMap.equals(((ev4) this.e).c) && ((dv4) this.c).equals(((ev4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        s24 s24Var = (s24) this.e;
        if (s24Var != null) {
            return (ColorStateList) s24Var.d;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        s24 s24Var = (s24) this.e;
        if (s24Var != null) {
            return (PorterDuff.Mode) s24Var.e;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = i39.z;
        lu6 J0 = lu6.J0(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) J0.c;
        View view2 = (View) this.b;
        eqf.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) J0.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                tq tqVar = (tq) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (tqVar) {
                    try {
                        i2 = tqVar.a.i(context2, i3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                wpf.f(view, J0.C0(1));
            }
            if (typedArray.hasValue(2)) {
                wpf.g(view, tr3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            J0.O0();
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
        tq tqVar = (tq) this.c;
        if (tqVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (tqVar) {
                colorStateList = tqVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final kkf k(fu4[] fu4VarArr, fu4[] fu4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (fu4 fu4Var : fu4VarArr) {
            hashMap2.put(Integer.valueOf(fu4Var.b), (String) hashMap.get(Integer.valueOf(fu4Var.b)));
        }
        for (fu4 fu4Var2 : fu4VarArr2) {
            hashMap2.put(Integer.valueOf(fu4Var2.b), (String) hashMap.get(Integer.valueOf(fu4Var2.b)));
        }
        this.a++;
        ev4 b = ev4.b(fu4VarArr, fu4VarArr2, hashMap2, (String) this.d, (dv4) this.c, (ev4) this.e);
        this.e = b;
        kkf kkfVar = new kkf();
        kkfVar.c = b;
        kkfVar.a = z;
        kkfVar.b = i;
        return kkfVar;
    }

    public final fu4[] l(fu4[] fu4VarArr) {
        fu4[] fu4VarArr2 = (fu4[]) fu4VarArr.clone();
        if (((ev4) this.e) != null) {
            for (int i = 0; i < fu4VarArr2.length; i++) {
                ev4 ev4Var = (ev4) this.e;
                fu4 fu4Var = fu4VarArr2[i];
                fu4 c = ev4Var.c(fu4Var.a, fu4Var.c);
                if (c != null && c.c(fu4VarArr2[i])) {
                    fu4VarArr2[i] = c;
                }
            }
        }
        return fu4VarArr2;
    }

    public final void m(Runnable runnable) {
        reb rebVar = (reb) this.b;
        if (rebVar.a.getLooper().getThread().isAlive()) {
            rebVar.f(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            s24 s24Var = (s24) this.d;
            if (s24Var == null) {
                s24Var = new s24();
                this.d = s24Var;
            }
            s24Var.d = colorStateList;
            s24Var.c = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        d7i.q(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        s24 s24Var = (s24) this.e;
        if (s24Var == null) {
            s24Var = new s24();
            this.e = s24Var;
        }
        s24Var.d = colorStateList;
        s24Var.c = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        s24 s24Var = (s24) this.e;
        if (s24Var == null) {
            s24Var = new s24();
            this.e = s24Var;
        }
        s24Var.e = mode;
        s24Var.b = true;
        b();
    }

    public final boolean r() {
        return ((lb8) this.b).b() && ((lb8) this.c).b() && ((lb8) this.d).b() && ((lb8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f8, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final kkf s(int i) {
        ib4 ib4Var;
        qg2 qg2Var;
        String str;
        String str2;
        String str3;
        r17 r17Var = (r17) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = r17Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            ev4 ev4Var = (ev4) this.e;
            if (ev4Var != null && ev4Var.a.length == 0 && ev4Var.b.length == 0) {
                return null;
            }
            return k(new fu4[0], new fu4[0], new HashMap(), true, 0);
        }
        ib4 d = r17Var.d();
        if (((ev4) this.e) == null || i == 2 || d == null || (ib4Var = (ib4) this.f) == null || !d.a.equals(ib4Var.a)) {
            ev4 ev4Var2 = (ev4) this.e;
            if (ev4Var2 != null && d == null && i == 0 && ((dv4) this.c).equals(ev4Var2.d)) {
                long[] a = r17Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = r17Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                ev4 ev4Var3 = (ev4) this.e;
                fu4[] fu4VarArr = ev4Var3.a;
                fu4[] fu4VarArr2 = ev4Var3.b;
                long[] jArr = new long[fu4VarArr.length + fu4VarArr2.length];
                int length = fu4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = fu4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = fu4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = fu4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        qg2 b = r17Var.b("generation_modified > ?", new String[]{Long.toString(((ib4) this.f).b)});
        fu4[] fu4VarArr3 = (fu4[]) b.c;
        fu4[] fu4VarArr4 = (fu4[]) b.b;
        long[] a3 = r17Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = r17Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[fu4VarArr4.length + fu4VarArr3.length];
        int length3 = fu4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = fu4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = fu4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = fu4VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            r17 r17Var2 = r17Var;
            if (((ev4) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            r17Var = r17Var2;
        }
        r17 r17Var3 = r17Var;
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
                r17Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            r17 r17Var4 = r17Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                r17Var4 = r17Var4;
                r17Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            qg2Var = new qg2(arrayList3.toArray(new fu4[0]), arrayList6.toArray(new fu4[0]), (Object) hashMap, (byte) 17);
        } else {
            qg2Var = null;
        }
        fu4[] fu4VarArr5 = qg2Var != null ? (fu4[]) qg2Var.b : null;
        if (fu4VarArr5 != null && fu4VarArr5.length != 0) {
            fu4[] fu4VarArr6 = (fu4[]) Arrays.copyOf(fu4VarArr4, fu4VarArr4.length + fu4VarArr5.length);
            System.arraycopy(fu4VarArr5, 0, fu4VarArr6, fu4VarArr4.length, fu4VarArr5.length);
            fu4VarArr4 = fu4VarArr6;
        }
        fu4[] fu4VarArr7 = qg2Var != null ? (fu4[]) qg2Var.c : null;
        if (fu4VarArr7 != null && fu4VarArr7.length != 0) {
            fu4[] fu4VarArr8 = (fu4[]) Arrays.copyOf(fu4VarArr3, fu4VarArr3.length + fu4VarArr7.length);
            System.arraycopy(fu4VarArr7, 0, fu4VarArr8, fu4VarArr3.length, fu4VarArr7.length);
            fu4VarArr3 = fu4VarArr8;
        }
        fu4[] a5 = jng.a(((ev4) this.e).a, fu4VarArr4, copyOf2);
        fu4[] a6 = jng.a(((ev4) this.e).b, fu4VarArr3, copyOf2);
        int length6 = fu4VarArr4.length + fu4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((ev4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (qg2Var != null) {
            hashMap2.putAll((HashMap) qg2Var.d);
        }
        ev4 ev4Var4 = (ev4) this.e;
        if (a5 != ev4Var4.a || a6 != ev4Var4.b || !hashMap2.equals(ev4Var4.c) || !((dv4) this.c).equals(((ev4) this.e).d)) {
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
        m64 m64Var = ((c64) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        m64Var.B1();
        m64Var.l.h.b(40, intValue, 0).b();
        m64Var.m.e(21, new zf(intValue, (byte) 5));
    }

    public jv4(r17 r17Var, dv4 dv4Var, String str) {
        this.b = r17Var;
        this.c = dv4Var;
        this.d = str;
    }

    public jv4(ob9 ob9Var) {
        this.b = ob9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public jv4(Object obj, Looper looper, Looper looper2, peb pebVar, c64 c64Var) {
        this.b = pebVar.a(looper, null);
        this.c = pebVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = c64Var;
    }

    public jv4(int[] iArr, m8f[] m8fVarArr, int[] iArr2, int[][][] iArr3, m8f m8fVar) {
        this.b = iArr;
        this.c = m8fVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = m8fVar;
        this.a = iArr.length;
    }

    public jv4(View view) {
        this.a = -1;
        this.b = view;
        this.c = tq.a();
    }
}
