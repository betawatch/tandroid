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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class cq extends qs2 {
    public aq d;
    public final bq e;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r2v2, types: [bq] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cq(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, r2);
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        this.e = new d36() { // from class: bq
            @Override // d36
            public final boolean i(KeyEvent keyEvent) {
                return cq.this.d(keyEvent);
            }
        };
        op c = c();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((aq) c).d0 = i;
        c.a();
    }

    @Override // qs2, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        aq aqVar = (aq) c();
        aqVar.k();
        ((ViewGroup) aqVar.K.findViewById(android.R.id.content)).addView(view, layoutParams);
        aqVar.h.a(aqVar.f.getCallback());
    }

    public final op c() {
        aq aqVar = this.d;
        if (aqVar != null) {
            return aqVar;
        }
        int i = op.a;
        aq aqVar2 = new aq(this, this);
        this.d = aqVar2;
        return aqVar2;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        aq aqVar = (aq) c();
        cq cqVar = aqVar.d;
        if (aqVar.i0) {
            aqVar.f.getDecorView().removeCallbacks(aqVar.k0);
        }
        aqVar.a0 = true;
        if (aqVar.c0 != -100) {
            cq cqVar2 = aqVar.d;
        }
        aq.r0.remove(aqVar.d.getClass().getName());
        wp wpVar = aqVar.g0;
        if (wpVar != null) {
            wpVar.c();
        }
        wp wpVar2 = aqVar.h0;
        if (wpVar2 != null) {
            wpVar2.c();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return a0f.a(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        aq aqVar = (aq) c();
        aqVar.k();
        return aqVar.f.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        aq aqVar = (aq) c();
        if (aqVar.n != null) {
            aqVar.p().getClass();
            aqVar.q(0);
        }
    }

    @Override // qs2, android.app.Dialog
    public void onCreate(Bundle bundle) {
        aq aqVar = (aq) c();
        LayoutInflater from = LayoutInflater.from(aqVar.e);
        if (from.getFactory() == null) {
            from.setFactory2(aqVar);
        } else if (!(from.getFactory2() instanceof aq)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        c().a();
    }

    @Override // qs2, android.app.Dialog
    public final void onStop() {
        irc ircVar;
        super.onStop();
        oad p = ((aq) c()).p();
        if (p == null || (ircVar = p.s) == null) {
            return;
        }
        ircVar.a();
    }

    @Override // qs2, android.app.Dialog
    public final void setContentView(int i) {
        aq aqVar = (aq) c();
        aqVar.k();
        ViewGroup viewGroup = (ViewGroup) aqVar.K.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(aqVar.e).inflate(i, viewGroup);
        aqVar.h.a(aqVar.f.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        op c = c();
        String string = getContext().getString(i);
        aq aqVar = (aq) c;
        aqVar.r = string;
        ActionBarOverlayLayout actionBarOverlayLayout = aqVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        oad oadVar = aqVar.n;
        if (oadVar == null) {
            TextView textView = aqVar.L;
            if (textView != null) {
                textView.setText(string);
                return;
            }
            return;
        }
        s5c s5cVar = (s5c) oadVar.e;
        if (s5cVar.g) {
            return;
        }
        Toolbar toolbar = s5cVar.a;
        s5cVar.h = string;
        if ((s5cVar.b & 8) != 0) {
            toolbar.setTitle(string);
            if (s5cVar.g) {
                qpc.m(toolbar.getRootView(), string);
            }
        }
    }

    @Override // qs2, android.app.Dialog
    public final void setContentView(View view) {
        aq aqVar = (aq) c();
        aqVar.k();
        ViewGroup viewGroup = (ViewGroup) aqVar.K.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        aqVar.h.a(aqVar.f.getCallback());
    }

    @Override // qs2, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        aq aqVar = (aq) c();
        aqVar.k();
        ViewGroup viewGroup = (ViewGroup) aqVar.K.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        aqVar.h.a(aqVar.f.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        aq aqVar = (aq) c();
        aqVar.r = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = aqVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        oad oadVar = aqVar.n;
        if (oadVar != null) {
            s5c s5cVar = (s5c) oadVar.e;
            if (s5cVar.g) {
                return;
            }
            Toolbar toolbar = s5cVar.a;
            s5cVar.h = charSequence;
            if ((s5cVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (s5cVar.g) {
                    qpc.m(toolbar.getRootView(), charSequence);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = aqVar.L;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
