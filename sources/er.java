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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class er extends kv2 {
    public cr d;
    public final dr e;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r2v2, types: [dr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public er(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, r2);
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        this.e = new qa6() { // from class: dr
            @Override // qa6
            public final boolean i(KeyEvent keyEvent) {
                return er.this.d(keyEvent);
            }
        };
        qq c = c();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((cr) c).g0 = i;
        c.a();
    }

    @Override // kv2, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        cr crVar = (cr) c();
        crVar.k();
        ((ViewGroup) crVar.N.findViewById(android.R.id.content)).addView(view, layoutParams);
        crVar.h.a(crVar.f.getCallback());
    }

    public final qq c() {
        cr crVar = this.d;
        if (crVar != null) {
            return crVar;
        }
        int i = qq.a;
        cr crVar2 = new cr(this, this);
        this.d = crVar2;
        return crVar2;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        cr crVar = (cr) c();
        er erVar = crVar.d;
        if (crVar.l0) {
            crVar.f.getDecorView().removeCallbacks(crVar.n0);
        }
        crVar.d0 = true;
        if (crVar.f0 != -100) {
            er erVar2 = crVar.d;
        }
        cr.u0.remove(crVar.d.getClass().getName());
        yq yqVar = crVar.j0;
        if (yqVar != null) {
            yqVar.c();
        }
        yq yqVar2 = crVar.k0;
        if (yqVar2 != null) {
            yqVar2.c();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return cgf.a(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        cr crVar = (cr) c();
        crVar.k();
        return crVar.f.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        cr crVar = (cr) c();
        if (crVar.n != null) {
            crVar.q().getClass();
            crVar.r(0);
        }
    }

    @Override // kv2, android.app.Dialog
    public void onCreate(Bundle bundle) {
        cr crVar = (cr) c();
        LayoutInflater from = LayoutInflater.from(crVar.e);
        if (from.getFactory() == null) {
            from.setFactory2(crVar);
        } else if (!(from.getFactory2() instanceof cr)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        c().a();
    }

    @Override // kv2, android.app.Dialog
    public final void onStop() {
        f6d f6dVar;
        super.onStop();
        vpd q = ((cr) c()).q();
        if (q == null || (f6dVar = q.s) == null) {
            return;
        }
        f6dVar.a();
    }

    @Override // kv2, android.app.Dialog
    public final void setContentView(int i) {
        cr crVar = (cr) c();
        crVar.k();
        ViewGroup viewGroup = (ViewGroup) crVar.N.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(crVar.e).inflate(i, viewGroup);
        crVar.h.a(crVar.f.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        qq c = c();
        String string = getContext().getString(i);
        cr crVar = (cr) c;
        crVar.r = string;
        ActionBarOverlayLayout actionBarOverlayLayout = crVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        vpd vpdVar = crVar.n;
        if (vpdVar == null) {
            TextView textView = crVar.O;
            if (textView != null) {
                textView.setText(string);
                return;
            }
            return;
        }
        jic jicVar = (jic) vpdVar.e;
        if (jicVar.g) {
            return;
        }
        Toolbar toolbar = jicVar.a;
        jicVar.h = string;
        if ((jicVar.b & 8) != 0) {
            toolbar.setTitle(string);
            if (jicVar.g) {
                m4d.m(toolbar.getRootView(), string);
            }
        }
    }

    @Override // kv2, android.app.Dialog
    public final void setContentView(View view) {
        cr crVar = (cr) c();
        crVar.k();
        ViewGroup viewGroup = (ViewGroup) crVar.N.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        crVar.h.a(crVar.f.getCallback());
    }

    @Override // kv2, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        cr crVar = (cr) c();
        crVar.k();
        ViewGroup viewGroup = (ViewGroup) crVar.N.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        crVar.h.a(crVar.f.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        cr crVar = (cr) c();
        crVar.r = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = crVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        vpd vpdVar = crVar.n;
        if (vpdVar != null) {
            jic jicVar = (jic) vpdVar.e;
            if (jicVar.g) {
                return;
            }
            Toolbar toolbar = jicVar.a;
            jicVar.h = charSequence;
            if ((jicVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (jicVar.g) {
                    m4d.m(toolbar.getRootView(), charSequence);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = crVar.O;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
