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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u25 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public u25() {
        this.b = new ho8();
        this.c = new ho8();
        this.d = new ho8();
        this.e = new ho8();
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
    public final void a(long j, jd8 jd8Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                rq9 rq9Var = (rq9) priorityQueue.peek();
                String str = ovc.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            jd8 jd8Var2 = arrayDeque2.isEmpty() ? new jd8() : (jd8) arrayDeque2.pop();
            jd8Var2.K(jd8Var.a());
            System.arraycopy(jd8Var.a, jd8Var.b, jd8Var2.a, 0, jd8Var2.a());
            rq9 rq9Var2 = (rq9) this.f;
            if (rq9Var2 != null && j == rq9Var2.b) {
                rq9Var2.a.add(jd8Var2);
                return;
            }
            rq9 rq9Var3 = arrayDeque.isEmpty() ? new rq9() : (rq9) arrayDeque.pop();
            ArrayList arrayList = rq9Var3.a;
            nif.f(j != -9223372036854775807L);
            nif.q(arrayList.isEmpty());
            rq9Var3.b = j;
            arrayList.add(jd8Var2);
            priorityQueue.add(rq9Var3);
            this.f = rq9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((sq9) this.b).j(j, jd8Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((w84) this.d) != null) {
                w84 w84Var = (w84) this.f;
                if (w84Var == null) {
                    w84Var = new w84();
                    this.f = w84Var;
                }
                w84Var.d = null;
                w84Var.c = false;
                w84Var.e = null;
                w84Var.b = false;
                WeakHashMap weakHashMap = c2d.a;
                ColorStateList c = u1d.c(view);
                if (c != null) {
                    w84Var.c = true;
                    w84Var.d = c;
                }
                PorterDuff.Mode d = u1d.d(view);
                if (d != null) {
                    w84Var.b = true;
                    w84Var.e = d;
                }
                if (w84Var.c || w84Var.b) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = gq.b;
                    qt9.n(background, w84Var, drawableState);
                    return;
                }
            }
            w84 w84Var2 = (w84) this.e;
            if (w84Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = gq.b;
                qt9.n(background, w84Var2, drawableState2);
            } else {
                w84 w84Var3 = (w84) this.d;
                if (w84Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = gq.b;
                    qt9.n(background, w84Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        ho8 ho8Var = (ho8) this.b;
        if (ho8Var.f == null) {
            ho8Var.a();
        }
        float[] fArr = ho8Var.f;
        ho8 ho8Var2 = (ho8) this.c;
        if (ho8Var2.f == null) {
            ho8Var2.a();
        }
        float[] fArr2 = ho8Var2.f;
        ho8 ho8Var3 = (ho8) this.d;
        if (ho8Var3.f == null) {
            ho8Var3.a();
        }
        float[] fArr3 = ho8Var3.f;
        ho8 ho8Var4 = (ho8) this.e;
        if (ho8Var4.f == null) {
            ho8Var4.a();
        }
        float[] fArr4 = ho8Var4.f;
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
            rq9 rq9Var = (rq9) priorityQueue.poll();
            String str = ovc.a;
            int i2 = 0;
            while (true) {
                arrayList = rq9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((sq9) this.b).j(rq9Var.b, (jd8) arrayList.get(i2));
                ((ArrayDeque) this.c).push((jd8) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            rq9 rq9Var2 = (rq9) this.f;
            if (rq9Var2 != null && rq9Var2.b == rq9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(rq9Var);
        }
    }

    public final lwc e(yh4 yh4Var) {
        re3 b = ((hc7) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        q15[] q15VarArr = (q15[]) b.b;
        q15[] l = l(q15VarArr);
        q15[] q15VarArr2 = (q15[]) b.c;
        q15[] l2 = l(q15VarArr2);
        a43 a43Var = q15.k;
        Arrays.sort(l, a43Var);
        Arrays.sort(l2, a43Var);
        int length = q15VarArr.length + q15VarArr2.length;
        this.f = yh4Var;
        p25 p25Var = (p25) this.e;
        if (p25Var != null && Arrays.equals(l, p25Var.a) && Arrays.equals(l2, ((p25) this.e).b) && hashMap.equals(((p25) this.e).c) && ((o25) this.c).equals(((p25) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        w84 w84Var = (w84) this.e;
        if (w84Var != null) {
            return (ColorStateList) w84Var.d;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        w84 w84Var = (w84) this.e;
        if (w84Var != null) {
            return (PorterDuff.Mode) w84Var.e;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = wh9.z;
        e29 T = e29.T(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) T.c;
        View view2 = (View) this.b;
        c2d.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) T.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                gq gqVar = (gq) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (gqVar) {
                    try {
                        i2 = gqVar.a.i(context2, i3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                u1d.f(view, T.D(1));
            }
            if (typedArray.hasValue(2)) {
                u1d.g(view, sw3.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            T.X();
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
        gq gqVar = (gq) this.c;
        if (gqVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (gqVar) {
                colorStateList = gqVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final lwc k(q15[] q15VarArr, q15[] q15VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (q15 q15Var : q15VarArr) {
            hashMap2.put(Integer.valueOf(q15Var.b), (String) hashMap.get(Integer.valueOf(q15Var.b)));
        }
        for (q15 q15Var2 : q15VarArr2) {
            hashMap2.put(Integer.valueOf(q15Var2.b), (String) hashMap.get(Integer.valueOf(q15Var2.b)));
        }
        this.a++;
        p25 b = p25.b(q15VarArr, q15VarArr2, hashMap2, (String) this.d, (o25) this.c, (p25) this.e);
        this.e = b;
        lwc lwcVar = new lwc();
        lwcVar.c = b;
        lwcVar.a = z;
        lwcVar.b = i;
        return lwcVar;
    }

    public final q15[] l(q15[] q15VarArr) {
        q15[] q15VarArr2 = (q15[]) q15VarArr.clone();
        if (((p25) this.e) != null) {
            for (int i = 0; i < q15VarArr2.length; i++) {
                p25 p25Var = (p25) this.e;
                q15 q15Var = q15VarArr2[i];
                q15 c = p25Var.c(q15Var.a, q15Var.c);
                if (c != null && c.c(q15VarArr2[i])) {
                    q15VarArr2[i] = c;
                }
            }
        }
        return q15VarArr2;
    }

    public final void m(Runnable runnable) {
        fzb fzbVar = (fzb) this.b;
        if (fzbVar.a.getLooper().getThread().isAlive()) {
            fzbVar.f(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            w84 w84Var = (w84) this.d;
            if (w84Var == null) {
                w84Var = new w84();
                this.d = w84Var;
            }
            w84Var.d = colorStateList;
            w84Var.c = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        nif.q(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        w84 w84Var = (w84) this.e;
        if (w84Var == null) {
            w84Var = new w84();
            this.e = w84Var;
        }
        w84Var.d = colorStateList;
        w84Var.c = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        w84 w84Var = (w84) this.e;
        if (w84Var == null) {
            w84Var = new w84();
            this.e = w84Var;
        }
        w84Var.e = mode;
        w84Var.b = true;
        b();
    }

    public final boolean r() {
        return ((ho8) this.b).b() && ((ho8) this.c).b() && ((ho8) this.d).b() && ((ho8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f8, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lwc s(int i) {
        yh4 yh4Var;
        re3 re3Var;
        String str;
        String str2;
        String str3;
        hc7 hc7Var = (hc7) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = hc7Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            p25 p25Var = (p25) this.e;
            if (p25Var != null && p25Var.a.length == 0 && p25Var.b.length == 0) {
                return null;
            }
            return k(new q15[0], new q15[0], new HashMap(), true, 0);
        }
        yh4 d = hc7Var.d();
        if (((p25) this.e) == null || i == 2 || d == null || (yh4Var = (yh4) this.f) == null || !d.a.equals(yh4Var.a)) {
            p25 p25Var2 = (p25) this.e;
            if (p25Var2 != null && d == null && i == 0 && ((o25) this.c).equals(p25Var2.d)) {
                long[] a = hc7Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = hc7Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                p25 p25Var3 = (p25) this.e;
                q15[] q15VarArr = p25Var3.a;
                q15[] q15VarArr2 = p25Var3.b;
                long[] jArr = new long[q15VarArr.length + q15VarArr2.length];
                int length = q15VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = q15VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = q15VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = q15VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        re3 b = hc7Var.b("generation_modified > ?", new String[]{Long.toString(((yh4) this.f).b)});
        q15[] q15VarArr3 = (q15[]) b.c;
        q15[] q15VarArr4 = (q15[]) b.b;
        long[] a3 = hc7Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = hc7Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[q15VarArr4.length + q15VarArr3.length];
        int length3 = q15VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = q15VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = q15VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = q15VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            hc7 hc7Var2 = hc7Var;
            if (((p25) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            hc7Var = hc7Var2;
        }
        hc7 hc7Var3 = hc7Var;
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
                hc7Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            hc7 hc7Var4 = hc7Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                hc7Var4 = hc7Var4;
                hc7Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            re3Var = new re3(arrayList3.toArray(new q15[0]), arrayList6.toArray(new q15[0]), (Object) hashMap, (byte) 9);
        } else {
            re3Var = null;
        }
        q15[] q15VarArr5 = re3Var != null ? (q15[]) re3Var.b : null;
        if (q15VarArr5 != null && q15VarArr5.length != 0) {
            q15[] q15VarArr6 = (q15[]) Arrays.copyOf(q15VarArr4, q15VarArr4.length + q15VarArr5.length);
            System.arraycopy(q15VarArr5, 0, q15VarArr6, q15VarArr4.length, q15VarArr5.length);
            q15VarArr4 = q15VarArr6;
        }
        q15[] q15VarArr7 = re3Var != null ? (q15[]) re3Var.c : null;
        if (q15VarArr7 != null && q15VarArr7.length != 0) {
            q15[] q15VarArr8 = (q15[]) Arrays.copyOf(q15VarArr3, q15VarArr3.length + q15VarArr7.length);
            System.arraycopy(q15VarArr7, 0, q15VarArr8, q15VarArr3.length, q15VarArr7.length);
            q15VarArr3 = q15VarArr8;
        }
        q15[] a5 = xzd.a(((p25) this.e).a, q15VarArr4, copyOf2);
        q15[] a6 = xzd.a(((p25) this.e).b, q15VarArr3, copyOf2);
        int length6 = q15VarArr4.length + q15VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((p25) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (re3Var != null) {
            hashMap2.putAll((HashMap) re3Var.d);
        }
        p25 p25Var4 = (p25) this.e;
        if (a5 != p25Var4.a || a6 != p25Var4.b || !hashMap2.equals(p25Var4.c) || !((o25) this.c).equals(((p25) this.e).d)) {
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
        vc4 vc4Var = ((lc4) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        vc4Var.B1();
        vc4Var.l.h.b(40, intValue, 0).b();
        vc4Var.m.e(21, new ue(intValue, (byte) 4));
    }

    public u25(hc7 hc7Var, o25 o25Var, String str) {
        this.b = hc7Var;
        this.c = o25Var;
        this.d = str;
    }

    public u25(sq9 sq9Var) {
        this.b = sq9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public u25(Object obj, Looper looper, Looper looper2, dzb dzbVar, lc4 lc4Var) {
        this.b = dzbVar.a(looper, null);
        this.c = dzbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = lc4Var;
    }

    public u25(int[] iArr, okc[] okcVarArr, int[] iArr2, int[][][] iArr3, okc okcVar) {
        this.b = iArr;
        this.c = okcVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = okcVar;
        this.a = iArr.length;
    }

    public u25(View view) {
        this.a = -1;
        this.b = view;
        this.c = gq.a();
    }
}
