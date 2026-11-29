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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qta extends n47 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public w47 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final d47 c;
    public final a47 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final v47 n;
    public o47 w;
    public View x;
    public View y;
    public final uq r = new uq(this, 6);
    public final xd s = new xd(this, 19);
    public int J = 0;

    public qta(Context context, d47 d47Var, View view, int i, boolean z) {
        this.b = context;
        this.c = d47Var;
        this.e = z;
        this.d = new a47(d47Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.x = view;
        this.n = new v47(context, null, i);
        d47Var.b(this, context);
    }

    @Override // jna
    public final boolean a() {
        return !this.G && this.n.P.isShowing();
    }

    @Override // x47
    public final boolean b(ahb ahbVar) {
        boolean z;
        if (ahbVar.hasVisibleItems()) {
            q47 q47Var = new q47(this.b, ahbVar, this.y, this.e, this.h, 0);
            w47 w47Var = this.E;
            q47Var.h = w47Var;
            n47 n47Var = q47Var.i;
            if (n47Var != null) {
                n47Var.h(w47Var);
            }
            int size = ahbVar.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = ahbVar.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            q47Var.g = z;
            n47 n47Var2 = q47Var.i;
            if (n47Var2 != null) {
                n47Var2.o(z);
            }
            q47Var.j = this.w;
            this.w = null;
            this.c.c(false);
            v47 v47Var = this.n;
            int i2 = v47Var.f;
            int m = v47Var.m();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = lkc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!q47Var.b()) {
                if (q47Var.e != null) {
                    q47Var.d(i2, m, true, true);
                }
            }
            w47 w47Var2 = this.E;
            if (w47Var2 != null) {
                w47Var2.x0(ahbVar);
            }
            return true;
        }
        return false;
    }

    @Override // x47
    public final boolean c() {
        return false;
    }

    @Override // jna
    public final dt3 d() {
        return this.n.c;
    }

    @Override // jna
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override // x47
    public final void f(d47 d47Var, boolean z) {
        if (d47Var == this.c) {
            dismiss();
            w47 w47Var = this.E;
            if (w47Var != null) {
                w47Var.f(d47Var, z);
            }
        }
    }

    @Override // jna
    public final void g() {
        View view;
        if (a()) {
            return;
        }
        if (this.G || (view = this.x) == null) {
            okb.g("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.y = view;
        v47 v47Var = this.n;
        nq nqVar = v47Var.P;
        nq nqVar2 = v47Var.P;
        nqVar.setOnDismissListener(this);
        v47Var.G = this;
        v47Var.O = true;
        nqVar2.setFocusable(true);
        View view2 = this.y;
        boolean z = this.F == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.F = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.r);
        }
        view2.addOnAttachStateChangeListener(this.s);
        v47Var.F = view2;
        v47Var.x = this.J;
        boolean z2 = this.H;
        Context context = this.b;
        a47 a47Var = this.d;
        if (!z2) {
            this.I = n47.m(a47Var, context, this.f);
            this.H = true;
        }
        v47Var.p(this.I);
        nqVar2.setInputMethodMode(2);
        Rect rect = this.a;
        v47Var.N = rect != null ? new Rect(rect) : null;
        v47Var.g();
        dt3 dt3Var = v47Var.c;
        dt3Var.setOnKeyListener(this);
        if (this.K) {
            d47 d47Var = this.c;
            if (d47Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) dt3Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(d47Var.m);
                }
                frameLayout.setEnabled(false);
                dt3Var.addHeaderView(frameLayout, null, false);
            }
        }
        v47Var.n(a47Var);
        v47Var.g();
    }

    @Override // x47
    public final void h(w47 w47Var) {
        this.E = w47Var;
    }

    @Override // x47
    public final void j() {
        this.H = false;
        a47 a47Var = this.d;
        if (a47Var != null) {
            a47Var.notifyDataSetChanged();
        }
    }

    @Override // n47
    public final void n(View view) {
        this.x = view;
    }

    @Override // n47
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
        o47 o47Var = this.w;
        if (o47Var != null) {
            o47Var.onDismiss();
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

    @Override // n47
    public final void p(int i) {
        this.J = i;
    }

    @Override // n47
    public final void q(int i) {
        this.n.f = i;
    }

    @Override // n47
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.w = (o47) onDismissListener;
    }

    @Override // n47
    public final void s(boolean z) {
        this.K = z;
    }

    @Override // n47
    public final void t(int i) {
        this.n.j(i);
    }
}
