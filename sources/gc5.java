// default package

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class gc5 {
    public final x20 a;
    public final ckd b;
    public final hc5 d;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public jg9 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public Object t;
    public byte e = 0;
    public final float[] l = new float[2];
    public final int[] m = new int[2];
    public int s = TLObject.FLAG_31;
    public final int[] u = new int[2];
    public final fc5 v = new fc5(this, 0);
    public final xb5 w = new xb5(this, 1);
    public final ic5 c = new ic5();

    public gc5(x20 x20Var, ckd ckdVar) {
        this.a = x20Var;
        this.b = ckdVar;
        this.d = new hc5(x20Var, this);
    }

    public final void a(float f, float f2, int i, int i2) {
        this.r = true;
        try {
            this.b.F2(f, f2, i, i2);
        } finally {
            this.r = false;
        }
    }

    public final void b() {
        if (this.e != 0) {
            e();
            if (this.e == 3) {
                this.e = (byte) 0;
                this.h = false;
                i();
                int i = this.j;
                this.b.L2(i, i != this.f);
            }
        }
    }

    public final void c() {
        ic5 ic5Var = this.c;
        float f = ic5Var.z;
        int i = ic5Var.r;
        if (f > 0.0f) {
            i++;
        }
        if (i > this.g) {
            this.g = i;
            g();
            return;
        }
        if (this.h) {
            return;
        }
        x20 x20Var = this.a;
        float height = x20Var.getHeight();
        int[] iArr = this.m;
        if (ic5Var.f(height, iArr)) {
            int childCount = x20Var.getChildCount();
            int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i3 = TLObject.FLAG_31;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = x20Var.getChildAt(i4);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b.a;
                boolean z = ChatAttachAlertPhotoLayout.W1;
                int c1 = chatAttachAlertPhotoLayout.c1(childAt);
                if (c1 >= 0) {
                    i2 = Math.min(i2, c1);
                    i3 = Math.max(i3, c1);
                }
            }
            if (i2 > iArr[0] || i3 < iArr[1]) {
                g();
            }
        }
    }

    public final void d() {
        int i = this.j;
        ic5 ic5Var = this.c;
        k(false, ic5Var.a[i]);
        this.e = (byte) 3;
        this.g = this.j;
        int i2 = ic5Var.c(0) == this.j ? 0 : 1;
        float a = ic5Var.a(i2);
        x20 x20Var = this.a;
        float height = x20Var.getHeight();
        int[] iArr = this.m;
        if (ic5Var.f(height, iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            ic5Var.k(i2, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, TLObject.FLAG_31);
        }
        x20Var.invalidate();
    }

    public final void e() {
        byte b = this.e;
        if (b == 1) {
            hc5 hc5Var = this.d;
            if (hc5Var.e == 2) {
                hc5Var.e = (byte) 3;
                hc5Var.g = -1;
                hc5Var.f = -1;
            }
            ic5 ic5Var = this.c;
            this.j = ic5Var.h(ic5Var.w);
            this.e = (byte) 2;
            b = 2;
        }
        if (b == 2) {
            ValueAnimator valueAnimator = this.k;
            if (valueAnimator != null) {
                this.k = null;
                valueAnimator.cancel();
            }
            d();
        }
    }

    public final void f() {
        if (this.r || this.e == 0) {
            return;
        }
        this.o = true;
        boolean z = this.p;
        x20 x20Var = this.a;
        if (!z) {
            this.p = true;
            x20Var.postOnAnimation(this.w);
        }
        x20Var.invalidate();
    }

    public final void g() {
        this.h = true;
        float height = this.a.getHeight();
        ic5 ic5Var = this.c;
        int[] iArr = this.m;
        if (!ic5Var.f(height, iArr)) {
            a(ic5.g(ic5Var.a(0), ic5Var.a(1), ic5Var.z), 0.0f, this.g, TLObject.FLAG_31);
            return;
        }
        int i = (iArr[0] + iArr[1]) / 2;
        int i2 = ic5Var.z > 0.0f ? 1 : 0;
        float[] fArr = this.l;
        ic5Var.k(i2, i, fArr);
        a(ic5Var.a(i2), fArr[1], this.g, i);
    }

    /* JADX WARN: Type inference failed for: r6v16, types: [boolean] */
    public final void h() {
        if (this.o) {
            return;
        }
        ic5 ic5Var = this.c;
        int i = ic5Var.r;
        int i2 = TLObject.FLAG_31;
        if (i >= 0) {
            int i3 = ic5Var.z < 0.5f ? 0 : 1;
            int c = ic5Var.c(i3);
            int i4 = ic5Var.i(c, (Math.max(0, (int) Math.floor((ic5Var.o - ic5Var.a(i3)) / ic5Var.y)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((ic5Var.n - ic5Var.A) / ic5Var.y)) - (i3 == 0 ? ic5Var.v : 0))));
            if (ic5Var.f) {
                if (i4 == 0) {
                    i2 = -1;
                } else {
                    i4--;
                }
            }
            ?? r6 = ic5Var.g;
            if (i4 < r6) {
                i2 = (-3) - i4;
            } else {
                int i5 = i4 - (r6 == true ? 1 : 0);
                if (i5 >= 0 && i5 < ic5Var.h) {
                    i2 = i5;
                }
            }
        }
        this.s = i2;
        Object obj = null;
        if (i2 >= 0 && i2 >= 0) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.X1;
            int size = arrayList.size();
            if (i2 < size) {
                obj = arrayList.get(i2);
            } else {
                int i6 = i2 - size;
                ix4 ix4Var = ((ChatAttachAlertPhotoLayout) this.b.a).r1;
                if (ix4Var != null) {
                    Object[] objArr = ix4Var.e;
                    if (i6 < objArr.length) {
                        obj = objArr[i6];
                    }
                }
            }
        }
        this.t = obj;
        int i7 = this.s;
        for (int i8 = 0; i8 <= 1; i8++) {
            int c2 = ic5Var.c(i8);
            int l = ic5Var.r < 0 ? -1 : ic5Var.l(c2, i7);
            this.u[i8] = l < 0 ? -1 : l / c2;
        }
    }

    public final void i() {
        jg9 jg9Var = this.n;
        if (jg9Var != null) {
            jg9Var.a.unregisterObserver(this.v);
            this.n = null;
        }
        this.a.removeCallbacks(this.w);
        this.q = false;
        this.p = false;
        this.o = false;
        this.s = TLObject.FLAG_31;
        this.t = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0062, code lost:
    
        if (r2 < 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j() {
        if (!this.o || this.e == 0) {
            return;
        }
        this.o = false;
        ic5 ic5Var = this.c;
        boolean z = ic5Var.f;
        boolean z2 = ic5Var.g;
        int i = ic5Var.i;
        ckd ckdVar = this.b;
        ckdVar.H2(ic5Var);
        if (ic5Var.h <= 0 || ic5Var.f != z || ic5Var.g != z2 || ic5Var.i != i) {
            this.q = true;
            return;
        }
        int i2 = this.s;
        if (i2 >= 0) {
            Object obj = this.t;
            if (obj != null) {
                if (obj instanceof lx4) {
                    ix4 ix4Var = ((ChatAttachAlertPhotoLayout) ckdVar.a).r1;
                    if (ix4Var != null) {
                        lx4 lx4Var = (lx4) obj;
                        lx4[] lx4VarArr = ix4Var.e;
                        for (int i3 = 0; i3 < lx4VarArr.length; i3++) {
                            lx4 lx4Var2 = lx4VarArr[i3];
                            if (lx4Var2 == lx4Var || lx4Var2.d(lx4Var)) {
                                i2 = ChatAttachAlertPhotoLayout.X1.size() + i3;
                                break;
                            }
                        }
                    }
                } else {
                    i2 = ChatAttachAlertPhotoLayout.X1.indexOf(obj);
                }
            }
            i2 = Integer.MIN_VALUE;
            if (i2 == Integer.MIN_VALUE) {
                i2 = Math.min(this.s, ic5Var.h - 1);
            }
        }
        int i4 = ic5Var.r;
        if (i4 >= 0) {
            int i5 = i4 + 1;
            if (!ic5Var.k) {
                int[] iArr = this.u;
                int l = (iArr[0] < 0 || iArr[1] < 0) ? -1 : ic5Var.l(i4, i2);
                if (l >= 0) {
                    int i6 = (l / i4) - iArr[0];
                    int l2 = (ic5Var.l(i5, i2) / i5) - iArr[1];
                    ic5Var.s -= ic5Var.j(i4) * i6;
                    ic5Var.t -= ic5Var.j(i5) * l2;
                    ic5Var.u -= i6 - l2;
                }
                float b = ic5Var.b(ic5Var.s, i4);
                float b2 = ic5Var.b(ic5Var.t, i5);
                if (b != ic5Var.s || b2 != ic5Var.t) {
                    ic5Var.s = b;
                    ic5Var.t = b2;
                    ic5Var.u = Math.round(((b - b2) * 2.0f) / (ic5Var.j(i5) + ic5Var.j(i4)));
                }
                ic5Var.q = ic5Var.p == i4 ? ic5Var.s : ic5Var.t;
            }
            ic5Var.m(ic5Var.w);
        }
        h();
    }

    public final void k(boolean z, float f) {
        j();
        this.c.m(f);
        h();
        if (z) {
            c();
        }
        this.a.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b.a;
        boolean z2 = ChatAttachAlertPhotoLayout.W1;
        chatAttachAlertPhotoLayout.X0();
        chatAttachAlertPhotoLayout.o();
    }
}
