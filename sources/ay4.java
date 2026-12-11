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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ay4 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ay4() {
        this.b = new kg8();
        this.c = new kg8();
        this.d = new kg8();
        this.e = new kg8();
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
    public final void a(long j, o58 o58Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                mi9 mi9Var = (mi9) priorityQueue.peek();
                String str = nkc.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            o58 o58Var2 = arrayDeque2.isEmpty() ? new o58() : (o58) arrayDeque2.pop();
            o58Var2.K(o58Var.a());
            System.arraycopy(o58Var.a, o58Var.b, o58Var2.a, 0, o58Var2.a());
            mi9 mi9Var2 = (mi9) this.f;
            if (mi9Var2 != null && j == mi9Var2.b) {
                mi9Var2.a.add(o58Var2);
                return;
            }
            mi9 mi9Var3 = arrayDeque.isEmpty() ? new mi9() : (mi9) arrayDeque.pop();
            ArrayList arrayList = mi9Var3.a;
            g5f.f(j != -9223372036854775807L);
            g5f.p(arrayList.isEmpty());
            mi9Var3.b = j;
            arrayList.add(o58Var2);
            priorityQueue.add(mi9Var3);
            this.f = mi9Var3;
            int i2 = this.a;
            if (i2 != -1) {
                d(i2);
                return;
            }
            return;
        }
        ((ni9) this.b).q(j, o58Var);
    }

    public final void b() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((m54) this.d) != null) {
                m54 m54Var = (m54) this.f;
                if (m54Var == null) {
                    m54Var = new m54();
                    this.f = m54Var;
                }
                m54Var.c = null;
                m54Var.b = false;
                m54Var.d = null;
                m54Var.a = false;
                WeakHashMap weakHashMap = qpc.a;
                ColorStateList c = ipc.c(view);
                if (c != null) {
                    m54Var.b = true;
                    m54Var.c = c;
                }
                PorterDuff.Mode d = ipc.d(view);
                if (d != null) {
                    m54Var.a = true;
                    m54Var.d = d;
                }
                if (m54Var.b || m54Var.a) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = eq.b;
                    jl9.n(background, m54Var, drawableState);
                    return;
                }
            }
            m54 m54Var2 = (m54) this.e;
            if (m54Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = eq.b;
                jl9.n(background, m54Var2, drawableState2);
            } else {
                m54 m54Var3 = (m54) this.d;
                if (m54Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = eq.b;
                    jl9.n(background, m54Var3, drawableState3);
                }
            }
        }
    }

    public final void c() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f;
        byteBuffer.position(0);
        kg8 kg8Var = (kg8) this.b;
        if (kg8Var.f == null) {
            kg8Var.a();
        }
        float[] fArr = kg8Var.f;
        kg8 kg8Var2 = (kg8) this.c;
        if (kg8Var2.f == null) {
            kg8Var2.a();
        }
        float[] fArr2 = kg8Var2.f;
        kg8 kg8Var3 = (kg8) this.d;
        if (kg8Var3.f == null) {
            kg8Var3.a();
        }
        float[] fArr3 = kg8Var3.f;
        kg8 kg8Var4 = (kg8) this.e;
        if (kg8Var4.f == null) {
            kg8Var4.a();
        }
        float[] fArr4 = kg8Var4.f;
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
            mi9 mi9Var = (mi9) priorityQueue.poll();
            String str = nkc.a;
            int i2 = 0;
            while (true) {
                arrayList = mi9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((ni9) this.b).q(mi9Var.b, (o58) arrayList.get(i2));
                ((ArrayDeque) this.c).push((o58) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            mi9 mi9Var2 = (mi9) this.f;
            if (mi9Var2 != null && mi9Var2.b == mi9Var.b) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(mi9Var);
        }
    }

    public final klc e(vd4 vd4Var) {
        wo3 b = ((q57) this.b).b(null, null);
        HashMap hashMap = (HashMap) b.d;
        vw4[] vw4VarArr = (vw4[]) b.b;
        vw4[] l = l(vw4VarArr);
        vw4[] vw4VarArr2 = (vw4[]) b.c;
        vw4[] l2 = l(vw4VarArr2);
        j23 j23Var = vw4.k;
        Arrays.sort(l, j23Var);
        Arrays.sort(l2, j23Var);
        int length = vw4VarArr.length + vw4VarArr2.length;
        this.f = vd4Var;
        vx4 vx4Var = (vx4) this.e;
        if (vx4Var != null && Arrays.equals(l, vx4Var.a) && Arrays.equals(l2, ((vx4) this.e).b) && hashMap.equals(((vx4) this.e).c) && ((ux4) this.c).equals(((vx4) this.e).d)) {
            return null;
        }
        return k(l, l2, hashMap, true, length);
    }

    public final ColorStateList f() {
        m54 m54Var = (m54) this.e;
        if (m54Var != null) {
            return (ColorStateList) m54Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode g() {
        m54 m54Var = (m54) this.e;
        if (m54Var != null) {
            return (PorterDuff.Mode) m54Var.d;
        }
        return null;
    }

    public final void h(AttributeSet attributeSet, int i) {
        ColorStateList i2;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = u99.z;
        op9 v = op9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        View view2 = (View) this.b;
        qpc.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                eq eqVar = (eq) this.c;
                Context context2 = view.getContext();
                int i3 = this.a;
                synchronized (eqVar) {
                    try {
                        i2 = eqVar.a.i(context2, i3);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i2 != null) {
                    n(i2);
                }
            }
            if (typedArray.hasValue(1)) {
                ipc.f(view, v.l(1));
            }
            if (typedArray.hasValue(2)) {
                ipc.g(view, lt3.b(typedArray.getInt(2, -1), null));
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
        eq eqVar = (eq) this.c;
        if (eqVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (eqVar) {
                colorStateList = eqVar.a.i(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        b();
    }

    public final klc k(vw4[] vw4VarArr, vw4[] vw4VarArr2, HashMap hashMap, boolean z, int i) {
        HashMap hashMap2 = new HashMap();
        for (vw4 vw4Var : vw4VarArr) {
            hashMap2.put(Integer.valueOf(vw4Var.b), (String) hashMap.get(Integer.valueOf(vw4Var.b)));
        }
        for (vw4 vw4Var2 : vw4VarArr2) {
            hashMap2.put(Integer.valueOf(vw4Var2.b), (String) hashMap.get(Integer.valueOf(vw4Var2.b)));
        }
        this.a++;
        vx4 b = vx4.b(vw4VarArr, vw4VarArr2, hashMap2, (String) this.d, (ux4) this.c, (vx4) this.e);
        this.e = b;
        klc klcVar = new klc();
        klcVar.c = b;
        klcVar.a = z;
        klcVar.b = i;
        return klcVar;
    }

    public final vw4[] l(vw4[] vw4VarArr) {
        vw4[] vw4VarArr2 = (vw4[]) vw4VarArr.clone();
        if (((vx4) this.e) != null) {
            for (int i = 0; i < vw4VarArr2.length; i++) {
                vx4 vx4Var = (vx4) this.e;
                vw4 vw4Var = vw4VarArr2[i];
                vw4 c = vx4Var.c(vw4Var.a, vw4Var.c);
                if (c != null && c.c(vw4VarArr2[i])) {
                    vw4VarArr2[i] = c;
                }
            }
        }
        return vw4VarArr2;
    }

    public final void m(Runnable runnable) {
        gpb gpbVar = (gpb) this.b;
        if (gpbVar.a.getLooper().getThread().isAlive()) {
            gpbVar.e(runnable);
        }
    }

    public final void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            m54 m54Var = (m54) this.d;
            if (m54Var == null) {
                m54Var = new m54();
                this.d = m54Var;
            }
            m54Var.c = colorStateList;
            m54Var.b = true;
        } else {
            this.d = null;
        }
        b();
    }

    public final void o(int i) {
        g5f.p(i >= 0);
        this.a = i;
        d(i);
    }

    public final void p(ColorStateList colorStateList) {
        m54 m54Var = (m54) this.e;
        if (m54Var == null) {
            m54Var = new m54();
            this.e = m54Var;
        }
        m54Var.c = colorStateList;
        m54Var.b = true;
        b();
    }

    public final void q(PorterDuff.Mode mode) {
        m54 m54Var = (m54) this.e;
        if (m54Var == null) {
            m54Var = new m54();
            this.e = m54Var;
        }
        m54Var.d = mode;
        m54Var.a = true;
        b();
    }

    public final boolean r() {
        return ((kg8) this.b).b() && ((kg8) this.c).b() && ((kg8) this.d).b() && ((kg8) this.e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02f7, code lost:
    
        if (java.util.Arrays.equals(r4, r5) != false) goto L107;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final klc s(int i) {
        vd4 vd4Var;
        wo3 wo3Var;
        String str;
        String str2;
        String str3;
        q57 q57Var = (q57) this.b;
        int i2 = Build.VERSION.SDK_INT;
        Context context = q57Var.a;
        if (i2 < 33 ? context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 : !(context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 || context.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0)) {
            this.f = null;
            vx4 vx4Var = (vx4) this.e;
            if (vx4Var != null && vx4Var.a.length == 0 && vx4Var.b.length == 0) {
                return null;
            }
            return k(new vw4[0], new vw4[0], new HashMap(), true, 0);
        }
        vd4 d = q57Var.d();
        if (((vx4) this.e) == null || i == 2 || d == null || (vd4Var = (vd4) this.f) == null || !d.a.equals(vd4Var.a)) {
            vx4 vx4Var2 = (vx4) this.e;
            if (vx4Var2 != null && d == null && i == 0 && ((ux4) this.c).equals(vx4Var2.d)) {
                long[] a = q57Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
                long[] a2 = q57Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
                long[] copyOf = Arrays.copyOf(a, a.length + a2.length);
                System.arraycopy(a2, 0, copyOf, a.length, a2.length);
                Arrays.sort(copyOf);
                vx4 vx4Var3 = (vx4) this.e;
                vw4[] vw4VarArr = vx4Var3.a;
                vw4[] vw4VarArr2 = vx4Var3.b;
                long[] jArr = new long[vw4VarArr.length + vw4VarArr2.length];
                int length = vw4VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    jArr[i4] = vw4VarArr[i3].b();
                    i3++;
                    i4++;
                }
                int length2 = vw4VarArr2.length;
                int i5 = 0;
                while (i5 < length2) {
                    jArr[i4] = vw4VarArr2[i5].b();
                    i5++;
                    i4++;
                }
                Arrays.sort(jArr);
            }
            return e(d);
        }
        wo3 b = q57Var.b("generation_modified > ?", new String[]{Long.toString(((vd4) this.f).b)});
        vw4[] vw4VarArr3 = (vw4[]) b.c;
        vw4[] vw4VarArr4 = (vw4[]) b.b;
        long[] a3 = q57Var.a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false);
        long[] a4 = q57Var.a(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true);
        long[] copyOf2 = Arrays.copyOf(a3, a3.length + a4.length);
        System.arraycopy(a4, 0, copyOf2, a3.length, a4.length);
        Arrays.sort(copyOf2);
        long[] jArr2 = new long[8];
        long[] jArr3 = new long[vw4VarArr4.length + vw4VarArr3.length];
        int length3 = vw4VarArr4.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length3) {
            jArr3[i7] = vw4VarArr4[i6].b();
            i6++;
            i7++;
        }
        int length4 = vw4VarArr3.length;
        int i8 = 0;
        while (i8 < length4) {
            jArr3[i7] = vw4VarArr3[i8].b();
            i8++;
            i7++;
        }
        Arrays.sort(jArr3);
        int length5 = copyOf2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length5) {
            long j = copyOf2[i9];
            q57 q57Var2 = q57Var;
            if (((vx4) this.e).c((int) j, (j >>> 32) != 0) == null && Arrays.binarySearch(jArr3, j) < 0) {
                if (i10 == jArr2.length) {
                    jArr2 = Arrays.copyOf(jArr2, i10 << 1);
                }
                jArr2[i10] = j;
                i10++;
            }
            i9++;
            q57Var = q57Var2;
        }
        q57 q57Var3 = q57Var;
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
                q57Var3.c(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, false, "_id IN (" + TextUtils.join(",", arrayList.subList(i11, Math.min(arrayList.size(), i12))) + ")", null, arrayList3, hashMap);
                i11 = i12;
                arrayList4 = arrayList5;
            }
            ArrayList arrayList6 = arrayList4;
            q57 q57Var4 = q57Var3;
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                int i14 = i13 + 500;
                q57Var4 = q57Var4;
                q57Var4.c(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, str3 + TextUtils.join(str2, arrayList2.subList(i13, Math.min(arrayList2.size(), i14))) + str, null, arrayList6, hashMap);
                arrayList3 = arrayList3;
                i13 = i14;
                str = str;
                str2 = str2;
                str3 = str3;
            }
            wo3Var = new wo3(arrayList3.toArray(new vw4[0]), arrayList6.toArray(new vw4[0]), (Object) hashMap, (byte) 5);
        } else {
            wo3Var = null;
        }
        vw4[] vw4VarArr5 = wo3Var != null ? (vw4[]) wo3Var.b : null;
        if (vw4VarArr5 != null && vw4VarArr5.length != 0) {
            vw4[] vw4VarArr6 = (vw4[]) Arrays.copyOf(vw4VarArr4, vw4VarArr4.length + vw4VarArr5.length);
            System.arraycopy(vw4VarArr5, 0, vw4VarArr6, vw4VarArr4.length, vw4VarArr5.length);
            vw4VarArr4 = vw4VarArr6;
        }
        vw4[] vw4VarArr7 = wo3Var != null ? (vw4[]) wo3Var.c : null;
        if (vw4VarArr7 != null && vw4VarArr7.length != 0) {
            vw4[] vw4VarArr8 = (vw4[]) Arrays.copyOf(vw4VarArr3, vw4VarArr3.length + vw4VarArr7.length);
            System.arraycopy(vw4VarArr7, 0, vw4VarArr8, vw4VarArr3.length, vw4VarArr7.length);
            vw4VarArr3 = vw4VarArr8;
        }
        vw4[] a5 = ond.a(((vx4) this.e).a, vw4VarArr4, copyOf2);
        vw4[] a6 = ond.a(((vx4) this.e).b, vw4VarArr3, copyOf2);
        int length6 = vw4VarArr4.length + vw4VarArr3.length;
        this.f = d;
        HashMap hashMap2 = new HashMap(((vx4) this.e).c);
        hashMap2.putAll((HashMap) b.d);
        if (wo3Var != null) {
            hashMap2.putAll((HashMap) wo3Var.d);
        }
        vx4 vx4Var4 = (vx4) this.e;
        if (a5 != vx4Var4.a || a6 != vx4Var4.b || !hashMap2.equals(vx4Var4.c) || !((ux4) this.c).equals(((vx4) this.e).d)) {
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
        a94 a94Var = ((r84) this.d).b;
        ((Integer) obj2).getClass();
        int intValue = ((Integer) obj).intValue();
        a94Var.y1();
        a94Var.l.h.b(40, intValue, 0).b();
        a94Var.m.e(21, new se(intValue, (byte) 4));
    }

    public ay4(q57 q57Var, ux4 ux4Var, String str) {
        this.b = q57Var;
        this.c = ux4Var;
        this.d = str;
    }

    public ay4(ni9 ni9Var) {
        this.b = ni9Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }

    public ay4(Object obj, Looper looper, Looper looper2, epb epbVar, r84 r84Var) {
        this.b = epbVar.a(looper, null);
        this.c = epbVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = r84Var;
    }

    public ay4(int[] iArr, aac[] aacVarArr, int[] iArr2, int[][][] iArr3, aac aacVar) {
        this.b = iArr;
        this.c = aacVarArr;
        this.e = iArr3;
        this.d = iArr2;
        this.f = aacVar;
        this.a = iArr.length;
    }

    public ay4(View view) {
        this.a = -1;
        this.b = view;
        this.c = eq.a();
    }
}
