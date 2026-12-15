// default package

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ic5 {
    public final x20 a;
    public final ekd b;
    public final jc5 d;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public lg9 n;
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
    public final hc5 v = new hc5(this, (byte) 0);
    public final ra5 w = new ra5(this, 2);
    public final kc5 c = new kc5();

    public ic5(x20 x20Var, ekd ekdVar) {
        this.a = x20Var;
        this.b = ekdVar;
        this.d = new jc5(x20Var, this);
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
        kc5 kc5Var = this.c;
        float f = kc5Var.z;
        int i = kc5Var.r;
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
        if (kc5Var.f(height, iArr)) {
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
        kc5 kc5Var = this.c;
        k(false, kc5Var.a[i]);
        this.e = (byte) 3;
        this.g = this.j;
        int i2 = kc5Var.c(0) == this.j ? 0 : 1;
        float a = kc5Var.a(i2);
        x20 x20Var = this.a;
        float height = x20Var.getHeight();
        int[] iArr = this.m;
        if (kc5Var.f(height, iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            kc5Var.k(i2, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, TLObject.FLAG_31);
        }
        x20Var.invalidate();
    }

    public final void e() {
        byte b = this.e;
        if (b == 1) {
            jc5 jc5Var = this.d;
            if (jc5Var.e == 2) {
                jc5Var.e = (byte) 3;
                jc5Var.g = -1;
                jc5Var.f = -1;
            }
            kc5 kc5Var = this.c;
            this.j = kc5Var.h(kc5Var.w);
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
        kc5 kc5Var = this.c;
        int[] iArr = this.m;
        if (!kc5Var.f(height, iArr)) {
            a(kc5.g(kc5Var.a(0), kc5Var.a(1), kc5Var.z), 0.0f, this.g, TLObject.FLAG_31);
            return;
        }
        int i = (iArr[0] + iArr[1]) / 2;
        int i2 = kc5Var.z > 0.0f ? 1 : 0;
        float[] fArr = this.l;
        kc5Var.k(i2, i, fArr);
        a(kc5Var.a(i2), fArr[1], this.g, i);
    }

    /* JADX WARN: Type inference failed for: r6v16, types: [boolean] */
    public final void h() {
        if (this.o) {
            return;
        }
        kc5 kc5Var = this.c;
        int i = kc5Var.r;
        int i2 = TLObject.FLAG_31;
        if (i >= 0) {
            int i3 = kc5Var.z < 0.5f ? 0 : 1;
            int c = kc5Var.c(i3);
            int i4 = kc5Var.i(c, (Math.max(0, (int) Math.floor((kc5Var.o - kc5Var.a(i3)) / kc5Var.y)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((kc5Var.n - kc5Var.A) / kc5Var.y)) - (i3 == 0 ? kc5Var.v : 0))));
            if (kc5Var.f) {
                if (i4 == 0) {
                    i2 = -1;
                } else {
                    i4--;
                }
            }
            ?? r6 = kc5Var.g;
            if (i4 < r6) {
                i2 = (-3) - i4;
            } else {
                int i5 = i4 - (r6 == true ? 1 : 0);
                if (i5 >= 0 && i5 < kc5Var.h) {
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
                kx4 kx4Var = ((ChatAttachAlertPhotoLayout) this.b.a).r1;
                if (kx4Var != null) {
                    Object[] objArr = kx4Var.e;
                    if (i6 < objArr.length) {
                        obj = objArr[i6];
                    }
                }
            }
        }
        this.t = obj;
        int i7 = this.s;
        for (int i8 = 0; i8 <= 1; i8++) {
            int c2 = kc5Var.c(i8);
            int l = kc5Var.r < 0 ? -1 : kc5Var.l(c2, i7);
            this.u[i8] = l < 0 ? -1 : l / c2;
        }
    }

    public final void i() {
        lg9 lg9Var = this.n;
        if (lg9Var != null) {
            lg9Var.a.unregisterObserver(this.v);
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
        kc5 kc5Var = this.c;
        boolean z = kc5Var.f;
        boolean z2 = kc5Var.g;
        int i = kc5Var.i;
        ekd ekdVar = this.b;
        ekdVar.H2(kc5Var);
        if (kc5Var.h <= 0 || kc5Var.f != z || kc5Var.g != z2 || kc5Var.i != i) {
            this.q = true;
            return;
        }
        int i2 = this.s;
        if (i2 >= 0) {
            Object obj = this.t;
            if (obj != null) {
                if (obj instanceof nx4) {
                    kx4 kx4Var = ((ChatAttachAlertPhotoLayout) ekdVar.a).r1;
                    if (kx4Var != null) {
                        nx4 nx4Var = (nx4) obj;
                        nx4[] nx4VarArr = kx4Var.e;
                        for (int i3 = 0; i3 < nx4VarArr.length; i3++) {
                            nx4 nx4Var2 = nx4VarArr[i3];
                            if (nx4Var2 == nx4Var || nx4Var2.d(nx4Var)) {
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
                i2 = Math.min(this.s, kc5Var.h - 1);
            }
        }
        int i4 = kc5Var.r;
        if (i4 >= 0) {
            int i5 = i4 + 1;
            if (!kc5Var.k) {
                int[] iArr = this.u;
                int l = (iArr[0] < 0 || iArr[1] < 0) ? -1 : kc5Var.l(i4, i2);
                if (l >= 0) {
                    int i6 = (l / i4) - iArr[0];
                    int l2 = (kc5Var.l(i5, i2) / i5) - iArr[1];
                    kc5Var.s -= kc5Var.j(i4) * i6;
                    kc5Var.t -= kc5Var.j(i5) * l2;
                    kc5Var.u -= i6 - l2;
                }
                float b = kc5Var.b(kc5Var.s, i4);
                float b2 = kc5Var.b(kc5Var.t, i5);
                if (b != kc5Var.s || b2 != kc5Var.t) {
                    kc5Var.s = b;
                    kc5Var.t = b2;
                    kc5Var.u = Math.round(((b - b2) * 2.0f) / (kc5Var.j(i5) + kc5Var.j(i4)));
                }
                kc5Var.q = kc5Var.p == i4 ? kc5Var.s : kc5Var.t;
            }
            kc5Var.m(kc5Var.w);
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
