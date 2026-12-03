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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class pp extends hs2 {
    public np d;
    public final op e;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r2v2, types: [op] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pp(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, r2);
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        this.e = new k16() { // from class: op
            @Override // k16
            public final boolean i(KeyEvent keyEvent) {
                return pp.this.d(keyEvent);
            }
        };
        bp c = c();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((np) c).d0 = i;
        c.a();
    }

    @Override // hs2, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        np npVar = (np) c();
        npVar.k();
        ((ViewGroup) npVar.K.findViewById(android.R.id.content)).addView(view, layoutParams);
        npVar.h.a(npVar.f.getCallback());
    }

    public final bp c() {
        np npVar = this.d;
        if (npVar != null) {
            return npVar;
        }
        int i = bp.a;
        np npVar2 = new np(this, this);
        this.d = npVar2;
        return npVar2;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        np npVar = (np) c();
        pp ppVar = npVar.d;
        if (npVar.i0) {
            npVar.f.getDecorView().removeCallbacks(npVar.k0);
        }
        npVar.a0 = true;
        if (npVar.c0 != -100) {
            pp ppVar2 = npVar.d;
        }
        np.r0.remove(npVar.d.getClass().getName());
        jp jpVar = npVar.g0;
        if (jpVar != null) {
            jpVar.c();
        }
        jp jpVar2 = npVar.h0;
        if (jpVar2 != null) {
            jpVar2.c();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return qxe.a(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        np npVar = (np) c();
        npVar.k();
        return npVar.f.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        np npVar = (np) c();
        if (npVar.n != null) {
            npVar.p().getClass();
            npVar.q(0);
        }
    }

    @Override // hs2, android.app.Dialog
    public void onCreate(Bundle bundle) {
        np npVar = (np) c();
        LayoutInflater from = LayoutInflater.from(npVar.e);
        if (from.getFactory() == null) {
            from.setFactory2(npVar);
        } else if (!(from.getFactory2() instanceof np)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        c().a();
    }

    @Override // hs2, android.app.Dialog
    public final void onStop() {
        cpc cpcVar;
        super.onStop();
        h8d p = ((np) c()).p();
        if (p == null || (cpcVar = p.s) == null) {
            return;
        }
        cpcVar.a();
    }

    @Override // hs2, android.app.Dialog
    public final void setContentView(int i) {
        np npVar = (np) c();
        npVar.k();
        ViewGroup viewGroup = (ViewGroup) npVar.K.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(npVar.e).inflate(i, viewGroup);
        npVar.h.a(npVar.f.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        bp c = c();
        String string = getContext().getString(i);
        np npVar = (np) c;
        npVar.r = string;
        ActionBarOverlayLayout actionBarOverlayLayout = npVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        h8d h8dVar = npVar.n;
        if (h8dVar == null) {
            TextView textView = npVar.L;
            if (textView != null) {
                textView.setText(string);
                return;
            }
            return;
        }
        i3c i3cVar = (i3c) h8dVar.e;
        if (i3cVar.g) {
            return;
        }
        Toolbar toolbar = i3cVar.a;
        i3cVar.h = string;
        if ((i3cVar.b & 8) != 0) {
            toolbar.setTitle(string);
            if (i3cVar.g) {
                jnc.m(toolbar.getRootView(), string);
            }
        }
    }

    @Override // hs2, android.app.Dialog
    public final void setContentView(View view) {
        np npVar = (np) c();
        npVar.k();
        ViewGroup viewGroup = (ViewGroup) npVar.K.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        npVar.h.a(npVar.f.getCallback());
    }

    @Override // hs2, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        np npVar = (np) c();
        npVar.k();
        ViewGroup viewGroup = (ViewGroup) npVar.K.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        npVar.h.a(npVar.f.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        np npVar = (np) c();
        npVar.r = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = npVar.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        h8d h8dVar = npVar.n;
        if (h8dVar != null) {
            i3c i3cVar = (i3c) h8dVar.e;
            if (i3cVar.g) {
                return;
            }
            Toolbar toolbar = i3cVar.a;
            i3cVar.h = charSequence;
            if ((i3cVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (i3cVar.g) {
                    jnc.m(toolbar.getRootView(), charSequence);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = npVar.L;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
