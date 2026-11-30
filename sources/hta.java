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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hta extends t37 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public c47 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final j37 c;
    public final g37 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final b47 n;
    public u37 w;
    public View x;
    public View y;
    public final up r = new up(this, 6);
    public final wc s = new wc(this, 19);
    public int J = 0;

    public hta(Context context, j37 j37Var, View view, int i, boolean z) {
        this.b = context;
        this.c = j37Var;
        this.e = z;
        this.d = new g37(j37Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.x = view;
        this.n = new b47(context, null, i);
        j37Var.b(this, context);
    }

    @Override // ana
    public final boolean a() {
        return !this.G && this.n.P.isShowing();
    }

    @Override // d47
    public final boolean b(qgb qgbVar) {
        boolean z;
        if (qgbVar.hasVisibleItems()) {
            w37 w37Var = new w37(this.b, qgbVar, this.y, this.e, this.h, 0);
            c47 c47Var = this.E;
            w37Var.h = c47Var;
            t37 t37Var = w37Var.i;
            if (t37Var != null) {
                t37Var.h(c47Var);
            }
            int size = qgbVar.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = qgbVar.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            w37Var.g = z;
            t37 t37Var2 = w37Var.i;
            if (t37Var2 != null) {
                t37Var2.o(z);
            }
            w37Var.j = this.w;
            this.w = null;
            this.c.c(false);
            b47 b47Var = this.n;
            int i2 = b47Var.f;
            int m = b47Var.m();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = zjc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!w37Var.b()) {
                if (w37Var.e != null) {
                    w37Var.d(i2, m, true, true);
                }
            }
            c47 c47Var2 = this.E;
            if (c47Var2 != null) {
                c47Var2.z0(qgbVar);
            }
            return true;
        }
        return false;
    }

    @Override // d47
    public final boolean c() {
        return false;
    }

    @Override // ana
    public final fs3 d() {
        return this.n.c;
    }

    @Override // ana
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override // d47
    public final void f(j37 j37Var, boolean z) {
        if (j37Var == this.c) {
            dismiss();
            c47 c47Var = this.E;
            if (c47Var != null) {
                c47Var.f(j37Var, z);
            }
        }
    }

    @Override // ana
    public final void g() {
        View view;
        if (a()) {
            return;
        }
        if (this.G || (view = this.x) == null) {
            wtb.i("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.y = view;
        b47 b47Var = this.n;
        np npVar = b47Var.P;
        np npVar2 = b47Var.P;
        npVar.setOnDismissListener(this);
        b47Var.G = this;
        b47Var.O = true;
        npVar2.setFocusable(true);
        View view2 = this.y;
        boolean z = this.F == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.F = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.r);
        }
        view2.addOnAttachStateChangeListener(this.s);
        b47Var.F = view2;
        b47Var.x = this.J;
        boolean z2 = this.H;
        Context context = this.b;
        g37 g37Var = this.d;
        if (!z2) {
            this.I = t37.m(g37Var, context, this.f);
            this.H = true;
        }
        b47Var.p(this.I);
        npVar2.setInputMethodMode(2);
        Rect rect = this.a;
        b47Var.N = rect != null ? new Rect(rect) : null;
        b47Var.g();
        fs3 fs3Var = b47Var.c;
        fs3Var.setOnKeyListener(this);
        if (this.K) {
            j37 j37Var = this.c;
            if (j37Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) fs3Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(j37Var.m);
                }
                frameLayout.setEnabled(false);
                fs3Var.addHeaderView(frameLayout, null, false);
            }
        }
        b47Var.n(g37Var);
        b47Var.g();
    }

    @Override // d47
    public final void h(c47 c47Var) {
        this.E = c47Var;
    }

    @Override // d47
    public final void j() {
        this.H = false;
        g37 g37Var = this.d;
        if (g37Var != null) {
            g37Var.notifyDataSetChanged();
        }
    }

    @Override // t37
    public final void n(View view) {
        this.x = view;
    }

    @Override // t37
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
        u37 u37Var = this.w;
        if (u37Var != null) {
            u37Var.onDismiss();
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

    @Override // t37
    public final void p(int i) {
        this.J = i;
    }

    @Override // t37
    public final void q(int i) {
        this.n.f = i;
    }

    @Override // t37
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.w = (u37) onDismissListener;
    }

    @Override // t37
    public final void s(boolean z) {
        this.K = z;
    }

    @Override // t37
    public final void t(int i) {
        this.n.j(i);
    }
}
