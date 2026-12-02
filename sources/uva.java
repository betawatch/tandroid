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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class uva extends t57 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public c67 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final j57 c;
    public final g57 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final b67 n;
    public u57 w;
    public View x;
    public View y;
    public final tp r = new tp(this, 6);
    public final wc s = new wc(this, 20);
    public int J = 0;

    public uva(Context context, j57 j57Var, View view, int i, boolean z) {
        this.b = context;
        this.c = j57Var;
        this.e = z;
        this.d = new g57(j57Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.x = view;
        this.n = new b67(context, null, i);
        j57Var.b(this, context);
    }

    @Override // ppa
    public final boolean a() {
        return !this.G && this.n.P.isShowing();
    }

    @Override // d67
    public final boolean b(djb djbVar) {
        boolean z;
        if (djbVar.hasVisibleItems()) {
            w57 w57Var = new w57(this.b, djbVar, this.y, this.e, this.h, 0);
            c67 c67Var = this.E;
            w57Var.h = c67Var;
            t57 t57Var = w57Var.i;
            if (t57Var != null) {
                t57Var.g(c67Var);
            }
            int size = djbVar.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = djbVar.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            w57Var.g = z;
            t57 t57Var2 = w57Var.i;
            if (t57Var2 != null) {
                t57Var2.o(z);
            }
            w57Var.j = this.w;
            this.w = null;
            this.c.c(false);
            b67 b67Var = this.n;
            int i2 = b67Var.f;
            int n = b67Var.n();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = pmc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!w57Var.b()) {
                if (w57Var.e != null) {
                    w57Var.d(i2, n, true, true);
                }
            }
            c67 c67Var2 = this.E;
            if (c67Var2 != null) {
                c67Var2.L(djbVar);
            }
            return true;
        }
        return false;
    }

    @Override // d67
    public final boolean c() {
        return false;
    }

    @Override // ppa
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override // ppa
    public final ct3 e() {
        return this.n.c;
    }

    @Override // d67
    public final void f(j57 j57Var, boolean z) {
        if (j57Var == this.c) {
            dismiss();
            c67 c67Var = this.E;
            if (c67Var != null) {
                c67Var.f(j57Var, z);
            }
        }
    }

    @Override // d67
    public final void g(c67 c67Var) {
        this.E = c67Var;
    }

    @Override // ppa
    public final void h() {
        View view;
        if (a()) {
            return;
        }
        if (this.G || (view = this.x) == null) {
            rmb.g("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.y = view;
        b67 b67Var = this.n;
        mp mpVar = b67Var.P;
        mp mpVar2 = b67Var.P;
        mpVar.setOnDismissListener(this);
        b67Var.G = this;
        b67Var.O = true;
        mpVar2.setFocusable(true);
        View view2 = this.y;
        boolean z = this.F == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.F = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.r);
        }
        view2.addOnAttachStateChangeListener(this.s);
        b67Var.F = view2;
        b67Var.x = this.J;
        boolean z2 = this.H;
        Context context = this.b;
        g57 g57Var = this.d;
        if (!z2) {
            this.I = t57.m(g57Var, context, this.f);
            this.H = true;
        }
        b67Var.r(this.I);
        mpVar2.setInputMethodMode(2);
        Rect rect = this.a;
        b67Var.N = rect != null ? new Rect(rect) : null;
        b67Var.h();
        ct3 ct3Var = b67Var.c;
        ct3Var.setOnKeyListener(this);
        if (this.K) {
            j57 j57Var = this.c;
            if (j57Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) ct3Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(j57Var.m);
                }
                frameLayout.setEnabled(false);
                ct3Var.addHeaderView(frameLayout, null, false);
            }
        }
        b67Var.p(g57Var);
        b67Var.h();
    }

    @Override // d67
    public final void j() {
        this.H = false;
        g57 g57Var = this.d;
        if (g57Var != null) {
            g57Var.notifyDataSetChanged();
        }
    }

    @Override // t57
    public final void n(View view) {
        this.x = view;
    }

    @Override // t57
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
        u57 u57Var = this.w;
        if (u57Var != null) {
            u57Var.onDismiss();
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

    @Override // t57
    public final void p(int i) {
        this.J = i;
    }

    @Override // t57
    public final void q(int i) {
        this.n.f = i;
    }

    @Override // t57
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.w = (u57) onDismissListener;
    }

    @Override // t57
    public final void s(boolean z) {
        this.K = z;
    }

    @Override // t57
    public final void t(int i) {
        this.n.k(i);
    }
}
