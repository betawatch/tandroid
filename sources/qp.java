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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class qp extends is2 {
    public op d;
    public final pp e;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r2v2, types: [pp] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qp(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, r2);
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        this.e = new v16() { // from class: pp
            @Override // v16
            public final boolean i(KeyEvent keyEvent) {
                return qp.this.d(keyEvent);
            }
        };
        cp c = c();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((op) c).d0 = i;
        c.a();
    }

    @Override // is2, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        op opVar = (op) c();
        opVar.k();
        ((ViewGroup) opVar.K.findViewById(android.R.id.content)).addView(view, layoutParams);
        opVar.h.a(opVar.f.getCallback());
    }

    public final cp c() {
        op opVar = this.d;
        if (opVar != null) {
            return opVar;
        }
        int i = cp.a;
        op opVar2 = new op(this, this);
        this.d = opVar2;
        return opVar2;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        op opVar = (op) c();
        qp qpVar = opVar.d;
        if (opVar.i0) {
            opVar.f.getDecorView().removeCallbacks(opVar.k0);
        }
        opVar.a0 = true;
        if (opVar.c0 != -100) {
            qp qpVar2 = opVar.d;
        }
        op.r0.remove(opVar.d.getClass().getName());
        kp kpVar = opVar.g0;
        if (kpVar != null) {
            kpVar.c();
        }
        kp kpVar2 = opVar.h0;
        if (kpVar2 != null) {
            kpVar2.c();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return hze.a(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        op opVar = (op) c();
        opVar.k();
        return opVar.f.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        op opVar = (op) c();
        if (opVar.n != null) {
            opVar.p().getClass();
            opVar.q(0);
        }
    }

    @Override // is2, android.app.Dialog
    public void onCreate(Bundle bundle) {
        op opVar = (op) c();
        LayoutInflater from = LayoutInflater.from(opVar.e);
        if (from.getFactory() == null) {
            from.setFactory2(opVar);
        } else if (!(from.getFactory2() instanceof op)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        c().a();
    }

    @Override // is2, android.app.Dialog
    public final void onStop() {
        sqc sqcVar;
        super.onStop();
        x9d p = ((op) c()).p();
        if (p == null || (sqcVar = p.s) == null) {
            return;
        }
        sqcVar.a();
    }

    @Override // is2, android.app.Dialog
    public final void setContentView(int i) {
        op opVar = (op) c();
        opVar.k();
        ViewGroup viewGroup = (ViewGroup) opVar.K.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(opVar.e).inflate(i, viewGroup);
        opVar.h.a(opVar.f.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        cp c = c();
        String string = getContext().getString(i);
        op opVar = (op) c;
        opVar.r = string;
        ActionBarOverlayLayout actionBarOverlayLayout = opVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        x9d x9dVar = opVar.n;
        if (x9dVar == null) {
            TextView textView = opVar.L;
            if (textView != null) {
                textView.setText(string);
                return;
            }
            return;
        }
        x4c x4cVar = (x4c) x9dVar.e;
        if (x4cVar.g) {
            return;
        }
        Toolbar toolbar = x4cVar.a;
        x4cVar.h = string;
        if ((x4cVar.b & 8) != 0) {
            toolbar.setTitle(string);
            if (x4cVar.g) {
                zoc.m(toolbar.getRootView(), string);
            }
        }
    }

    @Override // is2, android.app.Dialog
    public final void setContentView(View view) {
        op opVar = (op) c();
        opVar.k();
        ViewGroup viewGroup = (ViewGroup) opVar.K.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        opVar.h.a(opVar.f.getCallback());
    }

    @Override // is2, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        op opVar = (op) c();
        opVar.k();
        ViewGroup viewGroup = (ViewGroup) opVar.K.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        opVar.h.a(opVar.f.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        op opVar = (op) c();
        opVar.r = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = opVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        x9d x9dVar = opVar.n;
        if (x9dVar != null) {
            x4c x4cVar = (x4c) x9dVar.e;
            if (x4cVar.g) {
                return;
            }
            Toolbar toolbar = x4cVar.a;
            x4cVar.h = charSequence;
            if ((x4cVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (x4cVar.g) {
                    zoc.m(toolbar.getRootView(), charSequence);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = opVar.L;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
