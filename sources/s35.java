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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class s35 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public s35() {
        this.b = new po8();
        this.c = new po8();
        this.d = new po8();
        this.e = new po8();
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
    public final void a(long j, td8 td8Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                er9 er9Var = (er9) priorityQueue.peek();
                String str = ufe.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            td8 td8Var2 = arrayDeque2.isEmpty() ? new td8() : (td8) arrayDeque2.pop();
            td8Var2.K(td8Var.a());
            System.arraycopy(td8Var.a, td8Var.b, td8Var2.a, 0, td8Var2.a());
            er9 er9Var2 = (er9) this.f;
            if (er9Var2 != null && j == er9Var2.b) {
                er9Var2.a.add(td8Var2);
                return;
            }
            er9 er9Var3 = arrayDeque.isEmpty() ? new er9() : (er9) arrayDeque.pop();
            ArrayList arrayList = er9Var3.a;
            v2h.f(j != -9223372036854775807L);
            v2h.q(arrayList.isEmpty());
            er9Var3.b = j;
            arrayList.add(td8Var2);
            priorityQueue.add(er9Var3);
            this.f = er9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((fr9) this.b).r(j, td8Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((w94) this.d) != null) {
                w94 w94Var = (w94) this.f;
                if (w94Var == null) {
                    w94Var = new w94();
                    this.f = w94Var;
                }
                w94Var.d = null;
                w94Var.c = false;
                w94Var.e = null;
                w94Var.b = false;
                WeakHashMap weakHashMap = dme.a;
                ColorStateList c = vle.c(view);
                if (c != null) {
                    w94Var.c = true;
                    w94Var.d = c;
                }
                PorterDuff.Mode d = vle.d(view);
                if (d != null) {
                    w94Var.b = true;
                    w94Var.e = d;
                }
                if (w94Var.c || w94Var.b) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = er.b;
                    du9.n(background, w94Var, drawableState);
                    return;
                }
            }
            w94 w94Var2 = (w94) this.e;
            if (w94Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = er.b;
                du9.n(background, w94Var2, drawableState2);
            } else {
                w94 w94Var3 = (w94) this.d;
                if (w94Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = er.b;
                    du9.n(background, w94Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        po8 po8Var = (po8) this.b;
        if (po8Var.f == null) {
            po8Var.a();
        }
        float[] fArr = po8Var.f;
        po8 po8Var2 = (po8) this.c;
        if (po8Var2.f == null) {
            po8Var2.a();
        }
        float[] fArr2 = po8Var2.f;
        po8 po8Var3 = (po8) this.d;
        if (po8Var3.f == null) {
            po8Var3.a();
        }
        float[] fArr3 = po8Var3.f;
        po8 po8Var4 = (po8) this.e;
        if (po8Var4.f == null) {
            po8Var4.a();
        }
        float[] fArr4 = po8Var4.f;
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
            er9 er9Var = (er9) priorityQueue.poll();
            String str = ufe.a;
            int i2 = 0;
            while (true) {
                arrayList = er9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((fr9) this.b).r(er9Var.b, (td8) arrayList.get(i2));
                ((ArrayDeque) this.c).push((td8) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            er9 er9Var2 = (er9) this.f;
            if (er9Var2 != null && er9Var2.b == er9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(er9Var);
        }
    }

    public final rge e(vi4 vi4Var) {
        s63 b = ((yc7) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        n25[] n25VarArr = (n25[]) b.b;
        n25[] l = l(n25VarArr);
        n25[] n25VarArr2 = (n25[]) b.c;
        n25[] l2 = l(n25VarArr2);
        u43 u43Var = n25.k;
        Arrays.sort(l, u43Var);
        Arrays.sort(l2, u43Var);
        int length = n25VarArr.length + n25VarArr2.length;
        this.f = vi4Var;
        n35 n35Var = (n35) this.e;
        if (n35Var != null && Arrays.equals(l, n35Var.a) && Arrays.equals(l2, ((n35) this.e).b) && hashMap.equals(((n35) this.e).c) && ((m35) this.c).equals(((n35) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        w94 w94Var = (w94) this.e;
        if (w94Var != null) {
            return (ColorStateList) w94Var.d;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        w94 w94Var = (w94) this.e;
        if (w94Var != null) {
            return (PorterDuff.Mode) w94Var.e;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = li9.z;
        sg8 T = sg8.T(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) T.c;
        View view2 = (View) this.b;
        dme.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) T.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                er erVar = (er) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (erVar) {
                    try {
                        i2 = erVar.a.i(context2, i3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                vle.f(view, T.H(1));
            }
            if (typedArray.hasValue(2)) {
                vle.g(view, sx3.b(typedArray.getInt(2, -1), null));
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
        er erVar = (er) this.c;
        if (erVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (erVar) {
                colorStateList = erVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final rge k(n25[] n25VarArr, n25[] n25VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (n25 n25Var : n25VarArr) {
            hashMap2.put(Integer.valueOf(n25Var.b), (String) hashMap.get(Integer.valueOf(n25Var.b)));
        }
        for (n25 n25Var2 : n25VarArr2) {
            hashMap2.put(Integer.valueOf(n25Var2.b), (String) hashMap.get(Integer.valueOf(n25Var2.b)));
        }
        this.a++;
        n35 b = n35.b(n25VarArr, n25VarArr2, hashMap2, (String) this.d, (m35) this.c, (n35) this.e);
        this.e = b;
        rge rgeVar = new rge();
        rgeVar.c = b;
        rgeVar.a = z;
        rgeVar.b = i;
        return rgeVar;
    }

    public final n25[] l(n25[] n25VarArr) {
        n25[] n25VarArr2 = (n25[]) n25VarArr.clone();
        if (((n35) this.e) != null) {
            for (int i = 0; i < n25VarArr2.length; i++) {
                n35 n35Var = (n35) this.e;
                n25 n25Var = n25VarArr2[i];
                n25 c = n35Var.c(n25Var.a, n25Var.c);
                if (c != null && c.c(n25VarArr2[i])) {
                    n25VarArr2[i] = c;
                }
            }
        }
        return n25VarArr2;
    }

    public final void m(Runnable runnable) {
        tzb tzbVar = (tzb) this.b;
        if (tzbVar.a.getLooper().getThread().isAlive()) {
            tzbVar.f(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            w94 w94Var = (w94) this.d;
            if (w94Var == null) {
                w94Var = new w94();
                this.d = w94Var;
            }
            w94Var.d = colorStateList;
            w94Var.c = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        v2h.q(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        w94 w94Var = (w94) this.e;
        if (w94Var == null) {
            w94Var = new w94();
            this.e = w94Var;
        }
        w94Var.d = colorStateList;
        w94Var.c = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        w94 w94Var = (w94) this.e;
        if (w94Var == null) {
            w94Var = new w94();
            this.e = w94Var;
        }
        w94Var.e = mode;
        w94Var.b = true;
        b();
    }

    public final boolean r() {
        return ((po8) this.b).b() && ((po8) this.c).b() && ((po8) this.d).b() && ((po8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f8, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rge s(int i) {
        vi4 vi4Var;
        s63 s63Var;
        String str;
        String str2;
        String str3;
        yc7 yc7Var = (yc7) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = yc7Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            n35 n35Var = (n35) this.e;
            if (n35Var != null && n35Var.a.length == 0 && n35Var.b.length == 0) {
                return null;
            }
            return k(new n25[0], new n25[0], new HashMap(), true, 0);
        }
        vi4 d = yc7Var.d();
        if (((n35) this.e) == null || i == 2 || d == null || (vi4Var = (vi4) this.f) == null || !d.a.equals(vi4Var.a)) {
            n35 n35Var2 = (n35) this.e;
            if (n35Var2 != null && d == null && i == 0 && ((m35) this.c).equals(n35Var2.d)) {
                long[] a = yc7Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = yc7Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                n35 n35Var3 = (n35) this.e;
                n25[] n25VarArr = n35Var3.a;
                n25[] n25VarArr2 = n35Var3.b;
                long[] jArr = new long[n25VarArr.length + n25VarArr2.length];
                int length = n25VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = n25VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = n25VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = n25VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        s63 b = yc7Var.b("generation_modified > ?", new String[]{Long.toString(((vi4) this.f).b)});
        n25[] n25VarArr3 = (n25[]) b.c;
        n25[] n25VarArr4 = (n25[]) b.b;
        long[] a3 = yc7Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = yc7Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[n25VarArr4.length + n25VarArr3.length];
        int length3 = n25VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = n25VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = n25VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = n25VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            yc7 yc7Var2 = yc7Var;
            if (((n35) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            yc7Var = yc7Var2;
        }
        yc7 yc7Var3 = yc7Var;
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
                yc7Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            yc7 yc7Var4 = yc7Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                yc7Var4 = yc7Var4;
                yc7Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            s63Var = new s63(arrayList3.toArray(new n25[0]), arrayList6.toArray(new n25[0]), (Object) hashMap, (byte) 10);
        } else {
            s63Var = null;
        }
        n25[] n25VarArr5 = s63Var != null ? (n25[]) s63Var.b : null;
        if (n25VarArr5 != null && n25VarArr5.length != 0) {
            n25[] n25VarArr6 = (n25[]) Arrays.copyOf(n25VarArr4, n25VarArr4.length + n25VarArr5.length);
            System.arraycopy(n25VarArr5, 0, n25VarArr6, n25VarArr4.length, n25VarArr5.length);
            n25VarArr4 = n25VarArr6;
        }
        n25[] n25VarArr7 = s63Var != null ? (n25[]) s63Var.c : null;
        if (n25VarArr7 != null && n25VarArr7.length != 0) {
            n25[] n25VarArr8 = (n25[]) Arrays.copyOf(n25VarArr3, n25VarArr3.length + n25VarArr7.length);
            System.arraycopy(n25VarArr7, 0, n25VarArr8, n25VarArr3.length, n25VarArr7.length);
            n25VarArr3 = n25VarArr8;
        }
        n25[] a5 = jkf.a(((n35) this.e).a, n25VarArr4, copyOf2);
        n25[] a6 = jkf.a(((n35) this.e).b, n25VarArr3, copyOf2);
        int length6 = n25VarArr4.length + n25VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((n35) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (s63Var != null) {
            hashMap2.putAll((HashMap) s63Var.d);
        }
        n35 n35Var4 = (n35) this.e;
        if (a5 != n35Var4.a || a6 != n35Var4.b || !hashMap2.equals(n35Var4.c) || !((m35) this.c).equals(((n35) this.e).d)) {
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
        sd4 sd4Var = ((id4) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        sd4Var.B1();
        sd4Var.l.h.b(40, intValue, 0).b();
        sd4Var.m.e(21, new uf(intValue, (byte) 5));
    }

    public s35(yc7 yc7Var, m35 m35Var, String str) {
        this.b = yc7Var;
        this.c = m35Var;
        this.d = str;
    }

    public s35(fr9 fr9Var) {
        this.b = fr9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public s35(Object obj, Looper looper, Looper looper2, rzb rzbVar, id4 id4Var) {
        this.b = rzbVar.a(looper, null);
        this.c = rzbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = id4Var;
    }

    public s35(int[] iArr, j4e[] j4eVarArr, int[] iArr2, int[][][] iArr3, j4e j4eVar) {
        this.b = iArr;
        this.c = j4eVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = j4eVar;
        this.a = iArr.length;
    }

    public s35(View view) {
        this.a = -1;
        this.b = view;
        this.c = er.a();
    }
}
