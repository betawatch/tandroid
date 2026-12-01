// default package

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class h31 {
    public static h31 x;
    public int a;
    public int b;
    public u11 c;
    public tua d;
    public final l21 e;
    public final x11 f;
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
    public d21 q;
    public k21 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public h31(e eVar, FrameLayout frameLayout, l21 l21Var, int i) {
        this.i = new w11(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = l21Var;
        this.o = !(l21Var instanceof m21);
        this.f = new x11(this, l21Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, d21 d21Var) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, d21Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        h31 h31Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                h31Var = null;
                break;
            }
            View childAt = frameLayout.getChildAt(i);
            if (childAt instanceof l21) {
                h31Var = ((l21) childAt).bulletin;
                break;
            }
            i++;
        }
        if (h31Var != null) {
            h31Var.c(0L, fg7.e1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        h31 h31Var = x;
        if (h31Var != null) {
            h31Var.b();
        }
    }

    public static h31 f(FrameLayout frameLayout, l21 l21Var, int i) {
        return frameLayout == null ? new e21() : new h31(null, frameLayout, l21Var, i);
    }

    public static h31 g(e eVar, l21 l21Var, int i) {
        if (eVar == null) {
            return new e21();
        }
        if (eVar instanceof ov1) {
            um4 um4Var = l21.IN_OUT_OFFSET_Y;
            l21Var.e(-2, 1);
        } else if (eVar instanceof yk3) {
            um4 um4Var2 = l21.IN_OUT_OFFSET_Y;
            l21Var.e(-1, 0);
        }
        return new h31(eVar, eVar.getBulletinLayoutContainer(), l21Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(R.id.bulletin_delegate_tag, null);
        }
    }

    public final void b() {
        c(0L, fg7.e1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        l21 l21Var = this.e;
        if (l21Var == null || !this.m) {
            return;
        }
        byte b = 0;
        this.m = false;
        if (x == this) {
            x = null;
        }
        WeakHashMap weakHashMap = lmc.a;
        byte b2 = 1;
        if (l21Var.isLaidOut() || this.u) {
            l21Var.removeCallbacks(this.i);
            if (z) {
                l21Var.transitionRunningExit = true;
                l21Var.delegate = this.q;
                l21Var.invalidate();
                if (j >= 0 && !this.l) {
                    h21 h21Var = new h21();
                    h21Var.a = j;
                    this.r = h21Var;
                } else if (l21Var != null && this.r == null) {
                    this.r = l21Var.createTransition();
                }
                k21 k21Var = this.r;
                Objects.requireNonNull(l21Var);
                k21Var.v(l21Var, new v11(l21Var, b), new w11(this, b), new fw(this, (byte) 2));
                return;
            }
        }
        d21 d21Var = this.q;
        if (d21Var != null && !l21Var.top) {
            d21Var.b(0.0f);
            this.q.c(this);
        }
        l21Var.onExitTransitionStart();
        l21Var.onExitTransitionEnd();
        l21Var.onHide();
        if (this.h != null) {
            gl.d3(new w11(this, b2));
        }
        l21Var.onDetach();
        Runnable runnable = this.w;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void i(boolean z) {
        l21 l21Var;
        boolean z2 = z && this.o;
        if (this.n == z2 || (l21Var = this.e) == null) {
            return;
        }
        this.n = z2;
        Runnable runnable = this.i;
        if (!z2) {
            l21Var.removeCallbacks(runnable);
            return;
        }
        int i = this.j;
        if (i >= 0) {
            l21Var.postDelayed(runnable, i);
        }
    }

    public h31 j() {
        k(false);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View$OnLayoutChangeListener, u11] */
    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (this.m || (frameLayout = this.h) == 0) {
            return;
        }
        this.m = true;
        l21 l21Var = this.e;
        l21Var.setTop(z);
        CharSequence accessibilityText = l21Var.getAccessibilityText();
        if (accessibilityText != null) {
            gl.h2(accessibilityText);
        }
        ViewParent parent = l21Var.getParent();
        x11 x11Var = this.f;
        if (parent != x11Var) {
            qmb.g("Layout has incorrect parent");
            return;
        }
        h31 h31Var = x;
        if (h31Var != null) {
            h31Var.b();
        }
        x = this;
        l21Var.onAttach(this);
        ?? r2 = new View.OnLayoutChangeListener() { // from class: u11
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                h31 h31Var2 = h31.this;
                d21 d21Var = h31Var2.q;
                if ((d21Var == null || d21Var.a()) && !z) {
                    d21 d21Var2 = h31Var2.q;
                    int e = d21Var2 != null ? d21Var2.e(h31Var2.a) : 0;
                    int i9 = h31Var2.p;
                    if (i9 != e) {
                        tua tuaVar = h31Var2.d;
                        if (tuaVar == null || !tuaVar.f) {
                            tua tuaVar2 = new tua(new wm4(i9));
                            uua uuaVar = new uua();
                            uuaVar.i = e;
                            uuaVar.b(900.0f);
                            uuaVar.a(1.0f);
                            tuaVar2.m = uuaVar;
                            h31Var2.d = tuaVar2;
                            byte b = 1;
                            tuaVar2.b(new s10(h31Var2, b));
                            h31Var2.d.a(new tw0(h31Var2, b));
                        } else {
                            tuaVar.m.i = e;
                        }
                        h31Var2.d.h();
                    }
                }
            }
        };
        this.c = r2;
        frameLayout.addOnLayoutChangeListener(r2);
        l21Var.addOnLayoutChangeListener(new y11(this, z));
        if (!this.u) {
            l21Var.addOnAttachStateChangeListener(new wc(this, (byte) 4));
        }
        frameLayout.addView(x11Var);
    }

    public final void l() {
        l21 l21Var = this.e;
        if (l21Var != null) {
            l21Var.updatePosition();
        }
    }

    public h31() {
        this.i = new w11(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
