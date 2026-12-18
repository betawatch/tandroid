// default package

import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class eq extends hu2 {
    public cq d;
    public final dq e;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r2v2, types: [dq] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public eq(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, r2);
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        this.e = new i96() { // from class: dq
            @Override // i96
            public final boolean i(KeyEvent keyEvent) {
                return eq.this.d(keyEvent);
            }
        };
        qp c = c();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((cq) c).g0 = i;
        c.a();
    }

    @Override // hu2, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        cq cqVar = (cq) c();
        cqVar.k();
        ((ViewGroup) cqVar.N.findViewById(android.R.id.content)).addView(view, layoutParams);
        cqVar.h.a(cqVar.f.getCallback());
    }

    public final qp c() {
        cq cqVar = this.d;
        if (cqVar != null) {
            return cqVar;
        }
        int i = qp.a;
        cq cqVar2 = new cq(this, this);
        this.d = cqVar2;
        return cqVar2;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        cq cqVar = (cq) c();
        eq eqVar = cqVar.d;
        if (cqVar.l0) {
            cqVar.f.getDecorView().removeCallbacks(cqVar.n0);
        }
        cqVar.d0 = true;
        if (cqVar.f0 != -100) {
            eq eqVar2 = cqVar.d;
        }
        cq.u0.remove(cqVar.d.getClass().getName());
        yp ypVar = cqVar.j0;
        if (ypVar != null) {
            ypVar.c();
        }
        yp ypVar2 = cqVar.k0;
        if (ypVar2 != null) {
            ypVar2.c();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return pdf.a(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        cq cqVar = (cq) c();
        cqVar.k();
        return cqVar.f.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        cq cqVar = (cq) c();
        if (cqVar.n != null) {
            cqVar.p().getClass();
            cqVar.q(0);
        }
    }

    @Override // hu2, android.app.Dialog
    public void onCreate(Bundle bundle) {
        cq cqVar = (cq) c();
        LayoutInflater from = LayoutInflater.from(cqVar.e);
        if (from.getFactory() == null) {
            from.setFactory2(cqVar);
        } else if (!(from.getFactory2() instanceof cq)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        c().a();
    }

    @Override // hu2, android.app.Dialog
    public final void onStop() {
        v3d v3dVar;
        super.onStop();
        gnd p = ((cq) c()).p();
        if (p == null || (v3dVar = p.s) == null) {
            return;
        }
        v3dVar.a();
    }

    @Override // hu2, android.app.Dialog
    public final void setContentView(int i) {
        cq cqVar = (cq) c();
        cqVar.k();
        ViewGroup viewGroup = (ViewGroup) cqVar.N.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(cqVar.e).inflate(i, viewGroup);
        cqVar.h.a(cqVar.f.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        qp c = c();
        String string = getContext().getString(i);
        cq cqVar = (cq) c;
        cqVar.r = string;
        ActionBarOverlayLayout actionBarOverlayLayout = cqVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        gnd gndVar = cqVar.n;
        if (gndVar == null) {
            TextView textView = cqVar.O;
            if (textView != null) {
                textView.setText(string);
                return;
            }
            return;
        }
        dgc dgcVar = (dgc) gndVar.e;
        if (dgcVar.g) {
            return;
        }
        Toolbar toolbar = dgcVar.a;
        dgcVar.h = string;
        if ((dgcVar.b & 8) != 0) {
            toolbar.setTitle(string);
            if (dgcVar.g) {
                c2d.m(toolbar.getRootView(), string);
            }
        }
    }

    @Override // hu2, android.app.Dialog
    public final void setContentView(View view) {
        cq cqVar = (cq) c();
        cqVar.k();
        ViewGroup viewGroup = (ViewGroup) cqVar.N.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        cqVar.h.a(cqVar.f.getCallback());
    }

    @Override // hu2, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        cq cqVar = (cq) c();
        cqVar.k();
        ViewGroup viewGroup = (ViewGroup) cqVar.N.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        cqVar.h.a(cqVar.f.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        cq cqVar = (cq) c();
        cqVar.r = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = cqVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        gnd gndVar = cqVar.n;
        if (gndVar != null) {
            dgc dgcVar = (dgc) gndVar.e;
            if (dgcVar.g) {
                return;
            }
            Toolbar toolbar = dgcVar.a;
            dgcVar.h = charSequence;
            if ((dgcVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (dgcVar.g) {
                    c2d.m(toolbar.getRootView(), charSequence);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = cqVar.O;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
