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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class cr extends bv2 {
    public ar d;
    public final br e;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r2v2, types: [br] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cr(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, r2);
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        this.e = new ga6() { // from class: br
            @Override // ga6
            public final boolean i(KeyEvent keyEvent) {
                return cr.this.d(keyEvent);
            }
        };
        oq c = c();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((ar) c).g0 = i;
        c.a();
    }

    @Override // bv2, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ar arVar = (ar) c();
        arVar.k();
        ((ViewGroup) arVar.N.findViewById(android.R.id.content)).addView(view, layoutParams);
        arVar.h.a(arVar.f.getCallback());
    }

    public final oq c() {
        ar arVar = this.d;
        if (arVar != null) {
            return arVar;
        }
        int i = oq.a;
        ar arVar2 = new ar(this, this);
        this.d = arVar2;
        return arVar2;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        ar arVar = (ar) c();
        cr crVar = arVar.d;
        if (arVar.l0) {
            arVar.f.getDecorView().removeCallbacks(arVar.n0);
        }
        arVar.d0 = true;
        if (arVar.f0 != -100) {
            cr crVar2 = arVar.d;
        }
        ar.u0.remove(arVar.d.getClass().getName());
        wq wqVar = arVar.j0;
        if (wqVar != null) {
            wqVar.c();
        }
        wq wqVar2 = arVar.k0;
        if (wqVar2 != null) {
            wqVar2.c();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return xxg.a(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        ar arVar = (ar) c();
        arVar.k();
        return arVar.f.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        ar arVar = (ar) c();
        if (arVar.n != null) {
            arVar.p().getClass();
            arVar.q(0);
        }
    }

    @Override // bv2, android.app.Dialog
    public void onCreate(Bundle bundle) {
        ar arVar = (ar) c();
        LayoutInflater from = LayoutInflater.from(arVar.e);
        if (from.getFactory() == null) {
            from.setFactory2(arVar);
        } else if (!(from.getFactory2() instanceof ar)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        c().a();
    }

    @Override // bv2, android.app.Dialog
    public final void onStop() {
        wne wneVar;
        super.onStop();
        l7f p = ((ar) c()).p();
        if (p == null || (wneVar = p.s) == null) {
            return;
        }
        wneVar.a();
    }

    @Override // bv2, android.app.Dialog
    public final void setContentView(int i) {
        ar arVar = (ar) c();
        arVar.k();
        ViewGroup viewGroup = (ViewGroup) arVar.N.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(arVar.e).inflate(i, viewGroup);
        arVar.h.a(arVar.f.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        oq c = c();
        String string = getContext().getString(i);
        ar arVar = (ar) c;
        arVar.r = string;
        ActionBarOverlayLayout actionBarOverlayLayout = arVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        l7f l7fVar = arVar.n;
        if (l7fVar == null) {
            TextView textView = arVar.O;
            if (textView != null) {
                textView.setText(string);
                return;
            }
            return;
        }
        a0e a0eVar = (a0e) l7fVar.e;
        if (a0eVar.g) {
            return;
        }
        Toolbar toolbar = a0eVar.a;
        a0eVar.h = string;
        if ((a0eVar.b & 8) != 0) {
            toolbar.setTitle(string);
            if (a0eVar.g) {
                dme.m(toolbar.getRootView(), string);
            }
        }
    }

    @Override // bv2, android.app.Dialog
    public final void setContentView(View view) {
        ar arVar = (ar) c();
        arVar.k();
        ViewGroup viewGroup = (ViewGroup) arVar.N.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        arVar.h.a(arVar.f.getCallback());
    }

    @Override // bv2, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ar arVar = (ar) c();
        arVar.k();
        ViewGroup viewGroup = (ViewGroup) arVar.N.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        arVar.h.a(arVar.f.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        ar arVar = (ar) c();
        arVar.r = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = arVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        l7f l7fVar = arVar.n;
        if (l7fVar != null) {
            a0e a0eVar = (a0e) l7fVar.e;
            if (a0eVar.g) {
                return;
            }
            Toolbar toolbar = a0eVar.a;
            a0eVar.h = charSequence;
            if ((a0eVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (a0eVar.g) {
                    dme.m(toolbar.getRootView(), charSequence);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = arVar.O;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
