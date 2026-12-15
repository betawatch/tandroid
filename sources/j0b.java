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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class j0b extends r87 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public a97 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final h87 c;
    public final e87 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final z87 n;
    public s87 w;
    public View x;
    public View y;
    public final uq r = new uq(this, 6);
    public final id s = new id(this, 19);
    public int J = 0;

    public j0b(Context context, h87 h87Var, View view, int i, boolean z) {
        this.b = context;
        this.c = h87Var;
        this.e = z;
        this.d = new e87(h87Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.x = view;
        this.n = new z87(context, null, i);
        h87Var.b(this, context);
    }

    @Override // vta
    public final boolean a() {
        return !this.G && this.n.P.isShowing();
    }

    @Override // b97
    public final boolean b(unb unbVar) {
        boolean z;
        if (unbVar.hasVisibleItems()) {
            u87 u87Var = new u87(this.b, unbVar, this.y, this.e, this.h, 0);
            a97 a97Var = this.E;
            u87Var.h = a97Var;
            r87 r87Var = u87Var.i;
            if (r87Var != null) {
                r87Var.h(a97Var);
            }
            int size = unbVar.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = unbVar.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            u87Var.g = z;
            r87 r87Var2 = u87Var.i;
            if (r87Var2 != null) {
                r87Var2.o(z);
            }
            u87Var.j = this.w;
            this.w = null;
            this.c.c(false);
            z87 z87Var = this.n;
            int i2 = z87Var.f;
            int n = z87Var.n();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = jrc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!u87Var.b()) {
                if (u87Var.e != null) {
                    u87Var.d(i2, n, true, true);
                }
            }
            a97 a97Var2 = this.E;
            if (a97Var2 != null) {
                a97Var2.I(unbVar);
            }
            return true;
        }
        return false;
    }

    @Override // b97
    public final boolean c() {
        return false;
    }

    @Override // vta
    public final su3 d() {
        return this.n.c;
    }

    @Override // vta
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override // b97
    public final void e(h87 h87Var, boolean z) {
        if (h87Var == this.c) {
            dismiss();
            a97 a97Var = this.E;
            if (a97Var != null) {
                a97Var.e(h87Var, z);
            }
        }
    }

    @Override // vta
    public final void f() {
        View view;
        if (a()) {
            return;
        }
        if (this.G || (view = this.x) == null) {
            irb.b("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.y = view;
        z87 z87Var = this.n;
        nq nqVar = z87Var.P;
        nq nqVar2 = z87Var.P;
        nqVar.setOnDismissListener(this);
        z87Var.G = this;
        z87Var.O = true;
        nqVar2.setFocusable(true);
        View view2 = this.y;
        boolean z = this.F == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.F = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.r);
        }
        view2.addOnAttachStateChangeListener(this.s);
        z87Var.F = view2;
        z87Var.x = this.J;
        boolean z2 = this.H;
        Context context = this.b;
        e87 e87Var = this.d;
        if (!z2) {
            this.I = r87.m(e87Var, context, this.f);
            this.H = true;
        }
        z87Var.q(this.I);
        nqVar2.setInputMethodMode(2);
        Rect rect = this.a;
        z87Var.N = rect != null ? new Rect(rect) : null;
        z87Var.f();
        su3 su3Var = z87Var.c;
        su3Var.setOnKeyListener(this);
        if (this.K) {
            h87 h87Var = this.c;
            if (h87Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) su3Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(h87Var.m);
                }
                frameLayout.setEnabled(false);
                su3Var.addHeaderView(frameLayout, null, false);
            }
        }
        z87Var.o(e87Var);
        z87Var.f();
    }

    @Override // b97
    public final void h(a97 a97Var) {
        this.E = a97Var;
    }

    @Override // b97
    public final void j() {
        this.H = false;
        e87 e87Var = this.d;
        if (e87Var != null) {
            e87Var.notifyDataSetChanged();
        }
    }

    @Override // r87
    public final void n(View view) {
        this.x = view;
    }

    @Override // r87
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
        s87 s87Var = this.w;
        if (s87Var != null) {
            s87Var.onDismiss();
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

    @Override // r87
    public final void p(int i) {
        this.J = i;
    }

    @Override // r87
    public final void q(int i) {
        this.n.f = i;
    }

    @Override // r87
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.w = (s87) onDismissListener;
    }

    @Override // r87
    public final void s(boolean z) {
        this.K = z;
    }

    @Override // r87
    public final void t(int i) {
        this.n.k(i);
    }
}
