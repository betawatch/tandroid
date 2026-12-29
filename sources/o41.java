// default package

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class o41 {
    public static o41 x;
    public int a;
    public int b;
    public c31 c;
    public sza d;
    public final t31 e;
    public final f31 f;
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
    public l31 q;
    public s31 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public o41(e eVar, FrameLayout frameLayout, t31 t31Var, int i) {
        this.i = new e31(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = t31Var;
        this.o = !(t31Var instanceof u31);
        this.f = new f31(this, t31Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, l31 l31Var) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, l31Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        o41 o41Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                o41Var = null;
                break;
            }
            View childAt = frameLayout.getChildAt(i);
            if (childAt instanceof t31) {
                o41Var = ((t31) childAt).bulletin;
                break;
            }
            i++;
        }
        if (o41Var != null) {
            o41Var.c(0L, mk7.g1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        o41 o41Var = x;
        if (o41Var != null) {
            o41Var.b();
        }
    }

    public static o41 f(FrameLayout frameLayout, t31 t31Var, int i) {
        return frameLayout == null ? new m31() : new o41(null, frameLayout, t31Var, i);
    }

    public static o41 g(e eVar, t31 t31Var, int i) {
        if (eVar == null) {
            return new m31();
        }
        if (eVar instanceof yv1) {
            np4 np4Var = t31.IN_OUT_OFFSET_Y;
            t31Var.e(-2, 1);
        } else if (eVar instanceof an3) {
            np4 np4Var2 = t31.IN_OUT_OFFSET_Y;
            t31Var.e(-1, 0);
        }
        return new o41(eVar, eVar.getBulletinLayoutContainer(), t31Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, null);
        }
    }

    public final void b() {
        c(0L, mk7.g1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        t31 t31Var = this.e;
        if (t31Var == null || !this.m) {
            return;
        }
        byte b = 0;
        this.m = false;
        if (x == this) {
            x = null;
        }
        WeakHashMap weakHashMap = cif.a;
        byte b2 = 1;
        if (t31Var.isLaidOut() || this.u) {
            t31Var.removeCallbacks(this.i);
            if (z) {
                t31Var.transitionRunningExit = true;
                t31Var.delegate = this.q;
                t31Var.invalidate();
                if (j >= 0 && !this.l) {
                    p31 p31Var = new p31();
                    p31Var.a = j;
                    this.r = p31Var;
                } else if (t31Var != null && this.r == null) {
                    this.r = t31Var.createTransition();
                }
                s31 s31Var = this.r;
                Objects.requireNonNull(t31Var);
                s31Var.I(t31Var, new d31(t31Var, b), new e31(this, b), new px(this, (byte) 2));
                return;
            }
        }
        l31 l31Var = this.q;
        if (l31Var != null && !t31Var.top) {
            l31Var.b(0.0f);
            this.q.c(this);
        }
        t31Var.onExitTransitionStart();
        t31Var.onExitTransitionEnd();
        t31Var.onHide();
        if (this.h != null) {
            nm.h3(new e31(this, b2));
        }
        t31Var.onDetach();
        Runnable runnable = this.w;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void i(boolean z) {
        t31 t31Var;
        boolean z2 = z && this.o;
        if (this.n == z2 || (t31Var = this.e) == null) {
            return;
        }
        this.n = z2;
        Runnable runnable = this.i;
        if (!z2) {
            t31Var.removeCallbacks(runnable);
            return;
        }
        int i = this.j;
        if (i >= 0) {
            t31Var.postDelayed(runnable, i);
        }
    }

    public o41 j() {
        k(false);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View$OnLayoutChangeListener, c31] */
    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (this.m || (frameLayout = this.h) == 0) {
            return;
        }
        this.m = true;
        t31 t31Var = this.e;
        t31Var.setTop(z);
        CharSequence accessibilityText = t31Var.getAccessibilityText();
        if (accessibilityText != null) {
            nm.k2(accessibilityText);
        }
        ViewParent parent = t31Var.getParent();
        f31 f31Var = this.f;
        if (parent != f31Var) {
            rfe.b("Layout has incorrect parent");
            return;
        }
        o41 o41Var = x;
        if (o41Var != null) {
            o41Var.b();
        }
        x = this;
        t31Var.onAttach(this);
        ?? r2 = new View.OnLayoutChangeListener() { // from class: c31
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                o41 o41Var2 = o41.this;
                l31 l31Var = o41Var2.q;
                if ((l31Var == null || l31Var.a()) && !z) {
                    l31 l31Var2 = o41Var2.q;
                    int e = l31Var2 != null ? l31Var2.e(o41Var2.a) : 0;
                    int i9 = o41Var2.p;
                    if (i9 != e) {
                        sza szaVar = o41Var2.d;
                        if (szaVar == null || !szaVar.f) {
                            sza szaVar2 = new sza(new pp4(i9));
                            tza tzaVar = new tza();
                            tzaVar.i = e;
                            tzaVar.b(900.0f);
                            tzaVar.a(1.0f);
                            szaVar2.m = tzaVar;
                            o41Var2.d = szaVar2;
                            byte b = 1;
                            szaVar2.b(new j30(o41Var2, b));
                            o41Var2.d.a(new yx0(o41Var2, b));
                        } else {
                            szaVar.m.i = e;
                        }
                        o41Var2.d.h();
                    }
                }
            }
        };
        this.c = r2;
        frameLayout.addOnLayoutChangeListener(r2);
        t31Var.addOnLayoutChangeListener(new g31(this, z));
        if (!this.u) {
            t31Var.addOnAttachStateChangeListener(new ge(this, (byte) 4));
        }
        frameLayout.addView(f31Var);
    }

    public final void l() {
        t31 t31Var = this.e;
        if (t31Var != null) {
            t31Var.updatePosition();
        }
    }

    public o41() {
        this.i = new e31(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
