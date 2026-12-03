// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class mwa extends m67 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public v67 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final c67 c;
    public final z57 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final u67 n;
    public n67 w;
    public View x;
    public View y;
    public final gq r = new gq(this, 6);
    public final ed s = new ed(this, 20);
    public int J = 0;

    public mwa(Context context, c67 c67Var, View view, int i, boolean z) {
        this.b = context;
        this.c = c67Var;
        this.e = z;
        this.d = new z57(c67Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.x = view;
        this.n = new u67(context, null, i);
        c67Var.b(this, context);
    }

    @Override // eqa
    public final boolean a() {
        return !this.G && this.n.P.isShowing();
    }

    @Override // w67
    public final boolean b(vjb vjbVar) {
        boolean z;
        if (vjbVar.hasVisibleItems()) {
            p67 p67Var = new p67(this.b, vjbVar, this.y, this.e, this.h, 0);
            v67 v67Var = this.E;
            p67Var.h = v67Var;
            m67 m67Var = p67Var.i;
            if (m67Var != null) {
                m67Var.g(v67Var);
            }
            int size = vjbVar.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = vjbVar.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            p67Var.g = z;
            m67 m67Var2 = p67Var.i;
            if (m67Var2 != null) {
                m67Var2.o(z);
            }
            p67Var.j = this.w;
            this.w = null;
            this.c.c(false);
            u67 u67Var = this.n;
            int i2 = u67Var.f;
            int n = u67Var.n();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = jnc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!p67Var.b()) {
                if (p67Var.e != null) {
                    p67Var.d(i2, n, true, true);
                }
            }
            v67 v67Var2 = this.E;
            if (v67Var2 != null) {
                v67Var2.C(vjbVar);
            }
            return true;
        }
        return false;
    }

    @Override // w67
    public final boolean c() {
        return false;
    }

    @Override // eqa
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override // eqa
    public final wt3 e() {
        return this.n.c;
    }

    @Override // w67
    public final void f(c67 c67Var, boolean z) {
        if (c67Var == this.c) {
            dismiss();
            v67 v67Var = this.E;
            if (v67Var != null) {
                v67Var.f(c67Var, z);
            }
        }
    }

    @Override // w67
    public final void g(v67 v67Var) {
        this.E = v67Var;
    }

    @Override // eqa
    public final void h() {
        View view;
        if (a()) {
            return;
        }
        if (this.G || (view = this.x) == null) {
            jnb.g("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.y = view;
        u67 u67Var = this.n;
        zp zpVar = u67Var.P;
        zp zpVar2 = u67Var.P;
        zpVar.setOnDismissListener(this);
        u67Var.G = this;
        u67Var.O = true;
        zpVar2.setFocusable(true);
        View view2 = this.y;
        boolean z = this.F == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.F = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.r);
        }
        view2.addOnAttachStateChangeListener(this.s);
        u67Var.F = view2;
        u67Var.x = this.J;
        boolean z2 = this.H;
        Context context = this.b;
        z57 z57Var = this.d;
        if (!z2) {
            this.I = m67.m(z57Var, context, this.f);
            this.H = true;
        }
        u67Var.r(this.I);
        zpVar2.setInputMethodMode(2);
        Rect rect = this.a;
        u67Var.N = rect != null ? new Rect(rect) : null;
        u67Var.h();
        wt3 wt3Var = u67Var.c;
        wt3Var.setOnKeyListener(this);
        if (this.K) {
            c67 c67Var = this.c;
            if (c67Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) wt3Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(c67Var.m);
                }
                frameLayout.setEnabled(false);
                wt3Var.addHeaderView(frameLayout, null, false);
            }
        }
        u67Var.p(z57Var);
        u67Var.h();
    }

    @Override // w67
    public final void j() {
        this.H = false;
        z57 z57Var = this.d;
        if (z57Var != null) {
            z57Var.notifyDataSetChanged();
        }
    }

    @Override // m67
    public final void n(View view) {
        this.x = view;
    }

    @Override // m67
    public final void o(boolean z) {
        this.d.c = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.G = true;
        this.c.c(true);
        ViewTreeObserver viewTreeObserver = this.F;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.F = this.y.getViewTreeObserver();
            }
            this.F.removeGlobalOnLayoutListener(this.r);
            this.F = null;
        }
        this.y.removeOnAttachStateChangeListener(this.s);
        n67 n67Var = this.w;
        if (n67Var != null) {
            n67Var.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // m67
    public final void p(int i) {
        this.J = i;
    }

    @Override // m67
    public final void q(int i) {
        this.n.f = i;
    }

    @Override // m67
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.w = (n67) onDismissListener;
    }

    @Override // m67
    public final void s(boolean z) {
        this.K = z;
    }

    @Override // m67
    public final void t(int i) {
        this.n.k(i);
    }
}
