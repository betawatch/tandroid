// default package

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public class t31 {
    public static t31 x;
    public int a;
    public int b;
    public g21 c;
    public nva d;
    public final x21 e;
    public final j21 f;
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
    public p21 q;
    public w21 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public t31(e eVar, FrameLayout frameLayout, x21 x21Var, int i) {
        this.i = new i21(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = x21Var;
        this.o = !(x21Var instanceof y21);
        this.f = new j21(this, x21Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, p21 p21Var) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, p21Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        t31 t31Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                t31Var = null;
                break;
            }
            View childAt = frameLayout.getChildAt(i);
            if (childAt instanceof x21) {
                t31Var = ((x21) childAt).bulletin;
                break;
            }
            i++;
        }
        if (t31Var != null) {
            t31Var.c(0L, zg7.e1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        t31 t31Var = x;
        if (t31Var != null) {
            t31Var.b();
        }
    }

    public static t31 f(FrameLayout frameLayout, x21 x21Var, int i) {
        return frameLayout == null ? new q21() : new t31(null, frameLayout, x21Var, i);
    }

    public static t31 g(e eVar, x21 x21Var, int i) {
        if (eVar == null) {
            return new q21();
        }
        if (eVar instanceof bw1) {
            nn4 nn4Var = x21.IN_OUT_OFFSET_Y;
            x21Var.e(-2, 1);
        } else if (eVar instanceof rl3) {
            nn4 nn4Var2 = x21.IN_OUT_OFFSET_Y;
            x21Var.e(-1, 0);
        }
        return new t31(eVar, eVar.getBulletinLayoutContainer(), x21Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, null);
        }
    }

    public final void b() {
        c(0L, zg7.e1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        x21 x21Var = this.e;
        if (x21Var == null || !this.m) {
            return;
        }
        byte b = 0;
        this.m = false;
        if (x == this) {
            x = null;
        }
        WeakHashMap weakHashMap = knc.a;
        byte b2 = 1;
        if (x21Var.isLaidOut() || this.u) {
            x21Var.removeCallbacks(this.i);
            if (z) {
                x21Var.transitionRunningExit = true;
                x21Var.delegate = this.q;
                x21Var.invalidate();
                if (j >= 0 && !this.l) {
                    t21 t21Var = new t21();
                    t21Var.a = j;
                    this.r = t21Var;
                } else if (x21Var != null && this.r == null) {
                    this.r = x21Var.createTransition();
                }
                w21 w21Var = this.r;
                Objects.requireNonNull(x21Var);
                w21Var.q(x21Var, new h21(x21Var, b), new i21(this, b), new sw(this, (byte) 2));
                return;
            }
        }
        p21 p21Var = this.q;
        if (p21Var != null && !x21Var.top) {
            p21Var.b(0.0f);
            this.q.c(this);
        }
        x21Var.onExitTransitionStart();
        x21Var.onExitTransitionEnd();
        x21Var.onHide();
        if (this.h != null) {
            ol.d3(new i21(this, b2));
        }
        x21Var.onDetach();
        Runnable runnable = this.w;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void i(boolean z) {
        x21 x21Var;
        boolean z2 = z && this.o;
        if (this.n == z2 || (x21Var = this.e) == null) {
            return;
        }
        this.n = z2;
        Runnable runnable = this.i;
        if (!z2) {
            x21Var.removeCallbacks(runnable);
            return;
        }
        int i = this.j;
        if (i >= 0) {
            x21Var.postDelayed(runnable, i);
        }
    }

    public t31 j() {
        k(false);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View$OnLayoutChangeListener, g21] */
    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (this.m || (frameLayout = this.h) == 0) {
            return;
        }
        this.m = true;
        x21 x21Var = this.e;
        x21Var.setTop(z);
        CharSequence accessibilityText = x21Var.getAccessibilityText();
        if (accessibilityText != null) {
            ol.h2(accessibilityText);
        }
        ViewParent parent = x21Var.getParent();
        j21 j21Var = this.f;
        if (parent != j21Var) {
            knb.g("Layout has incorrect parent");
            return;
        }
        t31 t31Var = x;
        if (t31Var != null) {
            t31Var.b();
        }
        x = this;
        x21Var.onAttach(this);
        ?? r2 = new View.OnLayoutChangeListener() { // from class: g21
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                t31 t31Var2 = t31.this;
                p21 p21Var = t31Var2.q;
                if ((p21Var == null || p21Var.a()) && !z) {
                    p21 p21Var2 = t31Var2.q;
                    int e = p21Var2 != null ? p21Var2.e(t31Var2.a) : 0;
                    int i9 = t31Var2.p;
                    if (i9 != e) {
                        nva nvaVar = t31Var2.d;
                        if (nvaVar == null || !nvaVar.f) {
                            nva nvaVar2 = new nva(new pn4(i9));
                            ova ovaVar = new ova();
                            ovaVar.i = e;
                            ovaVar.b(900.0f);
                            ovaVar.a(1.0f);
                            nvaVar2.m = ovaVar;
                            t31Var2.d = nvaVar2;
                            byte b = 1;
                            nvaVar2.b(new f20(t31Var2, b));
                            t31Var2.d.a(new fx0(t31Var2, b));
                        } else {
                            nvaVar.m.i = e;
                        }
                        t31Var2.d.h();
                    }
                }
            }
        };
        this.c = r2;
        frameLayout.addOnLayoutChangeListener(r2);
        x21Var.addOnLayoutChangeListener(new k21(this, z));
        if (!this.u) {
            x21Var.addOnAttachStateChangeListener(new ed(this, (byte) 4));
        }
        frameLayout.addView(j21Var);
    }

    public final void l() {
        x21 x21Var = this.e;
        if (x21Var != null) {
            x21Var.updatePosition();
        }
    }

    public t31() {
        this.i = new i21(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
