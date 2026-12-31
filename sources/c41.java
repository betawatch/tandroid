// default package

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class c41 {
    public static c41 x;
    public int a;
    public int b;
    public q21 c;
    public ata d;
    public final h31 e;
    public final t21 f;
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
    public z21 q;
    public g31 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public c41(e eVar, FrameLayout frameLayout, h31 h31Var, int i) {
        this.i = new s21(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = h31Var;
        this.o = !(h31Var instanceof i31);
        this.f = new t21(this, h31Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, z21 z21Var) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, z21Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        c41 c41Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                c41Var = null;
                break;
            }
            View childAt = frameLayout.getChildAt(i);
            if (childAt instanceof h31) {
                c41Var = ((h31) childAt).bulletin;
                break;
            }
            i++;
        }
        if (c41Var != null) {
            c41Var.c(0L, gg7.g1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        c41 c41Var = x;
        if (c41Var != null) {
            c41Var.b();
        }
    }

    public static c41 f(FrameLayout frameLayout, h31 h31Var, int i) {
        return frameLayout == null ? new a31() : new c41(null, frameLayout, h31Var, i);
    }

    public static c41 g(e eVar, h31 h31Var, int i) {
        if (eVar == null) {
            return new a31();
        }
        if (eVar instanceof wu1) {
            bn4 bn4Var = h31.IN_OUT_OFFSET_Y;
            h31Var.e(-2, 1);
        } else if (eVar instanceof jl3) {
            bn4 bn4Var2 = h31.IN_OUT_OFFSET_Y;
            h31Var.e(-1, 0);
        }
        return new c41(eVar, eVar.getBulletinLayoutContainer(), h31Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, null);
        }
    }

    public final void b() {
        c(0L, gg7.g1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        h31 h31Var = this.e;
        if (h31Var == null || !this.m) {
            return;
        }
        byte b = 0;
        this.m = false;
        if (x == this) {
            x = null;
        }
        WeakHashMap weakHashMap = fqf.a;
        byte b2 = 1;
        if (h31Var.isLaidOut() || this.u) {
            h31Var.removeCallbacks(this.i);
            if (z) {
                h31Var.transitionRunningExit = true;
                h31Var.delegate = this.q;
                h31Var.invalidate();
                if (j >= 0 && !this.l) {
                    d31 d31Var = new d31();
                    d31Var.a = j;
                    this.r = d31Var;
                } else if (h31Var != null && this.r == null) {
                    this.r = h31Var.createTransition();
                }
                g31 g31Var = this.r;
                Objects.requireNonNull(h31Var);
                g31Var.l0(h31Var, new r21(h31Var, b), new s21(this, b), new lx(this, (byte) 2));
                return;
            }
        }
        z21 z21Var = this.q;
        if (z21Var != null && !h31Var.top) {
            z21Var.b(0.0f);
            this.q.c(this);
        }
        h31Var.onExitTransitionStart();
        h31Var.onExitTransitionEnd();
        h31Var.onHide();
        if (this.h != null) {
            pm.h3(new s21(this, b2));
        }
        h31Var.onDetach();
        Runnable runnable = this.w;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void i(boolean z) {
        h31 h31Var;
        boolean z2 = z && this.o;
        if (this.n == z2 || (h31Var = this.e) == null) {
            return;
        }
        this.n = z2;
        Runnable runnable = this.i;
        if (!z2) {
            h31Var.removeCallbacks(runnable);
            return;
        }
        int i = this.j;
        if (i >= 0) {
            h31Var.postDelayed(runnable, i);
        }
    }

    public c41 j() {
        k(false);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View$OnLayoutChangeListener, q21] */
    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (this.m || (frameLayout = this.h) == 0) {
            return;
        }
        this.m = true;
        h31 h31Var = this.e;
        h31Var.setTop(z);
        CharSequence accessibilityText = h31Var.getAccessibilityText();
        if (accessibilityText != null) {
            pm.k2(accessibilityText);
        }
        ViewParent parent = h31Var.getParent();
        t21 t21Var = this.f;
        if (parent != t21Var) {
            une.b("Layout has incorrect parent");
            return;
        }
        c41 c41Var = x;
        if (c41Var != null) {
            c41Var.b();
        }
        x = this;
        h31Var.onAttach(this);
        ?? r2 = new View.OnLayoutChangeListener() { // from class: q21
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                c41 c41Var2 = c41.this;
                z21 z21Var = c41Var2.q;
                if ((z21Var == null || z21Var.a()) && !z) {
                    z21 z21Var2 = c41Var2.q;
                    int e = z21Var2 != null ? z21Var2.e(c41Var2.a) : 0;
                    int i9 = c41Var2.p;
                    if (i9 != e) {
                        ata ataVar = c41Var2.d;
                        if (ataVar == null || !ataVar.f) {
                            ata ataVar2 = new ata(new dn4(i9));
                            bta btaVar = new bta();
                            btaVar.i = e;
                            btaVar.b(900.0f);
                            btaVar.a(1.0f);
                            ataVar2.m = btaVar;
                            c41Var2.d = ataVar2;
                            byte b = 1;
                            ataVar2.b(new e30(c41Var2, b));
                            c41Var2.d.a(new nx0(c41Var2, b));
                        } else {
                            ataVar.m.i = e;
                        }
                        c41Var2.d.h();
                    }
                }
            }
        };
        this.c = r2;
        frameLayout.addOnLayoutChangeListener(r2);
        h31Var.addOnLayoutChangeListener(new u21(this, z));
        if (!this.u) {
            h31Var.addOnAttachStateChangeListener(new ie(this, (byte) 4));
        }
        frameLayout.addView(t21Var);
    }

    public final void l() {
        h31 h31Var = this.e;
        if (h31Var != null) {
            h31Var.updatePosition();
        }
    }

    public c41() {
        this.i = new s21(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
