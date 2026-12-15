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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class p0b extends x87 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public g97 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final n87 c;
    public final k87 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final f97 n;
    public y87 w;
    public View x;
    public View y;
    public final uq r = new uq(this, 6);
    public final id s = new id(this, 19);
    public int J = 0;

    public p0b(Context context, n87 n87Var, View view, int i, boolean z) {
        this.b = context;
        this.c = n87Var;
        this.e = z;
        this.d = new k87(n87Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.x = view;
        this.n = new f97(context, null, i);
        n87Var.b(this, context);
    }

    @Override // bua
    public final boolean a() {
        return !this.G && this.n.P.isShowing();
    }

    @Override // h97
    public final boolean b(gob gobVar) {
        boolean z;
        if (gobVar.hasVisibleItems()) {
            a97 a97Var = new a97(this.b, gobVar, this.y, this.e, this.h, 0);
            g97 g97Var = this.E;
            a97Var.h = g97Var;
            x87 x87Var = a97Var.i;
            if (x87Var != null) {
                x87Var.h(g97Var);
            }
            int size = gobVar.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = gobVar.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            a97Var.g = z;
            x87 x87Var2 = a97Var.i;
            if (x87Var2 != null) {
                x87Var2.o(z);
            }
            a97Var.j = this.w;
            this.w = null;
            this.c.c(false);
            f97 f97Var = this.n;
            int i2 = f97Var.f;
            int n = f97Var.n();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = vrc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!a97Var.b()) {
                if (a97Var.e != null) {
                    a97Var.d(i2, n, true, true);
                }
            }
            g97 g97Var2 = this.E;
            if (g97Var2 != null) {
                g97Var2.I(gobVar);
            }
            return true;
        }
        return false;
    }

    @Override // h97
    public final boolean c() {
        return false;
    }

    @Override // bua
    public final vu3 d() {
        return this.n.c;
    }

    @Override // bua
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override // h97
    public final void e(n87 n87Var, boolean z) {
        if (n87Var == this.c) {
            dismiss();
            g97 g97Var = this.E;
            if (g97Var != null) {
                g97Var.e(n87Var, z);
            }
        }
    }

    @Override // bua
    public final void f() {
        View view;
        if (a()) {
            return;
        }
        if (this.G || (view = this.x) == null) {
            vrb.b("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.y = view;
        f97 f97Var = this.n;
        nq nqVar = f97Var.P;
        nq nqVar2 = f97Var.P;
        nqVar.setOnDismissListener(this);
        f97Var.G = this;
        f97Var.O = true;
        nqVar2.setFocusable(true);
        View view2 = this.y;
        boolean z = this.F == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.F = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.r);
        }
        view2.addOnAttachStateChangeListener(this.s);
        f97Var.F = view2;
        f97Var.x = this.J;
        boolean z2 = this.H;
        Context context = this.b;
        k87 k87Var = this.d;
        if (!z2) {
            this.I = x87.m(k87Var, context, this.f);
            this.H = true;
        }
        f97Var.q(this.I);
        nqVar2.setInputMethodMode(2);
        Rect rect = this.a;
        f97Var.N = rect != null ? new Rect(rect) : null;
        f97Var.f();
        vu3 vu3Var = f97Var.c;
        vu3Var.setOnKeyListener(this);
        if (this.K) {
            n87 n87Var = this.c;
            if (n87Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) vu3Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(n87Var.m);
                }
                frameLayout.setEnabled(false);
                vu3Var.addHeaderView(frameLayout, null, false);
            }
        }
        f97Var.o(k87Var);
        f97Var.f();
    }

    @Override // h97
    public final void h(g97 g97Var) {
        this.E = g97Var;
    }

    @Override // h97
    public final void j() {
        this.H = false;
        k87 k87Var = this.d;
        if (k87Var != null) {
            k87Var.notifyDataSetChanged();
        }
    }

    @Override // x87
    public final void n(View view) {
        this.x = view;
    }

    @Override // x87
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
        y87 y87Var = this.w;
        if (y87Var != null) {
            y87Var.onDismiss();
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

    @Override // x87
    public final void p(int i) {
        this.J = i;
    }

    @Override // x87
    public final void q(int i) {
        this.n.f = i;
    }

    @Override // x87
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.w = (y87) onDismissListener;
    }

    @Override // x87
    public final void s(boolean z) {
        this.K = z;
    }

    @Override // x87
    public final void t(int i) {
        this.n.k(i);
    }
}
