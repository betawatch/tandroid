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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cpa extends p37 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public y37 H;
    public ViewTreeObserver I;
    public boolean J;
    public boolean K;
    public int L;
    public boolean N;
    public final Context b;
    public final f37 c;
    public final c37 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final x37 n;
    public q37 w;
    public View x;
    public View y;
    public final ir r = new ir(this, 6);
    public final ie s = new ie(this, 20);
    public int M = 0;

    public cpa(Context context, f37 f37Var, View view, int i, boolean z) {
        this.b = context;
        this.c = f37Var;
        this.e = z;
        this.d = new c37(f37Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.x = view;
        this.n = new x37(context, null, i);
        f37Var.b(this, context);
    }

    @Override // hia
    public final boolean a() {
        return !this.J && this.n.S.isShowing();
    }

    @Override // z37
    public final void b(f37 f37Var, boolean z) {
        if (f37Var == this.c) {
            dismiss();
            y37 y37Var = this.H;
            if (y37Var != null) {
                y37Var.b(f37Var, z);
            }
        }
    }

    @Override // z37
    public final boolean c(ubb ubbVar) {
        boolean z;
        if (ubbVar.hasVisibleItems()) {
            s37 s37Var = new s37(this.b, ubbVar, this.y, this.e, this.h, 0);
            y37 y37Var = this.H;
            s37Var.h = y37Var;
            p37 p37Var = s37Var.i;
            if (p37Var != null) {
                p37Var.g(y37Var);
            }
            int size = ubbVar.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = ubbVar.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            s37Var.g = z;
            p37 p37Var2 = s37Var.i;
            if (p37Var2 != null) {
                p37Var2.o(z);
            }
            s37Var.j = this.w;
            this.w = null;
            this.c.c(false);
            x37 x37Var = this.n;
            int i2 = x37Var.f;
            int n = x37Var.n();
            int i3 = this.M;
            View view = this.x;
            WeakHashMap weakHashMap = eqf.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!s37Var.b()) {
                if (s37Var.e != null) {
                    s37Var.d(i2, n, true, true);
                }
            }
            y37 y37Var2 = this.H;
            if (y37Var2 != null) {
                y37Var2.o1(ubbVar);
            }
            return true;
        }
        return false;
    }

    @Override // z37
    public final boolean d() {
        return false;
    }

    @Override // hia
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override // hia
    public final void e() {
        View view;
        if (a()) {
            return;
        }
        if (this.J || (view = this.x) == null) {
            fce.b("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.y = view;
        x37 x37Var = this.n;
        br brVar = x37Var.S;
        br brVar2 = x37Var.S;
        brVar.setOnDismissListener(this);
        x37Var.J = this;
        x37Var.R = true;
        brVar2.setFocusable(true);
        View view2 = this.y;
        boolean z = this.I == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.I = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.r);
        }
        view2.addOnAttachStateChangeListener(this.s);
        x37Var.I = view2;
        x37Var.x = this.M;
        boolean z2 = this.K;
        Context context = this.b;
        c37 c37Var = this.d;
        if (!z2) {
            this.L = p37.m(c37Var, context, this.f);
            this.K = true;
        }
        x37Var.q(this.L);
        brVar2.setInputMethodMode(2);
        Rect rect = this.a;
        x37Var.Q = rect != null ? new Rect(rect) : null;
        x37Var.e();
        ls3 ls3Var = x37Var.c;
        ls3Var.setOnKeyListener(this);
        if (this.N) {
            f37 f37Var = this.c;
            if (f37Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) ls3Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(f37Var.m);
                }
                frameLayout.setEnabled(false);
                ls3Var.addHeaderView(frameLayout, null, false);
            }
        }
        x37Var.o(c37Var);
        x37Var.e();
    }

    @Override // z37
    public final void g(y37 y37Var) {
        this.H = y37Var;
    }

    @Override // z37
    public final void i() {
        this.K = false;
        c37 c37Var = this.d;
        if (c37Var != null) {
            c37Var.notifyDataSetChanged();
        }
    }

    @Override // hia
    public final ls3 j() {
        return this.n.c;
    }

    @Override // p37
    public final void n(View view) {
        this.x = view;
    }

    @Override // p37
    public final void o(boolean z) {
        this.d.c = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.J = true;
        this.c.c(true);
        ViewTreeObserver viewTreeObserver = this.I;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.I = this.y.getViewTreeObserver();
            }
            this.I.removeGlobalOnLayoutListener(this.r);
            this.I = null;
        }
        this.y.removeOnAttachStateChangeListener(this.s);
        q37 q37Var = this.w;
        if (q37Var != null) {
            q37Var.onDismiss();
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

    @Override // p37
    public final void p(int i) {
        this.M = i;
    }

    @Override // p37
    public final void q(int i) {
        this.n.f = i;
    }

    @Override // p37
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.w = (q37) onDismissListener;
    }

    @Override // p37
    public final void s(boolean z) {
        this.N = z;
    }

    @Override // p37
    public final void t(int i) {
        this.n.k(i);
    }
}
