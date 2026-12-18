// default package

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class hu2 extends Dialog implements ef6, kaa {
    public gf6 a;
    public final ty b;
    public final q68 c;

    public hu2(Context context, int i) {
        super(context, i);
        this.b = new ty(this);
        this.c = new q68(new og2(this, (byte) 12));
    }

    public static final void b(hu2 hu2Var) {
        super.onBackPressed();
    }

    public final void a() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        window3.getClass();
        View decorView3 = window3.getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        a();
        super.addContentView(view, layoutParams);
    }

    @Override // kaa
    public final pp g() {
        return (pp) this.b.d;
    }

    @Override // ef6
    public final gf6 m() {
        gf6 gf6Var = this.a;
        if (gf6Var != null) {
            return gf6Var;
        }
        gf6 gf6Var2 = new gf6(this);
        this.a = gf6Var2;
        return gf6Var2;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.c.a();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            q68 q68Var = this.c;
            q68Var.getClass();
            q68Var.e = onBackInvokedDispatcher;
            q68Var.b(q68Var.g);
        }
        this.b.g(bundle);
        gf6 gf6Var = this.a;
        if (gf6Var == null) {
            gf6Var = new gf6(this);
            this.a = gf6Var;
        }
        gf6Var.e(ue6.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        onSaveInstanceState.getClass();
        this.b.h(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        gf6 gf6Var = this.a;
        if (gf6Var == null) {
            gf6Var = new gf6(this);
            this.a = gf6Var;
        }
        gf6Var.e(ue6.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        gf6 gf6Var = this.a;
        if (gf6Var == null) {
            gf6Var = new gf6(this);
            this.a = gf6Var;
        }
        gf6Var.e(ue6.ON_DESTROY);
        this.a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        view.getClass();
        a();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        a();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        a();
        super.setContentView(view, layoutParams);
    }
}
