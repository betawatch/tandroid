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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class rq extends yq2 {
    public pq d;
    public final qq e;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r2v2, types: [qq] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rq(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, r2);
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        this.e = new b16() { // from class: qq
            @Override // b16
            public final boolean i(KeyEvent keyEvent) {
                return rq.this.d(keyEvent);
            }
        };
        dq c = c();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((pq) c).g0 = i;
        c.a();
    }

    @Override // yq2, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        pq pqVar = (pq) c();
        pqVar.l();
        ((ViewGroup) pqVar.N.findViewById(android.R.id.content)).addView(view, layoutParams);
        pqVar.h.a(pqVar.f.getCallback());
    }

    public final dq c() {
        pq pqVar = this.d;
        if (pqVar != null) {
            return pqVar;
        }
        int i = dq.a;
        pq pqVar2 = new pq(this, this);
        this.d = pqVar2;
        return pqVar2;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        pq pqVar = (pq) c();
        rq rqVar = pqVar.d;
        if (pqVar.l0) {
            pqVar.f.getDecorView().removeCallbacks(pqVar.n0);
        }
        pqVar.d0 = true;
        if (pqVar.f0 != -100) {
            rq rqVar2 = pqVar.d;
        }
        pq.u0.remove(pqVar.d.getClass().getName());
        lq lqVar = pqVar.j0;
        if (lqVar != null) {
            lqVar.c();
        }
        lq lqVar2 = pqVar.k0;
        if (lqVar2 != null) {
            lqVar2.c();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return y1i.a(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        pq pqVar = (pq) c();
        pqVar.l();
        return pqVar.f.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        pq pqVar = (pq) c();
        if (pqVar.n != null) {
            pqVar.r().getClass();
            pqVar.s(0);
        }
    }

    @Override // yq2, android.app.Dialog
    public void onCreate(Bundle bundle) {
        pq pqVar = (pq) c();
        LayoutInflater from = LayoutInflater.from(pqVar.e);
        if (from.getFactory() == null) {
            from.setFactory2(pqVar);
        } else if (!(from.getFactory2() instanceof pq)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        c().a();
    }

    @Override // yq2, android.app.Dialog
    public final void onStop() {
        asf asfVar;
        super.onStop();
        uag r = ((pq) c()).r();
        if (r == null || (asfVar = r.s) == null) {
            return;
        }
        asfVar.a();
    }

    @Override // yq2, android.app.Dialog
    public final void setContentView(int i) {
        pq pqVar = (pq) c();
        pqVar.l();
        ViewGroup viewGroup = (ViewGroup) pqVar.N.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(pqVar.e).inflate(i, viewGroup);
        pqVar.h.a(pqVar.f.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        dq c = c();
        String string = getContext().getString(i);
        pq pqVar = (pq) c;
        pqVar.r = string;
        ActionBarOverlayLayout actionBarOverlayLayout = pqVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        uag uagVar = pqVar.n;
        if (uagVar == null) {
            TextView textView = pqVar.O;
            if (textView != null) {
                textView.setText(string);
                return;
            }
            return;
        }
        j4f j4fVar = (j4f) uagVar.e;
        if (j4fVar.g) {
            return;
        }
        Toolbar toolbar = j4fVar.a;
        j4fVar.h = string;
        if ((j4fVar.b & 8) != 0) {
            toolbar.setTitle(string);
            if (j4fVar.g) {
                fqf.m(toolbar.getRootView(), string);
            }
        }
    }

    @Override // yq2, android.app.Dialog
    public final void setContentView(View view) {
        pq pqVar = (pq) c();
        pqVar.l();
        ViewGroup viewGroup = (ViewGroup) pqVar.N.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        pqVar.h.a(pqVar.f.getCallback());
    }

    @Override // yq2, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        pq pqVar = (pq) c();
        pqVar.l();
        ViewGroup viewGroup = (ViewGroup) pqVar.N.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        pqVar.h.a(pqVar.f.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        pq pqVar = (pq) c();
        pqVar.r = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = pqVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        uag uagVar = pqVar.n;
        if (uagVar != null) {
            j4f j4fVar = (j4f) uagVar.e;
            if (j4fVar.g) {
                return;
            }
            Toolbar toolbar = j4fVar.a;
            j4fVar.h = charSequence;
            if ((j4fVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (j4fVar.g) {
                    fqf.m(toolbar.getRootView(), charSequence);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = pqVar.O;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
