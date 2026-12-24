// default package

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class b41 {
    public static b41 x;
    public int a;
    public int b;
    public o21 c;
    public l1b d;
    public final f31 e;
    public final r21 f;
    public final e g;
    public final FrameLayout h;
    public final Runnable i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public x21 q;
    public e31 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public b41(e eVar, FrameLayout frameLayout, f31 f31Var, int i) {
        this.i = new q21(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = f31Var;
        this.o = !(f31Var instanceof g31);
        this.f = new r21(this, f31Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, x21 x21Var) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, x21Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        b41 b41Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                b41Var = null;
                break;
            }
            View childAt = frameLayout.getChildAt(i);
            if (childAt instanceof f31) {
                b41Var = ((f31) childAt).bulletin;
                break;
            }
            i++;
        }
        if (b41Var != null) {
            b41Var.c(0L, pk7.e1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        b41 b41Var = x;
        if (b41Var != null) {
            b41Var.b();
        }
    }

    public static b41 f(FrameLayout frameLayout, f31 f31Var, int i) {
        return frameLayout == null ? new y21() : new b41(null, frameLayout, f31Var, i);
    }

    public static b41 g(e eVar, f31 f31Var, int i) {
        if (eVar == null) {
            return new y21();
        }
        if (eVar instanceof zv1) {
            ro4 ro4Var = f31.IN_OUT_OFFSET_Y;
            f31Var.e(-2, 1);
        } else if (eVar instanceof om3) {
            ro4 ro4Var2 = f31.IN_OUT_OFFSET_Y;
            f31Var.e(-1, 0);
        }
        return new b41(eVar, eVar.getBulletinLayoutContainer(), f31Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, null);
        }
    }

    public final void b() {
        c(0L, pk7.e1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        f31 f31Var = this.e;
        if (f31Var == null || !this.m) {
            return;
        }
        byte b = 0;
        this.m = false;
        if (x == this) {
            x = null;
        }
        WeakHashMap weakHashMap = cvc.a;
        byte b2 = 1;
        if (f31Var.isLaidOut() || this.u) {
            f31Var.removeCallbacks(this.i);
            if (z) {
                f31Var.transitionRunningExit = true;
                f31Var.delegate = this.q;
                f31Var.invalidate();
                if (j >= 0 && !this.l) {
                    b31 b31Var = new b31();
                    b31Var.a = j;
                    this.r = b31Var;
                } else if (f31Var != null && this.r == null) {
                    this.r = f31Var.createTransition();
                }
                e31 e31Var = this.r;
                Objects.requireNonNull(f31Var);
                e31Var.m(f31Var, new p21(f31Var, b), new q21(this, b), new dx(this, (byte) 2));
                return;
            }
        }
        x21 x21Var = this.q;
        if (x21Var != null && !f31Var.top) {
            x21Var.b(0.0f);
            this.q.c(this);
        }
        f31Var.onExitTransitionStart();
        f31Var.onExitTransitionEnd();
        f31Var.onHide();
        if (this.h != null) {
            bm.g3(new q21(this, b2));
        }
        f31Var.onDetach();
        Runnable runnable = this.w;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void i(boolean z) {
        f31 f31Var;
        boolean z2 = z && this.o;
        if (this.n == z2 || (f31Var = this.e) == null) {
            return;
        }
        this.n = z2;
        Runnable runnable = this.i;
        if (!z2) {
            f31Var.removeCallbacks(runnable);
            return;
        }
        int i = this.j;
        if (i >= 0) {
            f31Var.postDelayed(runnable, i);
        }
    }

    public b41 j() {
        k(false);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View$OnLayoutChangeListener, o21] */
    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (this.m || (frameLayout = this.h) == 0) {
            return;
        }
        this.m = true;
        f31 f31Var = this.e;
        f31Var.setTop(z);
        CharSequence accessibilityText = f31Var.getAccessibilityText();
        if (accessibilityText != null) {
            bm.k2(accessibilityText);
        }
        ViewParent parent = f31Var.getParent();
        r21 r21Var = this.f;
        if (parent != r21Var) {
            cub.b("Layout has incorrect parent");
            return;
        }
        b41 b41Var = x;
        if (b41Var != null) {
            b41Var.b();
        }
        x = this;
        f31Var.onAttach(this);
        ?? r2 = new View.OnLayoutChangeListener() { // from class: o21
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                b41 b41Var2 = b41.this;
                x21 x21Var = b41Var2.q;
                if ((x21Var == null || x21Var.a()) && !z) {
                    x21 x21Var2 = b41Var2.q;
                    int e = x21Var2 != null ? x21Var2.e(b41Var2.a) : 0;
                    int i9 = b41Var2.p;
                    if (i9 != e) {
                        l1b l1bVar = b41Var2.d;
                        if (l1bVar == null || !l1bVar.f) {
                            l1b l1bVar2 = new l1b(new to4(i9));
                            m1b m1bVar = new m1b();
                            m1bVar.i = e;
                            m1bVar.b(900.0f);
                            m1bVar.a(1.0f);
                            l1bVar2.m = m1bVar;
                            b41Var2.d = l1bVar2;
                            byte b = 1;
                            l1bVar2.b(new p20(b41Var2, b));
                            b41Var2.d.a(new mx0(b41Var2, b));
                        } else {
                            l1bVar.m.i = e;
                        }
                        b41Var2.d.h();
                    }
                }
            }
        };
        this.c = r2;
        frameLayout.addOnLayoutChangeListener(r2);
        f31Var.addOnLayoutChangeListener(new s21(this, z));
        if (!this.u) {
            f31Var.addOnAttachStateChangeListener(new id(this, (byte) 4));
        }
        frameLayout.addView(r21Var);
    }

    public final void l() {
        f31 f31Var = this.e;
        if (f31Var != null) {
            f31Var.updatePosition();
        }
    }

    public b41() {
        this.i = new q21(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
