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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class cr extends cv2 {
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
        this.e = new ia6() { // from class: br
            @Override // ia6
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

    @Override // cv2, android.app.Dialog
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
        return lzg.a(this.e, getWindow().getDecorView(), this, keyEvent);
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

    @Override // cv2, android.app.Dialog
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

    @Override // cv2, android.app.Dialog
    public final void onStop() {
        lpe lpeVar;
        super.onStop();
        a9f p = ((ar) c()).p();
        if (p == null || (lpeVar = p.s) == null) {
            return;
        }
        lpeVar.a();
    }

    @Override // cv2, android.app.Dialog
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
        a9f a9fVar = arVar.n;
        if (a9fVar == null) {
            TextView textView = arVar.O;
            if (textView != null) {
                textView.setText(string);
                return;
            }
            return;
        }
        m1e m1eVar = (m1e) a9fVar.e;
        if (m1eVar.g) {
            return;
        }
        Toolbar toolbar = m1eVar.a;
        m1eVar.h = string;
        if ((m1eVar.b & 8) != 0) {
            toolbar.setTitle(string);
            if (m1eVar.g) {
                sne.m(toolbar.getRootView(), string);
            }
        }
    }

    @Override // cv2, android.app.Dialog
    public final void setContentView(View view) {
        ar arVar = (ar) c();
        arVar.k();
        ViewGroup viewGroup = (ViewGroup) arVar.N.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        arVar.h.a(arVar.f.getCallback());
    }

    @Override // cv2, android.app.Dialog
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
        a9f a9fVar = arVar.n;
        if (a9fVar != null) {
            m1e m1eVar = (m1e) a9fVar.e;
            if (m1eVar.g) {
                return;
            }
            Toolbar toolbar = m1eVar.a;
            m1eVar.h = charSequence;
            if ((m1eVar.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (m1eVar.g) {
                    sne.m(toolbar.getRootView(), charSequence);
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
