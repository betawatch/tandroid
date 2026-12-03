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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class nwa extends o67 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public x67 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final e67 c;
    public final b67 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final w67 n;
    public p67 w;
    public View x;
    public View y;
    public final hq r = new hq(this, 6);
    public final fd s = new fd(this, 20);
    public int J = 0;

    public nwa(Context context, e67 e67Var, View view, int i, boolean z) {
        this.b = context;
        this.c = e67Var;
        this.e = z;
        this.d = new b67(e67Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.x = view;
        this.n = new w67(context, null, i);
        e67Var.b(this, context);
    }

    @Override // fqa
    public final boolean a() {
        return !this.G && this.n.P.isShowing();
    }

    @Override // y67
    public final boolean b(wjb wjbVar) {
        boolean z;
        if (wjbVar.hasVisibleItems()) {
            r67 r67Var = new r67(this.b, wjbVar, this.y, this.e, this.h, 0);
            x67 x67Var = this.E;
            r67Var.h = x67Var;
            o67 o67Var = r67Var.i;
            if (o67Var != null) {
                o67Var.g(x67Var);
            }
            int size = wjbVar.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = wjbVar.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            r67Var.g = z;
            o67 o67Var2 = r67Var.i;
            if (o67Var2 != null) {
                o67Var2.o(z);
            }
            r67Var.j = this.w;
            this.w = null;
            this.c.c(false);
            w67 w67Var = this.n;
            int i2 = w67Var.f;
            int n = w67Var.n();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = knc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!r67Var.b()) {
                if (r67Var.e != null) {
                    r67Var.d(i2, n, true, true);
                }
            }
            x67 x67Var2 = this.E;
            if (x67Var2 != null) {
                x67Var2.C(wjbVar);
            }
            return true;
        }
        return false;
    }

    @Override // y67
    public final boolean c() {
        return false;
    }

    @Override // fqa
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override // fqa
    public final xt3 e() {
        return this.n.c;
    }

    @Override // y67
    public final void f(e67 e67Var, boolean z) {
        if (e67Var == this.c) {
            dismiss();
            x67 x67Var = this.E;
            if (x67Var != null) {
                x67Var.f(e67Var, z);
            }
        }
    }

    @Override // y67
    public final void g(x67 x67Var) {
        this.E = x67Var;
    }

    @Override // fqa
    public final void h() {
        View view;
        if (a()) {
            return;
        }
        if (this.G || (view = this.x) == null) {
            knb.g("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.y = view;
        w67 w67Var = this.n;
        aq aqVar = w67Var.P;
        aq aqVar2 = w67Var.P;
        aqVar.setOnDismissListener(this);
        w67Var.G = this;
        w67Var.O = true;
        aqVar2.setFocusable(true);
        View view2 = this.y;
        boolean z = this.F == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.F = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.r);
        }
        view2.addOnAttachStateChangeListener(this.s);
        w67Var.F = view2;
        w67Var.x = this.J;
        boolean z2 = this.H;
        Context context = this.b;
        b67 b67Var = this.d;
        if (!z2) {
            this.I = o67.m(b67Var, context, this.f);
            this.H = true;
        }
        w67Var.r(this.I);
        aqVar2.setInputMethodMode(2);
        Rect rect = this.a;
        w67Var.N = rect != null ? new Rect(rect) : null;
        w67Var.h();
        xt3 xt3Var = w67Var.c;
        xt3Var.setOnKeyListener(this);
        if (this.K) {
            e67 e67Var = this.c;
            if (e67Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) xt3Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(e67Var.m);
                }
                frameLayout.setEnabled(false);
                xt3Var.addHeaderView(frameLayout, null, false);
            }
        }
        w67Var.p(b67Var);
        w67Var.h();
    }

    @Override // y67
    public final void j() {
        this.H = false;
        b67 b67Var = this.d;
        if (b67Var != null) {
            b67Var.notifyDataSetChanged();
        }
    }

    @Override // o67
    public final void n(View view) {
        this.x = view;
    }

    @Override // o67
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
        p67 p67Var = this.w;
        if (p67Var != null) {
            p67Var.onDismiss();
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

    @Override // o67
    public final void p(int i) {
        this.J = i;
    }

    @Override // o67
    public final void q(int i) {
        this.n.f = i;
    }

    @Override // o67
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.w = (p67) onDismissListener;
    }

    @Override // o67
    public final void s(boolean z) {
        this.K = z;
    }

    @Override // o67
    public final void t(int i) {
        this.n.k(i);
    }
}
