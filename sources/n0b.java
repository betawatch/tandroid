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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class n0b extends v87 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public e97 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final l87 c;
    public final i87 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final d97 n;
    public w87 w;
    public View x;
    public View y;
    public final uq r = new uq(this, 6);
    public final id s = new id(this, 19);
    public int J = 0;

    public n0b(Context context, l87 l87Var, View view, int i, boolean z) {
        this.b = context;
        this.c = l87Var;
        this.e = z;
        this.d = new i87(l87Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.x = view;
        this.n = new d97(context, null, i);
        l87Var.b(this, context);
    }

    @Override // zta
    public final boolean a() {
        return !this.G && this.n.P.isShowing();
    }

    @Override // f97
    public final boolean b(eob eobVar) {
        boolean z;
        if (eobVar.hasVisibleItems()) {
            y87 y87Var = new y87(this.b, eobVar, this.y, this.e, this.h, 0);
            e97 e97Var = this.E;
            y87Var.h = e97Var;
            v87 v87Var = y87Var.i;
            if (v87Var != null) {
                v87Var.h(e97Var);
            }
            int size = eobVar.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = eobVar.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            y87Var.g = z;
            v87 v87Var2 = y87Var.i;
            if (v87Var2 != null) {
                v87Var2.o(z);
            }
            y87Var.j = this.w;
            this.w = null;
            this.c.c(false);
            d97 d97Var = this.n;
            int i2 = d97Var.f;
            int n = d97Var.n();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = trc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!y87Var.b()) {
                if (y87Var.e != null) {
                    y87Var.d(i2, n, true, true);
                }
            }
            e97 e97Var2 = this.E;
            if (e97Var2 != null) {
                e97Var2.I(eobVar);
            }
            return true;
        }
        return false;
    }

    @Override // f97
    public final boolean c() {
        return false;
    }

    @Override // zta
    public final vu3 d() {
        return this.n.c;
    }

    @Override // zta
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override // f97
    public final void e(l87 l87Var, boolean z) {
        if (l87Var == this.c) {
            dismiss();
            e97 e97Var = this.E;
            if (e97Var != null) {
                e97Var.e(l87Var, z);
            }
        }
    }

    @Override // zta
    public final void f() {
        View view;
        if (a()) {
            return;
        }
        if (this.G || (view = this.x) == null) {
            trb.b("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.y = view;
        d97 d97Var = this.n;
        nq nqVar = d97Var.P;
        nq nqVar2 = d97Var.P;
        nqVar.setOnDismissListener(this);
        d97Var.G = this;
        d97Var.O = true;
        nqVar2.setFocusable(true);
        View view2 = this.y;
        boolean z = this.F == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.F = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.r);
        }
        view2.addOnAttachStateChangeListener(this.s);
        d97Var.F = view2;
        d97Var.x = this.J;
        boolean z2 = this.H;
        Context context = this.b;
        i87 i87Var = this.d;
        if (!z2) {
            this.I = v87.m(i87Var, context, this.f);
            this.H = true;
        }
        d97Var.q(this.I);
        nqVar2.setInputMethodMode(2);
        Rect rect = this.a;
        d97Var.N = rect != null ? new Rect(rect) : null;
        d97Var.f();
        vu3 vu3Var = d97Var.c;
        vu3Var.setOnKeyListener(this);
        if (this.K) {
            l87 l87Var = this.c;
            if (l87Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) vu3Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(l87Var.m);
                }
                frameLayout.setEnabled(false);
                vu3Var.addHeaderView(frameLayout, null, false);
            }
        }
        d97Var.o(i87Var);
        d97Var.f();
    }

    @Override // f97
    public final void h(e97 e97Var) {
        this.E = e97Var;
    }

    @Override // f97
    public final void j() {
        this.H = false;
        i87 i87Var = this.d;
        if (i87Var != null) {
            i87Var.notifyDataSetChanged();
        }
    }

    @Override // v87
    public final void n(View view) {
        this.x = view;
    }

    @Override // v87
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
        w87 w87Var = this.w;
        if (w87Var != null) {
            w87Var.onDismiss();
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

    @Override // v87
    public final void p(int i) {
        this.J = i;
    }

    @Override // v87
    public final void q(int i) {
        this.n.f = i;
    }

    @Override // v87
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.w = (w87) onDismissListener;
    }

    @Override // v87
    public final void s(boolean z) {
        this.K = z;
    }

    @Override // v87
    public final void t(int i) {
        this.n.k(i);
    }
}
