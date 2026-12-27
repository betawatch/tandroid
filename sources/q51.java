// default package

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class q51 {
    public static q51 x;
    public int a;
    public int b;
    public d41 c;
    public z8b d;
    public final u41 e;
    public final g41 f;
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
    public m41 q;
    public t41 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public q51(e eVar, FrameLayout frameLayout, u41 u41Var, int i) {
        this.i = new f41(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = u41Var;
        this.o = !(u41Var instanceof v41);
        this.f = new g41(this, u41Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, m41 m41Var) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, m41Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        q51 q51Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                q51Var = null;
                break;
            }
            View childAt = frameLayout.getChildAt(i);
            if (childAt instanceof u41) {
                q51Var = ((u41) childAt).bulletin;
                break;
            }
            i++;
        }
        if (q51Var != null) {
            q51Var.c(0L, kq7.g1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        q51 q51Var = x;
        if (q51Var != null) {
            q51Var.b();
        }
    }

    public static q51 f(FrameLayout frameLayout, u41 u41Var, int i) {
        return frameLayout == null ? new n41() : new q51(null, frameLayout, u41Var, i);
    }

    public static q51 g(e eVar, u41 u41Var, int i) {
        if (eVar == null) {
            return new n41();
        }
        if (eVar instanceof rx1) {
            kt4 kt4Var = u41.IN_OUT_OFFSET_Y;
            u41Var.e(-2, 1);
        } else if (eVar instanceof zp3) {
            kt4 kt4Var2 = u41.IN_OUT_OFFSET_Y;
            u41Var.e(-1, 0);
        }
        return new q51(eVar, eVar.getBulletinLayoutContainer(), u41Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, null);
        }
    }

    public final void b() {
        c(0L, kq7.g1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        u41 u41Var = this.e;
        if (u41Var == null || !this.m) {
            return;
        }
        byte b = 0;
        this.m = false;
        if (x == this) {
            x = null;
        }
        WeakHashMap weakHashMap = sne.a;
        byte b2 = 1;
        if (u41Var.isLaidOut() || this.u) {
            u41Var.removeCallbacks(this.i);
            if (z) {
                u41Var.transitionRunningExit = true;
                u41Var.delegate = this.q;
                u41Var.invalidate();
                if (j >= 0 && !this.l) {
                    q41 q41Var = new q41();
                    q41Var.a = j;
                    this.r = q41Var;
                } else if (u41Var != null && this.r == null) {
                    this.r = u41Var.createTransition();
                }
                t41 t41Var = this.r;
                Objects.requireNonNull(u41Var);
                t41Var.m(u41Var, new e41(u41Var, b), new f41(this, b), new ey(this, (byte) 2));
                return;
            }
        }
        m41 m41Var = this.q;
        if (m41Var != null && !u41Var.top) {
            m41Var.b(0.0f);
            this.q.c(this);
        }
        u41Var.onExitTransitionStart();
        u41Var.onExitTransitionEnd();
        u41Var.onHide();
        if (this.h != null) {
            an.h3(new f41(this, b2));
        }
        u41Var.onDetach();
        Runnable runnable = this.w;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void i(boolean z) {
        u41 u41Var;
        boolean z2 = z && this.o;
        if (this.n == z2 || (u41Var = this.e) == null) {
            return;
        }
        this.n = z2;
        Runnable runnable = this.i;
        if (!z2) {
            u41Var.removeCallbacks(runnable);
            return;
        }
        int i = this.j;
        if (i >= 0) {
            u41Var.postDelayed(runnable, i);
        }
    }

    public q51 j() {
        k(false);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View$OnLayoutChangeListener, d41] */
    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (this.m || (frameLayout = this.h) == 0) {
            return;
        }
        this.m = true;
        u41 u41Var = this.e;
        u41Var.setTop(z);
        CharSequence accessibilityText = u41Var.getAccessibilityText();
        if (accessibilityText != null) {
            an.k2(accessibilityText);
        }
        ViewParent parent = u41Var.getParent();
        g41 g41Var = this.f;
        if (parent != g41Var) {
            dld.b("Layout has incorrect parent");
            return;
        }
        q51 q51Var = x;
        if (q51Var != null) {
            q51Var.b();
        }
        x = this;
        u41Var.onAttach(this);
        ?? r2 = new View.OnLayoutChangeListener() { // from class: d41
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                q51 q51Var2 = q51.this;
                m41 m41Var = q51Var2.q;
                if ((m41Var == null || m41Var.a()) && !z) {
                    m41 m41Var2 = q51Var2.q;
                    int e = m41Var2 != null ? m41Var2.e(q51Var2.a) : 0;
                    int i9 = q51Var2.p;
                    if (i9 != e) {
                        z8b z8bVar = q51Var2.d;
                        if (z8bVar == null || !z8bVar.f) {
                            z8b z8bVar2 = new z8b(new mt4(i9));
                            a9b a9bVar = new a9b();
                            a9bVar.i = e;
                            a9bVar.b(900.0f);
                            a9bVar.a(1.0f);
                            z8bVar2.m = a9bVar;
                            q51Var2.d = z8bVar2;
                            byte b = 1;
                            z8bVar2.b(new y30(q51Var2, b));
                            q51Var2.d.a(new yy0(q51Var2, b));
                        } else {
                            z8bVar.m.i = e;
                        }
                        q51Var2.d.h();
                    }
                }
            }
        };
        this.c = r2;
        frameLayout.addOnLayoutChangeListener(r2);
        u41Var.addOnLayoutChangeListener(new h41(this, z));
        if (!this.u) {
            u41Var.addOnAttachStateChangeListener(new ke(this, (byte) 4));
        }
        frameLayout.addView(g41Var);
    }

    public final void l() {
        u41 u41Var = this.e;
        if (u41Var != null) {
            u41Var.updatePosition();
        }
    }

    public q51() {
        this.i = new f41(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
