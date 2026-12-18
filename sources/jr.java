// default package

import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class jr {
    public int a;
    public int b;
    public Object c;
    public Object d;

    public jr(int[] iArr) {
        SecureRandom secureRandom = rs7.a;
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 : iArr) {
            if (i2 < i) {
                i = i2;
            }
        }
        this.a = Math.max(i, 1);
        int i3 = TLObject.FLAG_31;
        for (int i4 : iArr) {
            if (i3 < i4) {
                i3 = i4;
            }
        }
        this.b = i3;
        int i5 = i3 + 1;
        int[] iArr2 = new int[i5];
        for (int i6 : iArr) {
            iArr2[i6] = iArr2[i6] + 1;
        }
        int i7 = this.b + 1;
        int[] iArr3 = new int[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            iArr3[i8] = -1;
        }
        iArr2[0] = 0;
        int[] iArr4 = new int[i7];
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 1; i11 < i5; i11++) {
            i10 = (i10 + iArr2[i11 - 1]) << 1;
            iArr4[i11] = i10;
            i9 = (iArr2[i11] + i10) - 1;
            iArr3[i11] = i9;
        }
        Object[] objArr = {iArr4, Integer.valueOf(i9)};
        this.c = iArr3;
        int[] iArr5 = (int[]) objArr[0];
        int[] iArr6 = new int[((Integer) objArr[1]).intValue() + 1];
        for (int i12 = 0; i12 < iArr.length; i12++) {
            int i13 = iArr[i12];
            if (i13 != 0) {
                int i14 = iArr5[i13];
                iArr5[i13] = i14 + 1;
                iArr6[i14] = i12;
            }
        }
        this.d = iArr6;
    }

    public final void a(float f) {
        int i = this.a;
        float[] fArr = (float[]) this.c;
        if (i == fArr.length) {
            fArr = Arrays.copyOf(fArr, i << 1);
            this.c = fArr;
        }
        int i2 = this.a;
        this.a = i2 + 1;
        fArr[i2] = f;
    }

    public final synchronized void b(long j, Object obj) {
        if (this.b > 0) {
            if (j <= ((long[]) this.c)[((this.a + r0) - 1) % ((Object[]) this.d).length]) {
                g();
            }
        }
        h();
        int i = this.a;
        int i2 = this.b;
        Object[] objArr = (Object[]) this.d;
        int length = (i + i2) % objArr.length;
        ((long[]) this.c)[length] = j;
        objArr[length] = obj;
        this.b = i2 + 1;
    }

    public final void c(View view) {
        if (view == null) {
            a(-1.0f);
            return;
        }
        a(view.getVisibility());
        a(view.getLeft());
        a(view.getTop());
        a(view.getRight());
        a(view.getBottom());
        a(view.getScrollX());
        a(view.getScrollY());
        a(view.getTranslationX());
        a(view.getTranslationY());
        a(view.getScaleX());
        a(view.getScaleY());
        a(view.getRotation());
        a(view.getRotationX());
        a(view.getRotationY());
        a(view.getPivotX());
        a(view.getPivotY());
        a(view.getAlpha());
    }

    public final void d(boolean z) {
        a(z ? 1.0f : 0.0f);
    }

    public final qlc e() {
        return new qlc(this.a, this.b, (String) this.c, (String) this.d);
    }

    public final void f() {
        new Handler(Looper.getMainLooper()).post(new us6((Object) this, (byte) 20));
    }

    public final synchronized void g() {
        this.a = 0;
        this.b = 0;
        Arrays.fill((Object[]) this.d, (Object) null);
    }

    public final void h() {
        int length = ((Object[]) this.d).length;
        if (this.b < length) {
            return;
        }
        int i = length << 1;
        long[] jArr = new long[i];
        Object[] objArr = new Object[i];
        int i2 = this.a;
        int i3 = length - i2;
        System.arraycopy((long[]) this.c, i2, jArr, 0, i3);
        System.arraycopy((Object[]) this.d, this.a, objArr, 0, i3);
        int i4 = this.a;
        if (i4 > 0) {
            System.arraycopy((long[]) this.c, 0, jArr, i3, i4);
            System.arraycopy((Object[]) this.d, 0, objArr, i3, this.a);
        }
        this.c = jArr;
        this.d = objArr;
        this.a = 0;
    }

    public final Object j(String str) {
        if (str == null) {
            ild.c("key == null");
            return null;
        }
        synchronized (this) {
            Object obj = ((LinkedHashMap) this.c).get(str);
            if (obj != null) {
                return obj;
            }
            return null;
        }
    }

    public final void k(String str) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
        Object remove = linkedHashMap.remove(str);
        if (remove != null) {
            linkedHashMap.put(str, remove);
        }
    }

    public final void l(Typeface typeface) {
        int i;
        byte b = 0;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.a) != -1) {
            typeface = pr.a(typeface, i, (this.b & 2) != 0);
        }
        qr qrVar = (qr) this.d;
        WeakReference weakReference = (WeakReference) this.c;
        if (qrVar.m) {
            qrVar.l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                WeakHashMap weakHashMap = c2d.a;
                boolean isAttachedToWindow = textView.isAttachedToWindow();
                int i2 = qrVar.j;
                if (isAttachedToWindow) {
                    textView.post(new kr(textView, typeface, i2, b));
                } else {
                    textView.setTypeface(typeface, i2);
                }
            }
        }
    }

    public final synchronized Object m() {
        return this.b == 0 ? null : o();
    }

    public final synchronized Object n(long j) {
        Object obj;
        obj = null;
        while (this.b > 0 && j - ((long[]) this.c)[this.a] >= 0) {
            obj = o();
        }
        return obj;
    }

    public final Object o() {
        nif.q(this.b > 0);
        Object[] objArr = (Object[]) this.d;
        int i = this.a;
        Object obj = objArr[i];
        objArr[i] = null;
        this.a = (i + 1) % objArr.length;
        this.b--;
        return obj;
    }

    public Object p(String str, Object obj) {
        Object put;
        if (str == null || obj == null) {
            ild.c("key == null || value == null");
            return null;
        }
        synchronized (this) {
            this.a += s(obj, str);
            put = ((LinkedHashMap) this.c).put(str, obj);
            if (put != null) {
                this.a -= s(put, str);
            }
        }
        String[] split = str.split("@");
        if (split.length > 1) {
            ArrayList arrayList = (ArrayList) ((LinkedHashMap) this.d).get(split[0]);
            if (arrayList == null) {
                arrayList = new ArrayList();
                ((LinkedHashMap) this.d).put(split[0], arrayList);
            }
            if (!arrayList.contains(split[1])) {
                arrayList.add(split[1]);
            }
        }
        if (put != null) {
            i(put, obj, str);
        }
        w(this.b, str);
        return put;
    }

    public final int q(rd rdVar, int[] iArr) {
        int i = this.a;
        while (true) {
            int i2 = 1;
            if (i > this.b) {
                throw new p50(String.format("[%s] Bad code at the bit index '%d'.", getClass().getSimpleName(), Integer.valueOf(iArr[0])));
            }
            int i3 = ((int[]) this.c)[i];
            if (i3 >= 0) {
                int i4 = iArr[0];
                int i5 = i - 1;
                int i6 = 0;
                while (i5 >= 0) {
                    if (rdVar.o0(i4 + i5)) {
                        i6 += i2;
                    }
                    i5--;
                    i2 <<= 1;
                }
                if (i3 >= i6) {
                    int i7 = ((int[]) this.d)[i6];
                    iArr[0] = iArr[0] + i;
                    return i7;
                }
            }
            i++;
        }
    }

    public final void r(String str) {
        Object remove;
        ArrayList arrayList;
        if (str == null) {
            ild.c("key == null");
            return;
        }
        synchronized (this) {
            remove = ((LinkedHashMap) this.c).remove(str);
            if (remove != null) {
                this.a -= s(remove, str);
            }
        }
        if (remove != null) {
            String[] split = str.split("@");
            if (split.length > 1 && (arrayList = (ArrayList) ((LinkedHashMap) this.d).get(split[0])) != null) {
                arrayList.remove(split[1]);
                if (arrayList.isEmpty()) {
                    ((LinkedHashMap) this.d).remove(split[0]);
                }
            }
            i(remove, null, str);
        }
    }

    public final int s(Object obj, String str) {
        int v = v(obj);
        if (v >= 0) {
            return v;
        }
        throw new IllegalStateException("Negative size: " + str + "=" + obj);
    }

    public final void t(String str) {
        String n = ns7.n(str);
        nif.h(n == null || ns7.m(n), "Not a video MIME type: %s", n);
        this.d = n;
    }

    public final synchronized int u() {
        return this.b;
    }

    public int v(Object obj) {
        return 1;
    }

    public final void w(int i, String str) {
        ArrayList arrayList;
        synchronized (this) {
            Iterator it = ((LinkedHashMap) this.c).entrySet().iterator();
            while (it.hasNext() && this.a > i && !((LinkedHashMap) this.c).isEmpty()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                if (str == null || !str.equals(str2)) {
                    Object value = entry.getValue();
                    this.a -= s(value, str2);
                    it.remove();
                    String[] split = str2.split("@");
                    if (split.length > 1 && (arrayList = (ArrayList) ((LinkedHashMap) this.d).get(split[0])) != null) {
                        arrayList.remove(split[1]);
                        if (arrayList.isEmpty()) {
                            ((LinkedHashMap) this.d).remove(split[0]);
                        }
                    }
                    i(value, null, str2);
                }
            }
        }
    }

    public void i(Object obj, Object obj2, String str) {
    }

    public jr(int i) {
        if (i > 0) {
            this.b = i;
            this.c = new LinkedHashMap(0, 0.75f, true);
            this.d = new LinkedHashMap();
            return;
        }
        nn6.k("maxSize <= 0");
        throw null;
    }

    public jr() {
        this.c = new long[10];
        this.d = new Object[10];
    }
}
