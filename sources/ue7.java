// default package

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ue7 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, mf7 {
    public te7 a;
    public ef b;
    public kk6 c;

    @Override // mf7
    public final boolean E0(te7 te7Var) {
        return false;
    }

    @Override // mf7
    public final void e(te7 te7Var, boolean z) {
        ef efVar;
        if ((z || te7Var == this.a) && (efVar = this.b) != null) {
            efVar.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        te7 te7Var = this.a;
        kk6 kk6Var = this.c;
        jk6 jk6Var = kk6Var.f;
        if (jk6Var == null) {
            jk6Var = new jk6(kk6Var);
            kk6Var.f = jk6Var;
        }
        te7Var.q(jk6Var.getItem(i), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.c.e(this.a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        te7 te7Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                te7Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return te7Var.performShortcut(i, keyEvent, 0);
    }
}
