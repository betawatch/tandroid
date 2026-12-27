// default package

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class p51 {
    public static p51 x;
    public int a;
    public int b;
    public c41 c;
    public a8b d;
    public final t41 e;
    public final f41 f;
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
    public l41 q;
    public s41 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public p51(e eVar, FrameLayout frameLayout, t41 t41Var, int i) {
        this.i = new e41(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = t41Var;
        this.o = !(t41Var instanceof u41);
        this.f = new f41(this, t41Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, l41 l41Var) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, l41Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        p51 p51Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                p51Var = null;
                break;
            }
            View childAt = frameLayout.getChildAt(i);
            if (childAt instanceof t41) {
                p51Var = ((t41) childAt).bulletin;
                break;
            }
            i++;
        }
        if (p51Var != null) {
            p51Var.c(0L, wp7.g1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        p51 p51Var = x;
        if (p51Var != null) {
            p51Var.b();
        }
    }

    public static p51 f(FrameLayout frameLayout, t41 t41Var, int i) {
        return frameLayout == null ? new m41() : new p51(null, frameLayout, t41Var, i);
    }

    public static p51 g(e eVar, t41 t41Var, int i) {
        if (eVar == null) {
            return new m41();
        }
        if (eVar instanceof qx1) {
            jt4 jt4Var = t41.IN_OUT_OFFSET_Y;
            t41Var.e(-2, 1);
        } else if (eVar instanceof yp3) {
            jt4 jt4Var2 = t41.IN_OUT_OFFSET_Y;
            t41Var.e(-1, 0);
        }
        return new p51(eVar, eVar.getBulletinLayoutContainer(), t41Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, null);
        }
    }

    public final void b() {
        c(0L, wp7.g1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        t41 t41Var = this.e;
        if (t41Var == null || !this.m) {
            return;
        }
        byte b = 0;
        this.m = false;
        if (x == this) {
            x = null;
        }
        WeakHashMap weakHashMap = dme.a;
        byte b2 = 1;
        if (t41Var.isLaidOut() || this.u) {
            t41Var.removeCallbacks(this.i);
            if (z) {
                t41Var.transitionRunningExit = true;
                t41Var.delegate = this.q;
                t41Var.invalidate();
                if (j >= 0 && !this.l) {
                    p41 p41Var = new p41();
                    p41Var.a = j;
                    this.r = p41Var;
                } else if (t41Var != null && this.r == null) {
                    this.r = t41Var.createTransition();
                }
                s41 s41Var = this.r;
                Objects.requireNonNull(t41Var);
                s41Var.m(t41Var, new d41(t41Var, b), new e41(this, b), new ey(this, (byte) 2));
                return;
            }
        }
        l41 l41Var = this.q;
        if (l41Var != null && !t41Var.top) {
            l41Var.b(0.0f);
            this.q.c(this);
        }
        t41Var.onExitTransitionStart();
        t41Var.onExitTransitionEnd();
        t41Var.onHide();
        if (this.h != null) {
            an.h3(new e41(this, b2));
        }
        t41Var.onDetach();
        Runnable runnable = this.w;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void i(boolean z) {
        t41 t41Var;
        boolean z2 = z && this.o;
        if (this.n == z2 || (t41Var = this.e) == null) {
            return;
        }
        this.n = z2;
        Runnable runnable = this.i;
        if (!z2) {
            t41Var.removeCallbacks(runnable);
            return;
        }
        int i = this.j;
        if (i >= 0) {
            t41Var.postDelayed(runnable, i);
        }
    }

    public p51 j() {
        k(false);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View$OnLayoutChangeListener, c41] */
    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (this.m || (frameLayout = this.h) == 0) {
            return;
        }
        this.m = true;
        t41 t41Var = this.e;
        t41Var.setTop(z);
        CharSequence accessibilityText = t41Var.getAccessibilityText();
        if (accessibilityText != null) {
            an.k2(accessibilityText);
        }
        ViewParent parent = t41Var.getParent();
        f41 f41Var = this.f;
        if (parent != f41Var) {
            ujd.b("Layout has incorrect parent");
            return;
        }
        p51 p51Var = x;
        if (p51Var != null) {
            p51Var.b();
        }
        x = this;
        t41Var.onAttach(this);
        ?? r2 = new View.OnLayoutChangeListener() { // from class: c41
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                p51 p51Var2 = p51.this;
                l41 l41Var = p51Var2.q;
                if ((l41Var == null || l41Var.a()) && !z) {
                    l41 l41Var2 = p51Var2.q;
                    int e = l41Var2 != null ? l41Var2.e(p51Var2.a) : 0;
                    int i9 = p51Var2.p;
                    if (i9 != e) {
                        a8b a8bVar = p51Var2.d;
                        if (a8bVar == null || !a8bVar.f) {
                            a8b a8bVar2 = new a8b(new lt4(i9));
                            b8b b8bVar = new b8b();
                            b8bVar.i = e;
                            b8bVar.b(900.0f);
                            b8bVar.a(1.0f);
                            a8bVar2.m = b8bVar;
                            p51Var2.d = a8bVar2;
                            byte b = 1;
                            a8bVar2.b(new y30(p51Var2, b));
                            p51Var2.d.a(new yy0(p51Var2, b));
                        } else {
                            a8bVar.m.i = e;
                        }
                        p51Var2.d.h();
                    }
                }
            }
        };
        this.c = r2;
        frameLayout.addOnLayoutChangeListener(r2);
        t41Var.addOnLayoutChangeListener(new g41(this, z));
        if (!this.u) {
            t41Var.addOnAttachStateChangeListener(new ke(this, (byte) 4));
        }
        frameLayout.addView(f41Var);
    }

    public final void l() {
        t41 t41Var = this.e;
        if (t41Var != null) {
            t41Var.updatePosition();
        }
    }

    public p51() {
        this.i = new e41(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
