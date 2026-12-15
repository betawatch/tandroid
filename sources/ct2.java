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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class ct2 extends Dialog implements v96, p2a {
    public x96 a;
    public final oy b;
    public final a08 c;

    public ct2(Context context, int i) {
        super(context, i);
        this.b = new oy(this);
        this.c = new a08(new pe2(this, (byte) 13));
    }

    public static final void b(ct2 ct2Var) {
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

    @Override // p2a
    public final op g() {
        return (op) this.b.d;
    }

    @Override // v96
    public final x96 m() {
        x96 x96Var = this.a;
        if (x96Var != null) {
            return x96Var;
        }
        x96 x96Var2 = new x96(this);
        this.a = x96Var2;
        return x96Var2;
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
            a08 a08Var = this.c;
            a08Var.getClass();
            a08Var.e = onBackInvokedDispatcher;
            a08Var.b(a08Var.g);
        }
        this.b.g(bundle);
        x96 x96Var = this.a;
        if (x96Var == null) {
            x96Var = new x96(this);
            this.a = x96Var;
        }
        x96Var.e(l96.ON_CREATE);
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
        x96 x96Var = this.a;
        if (x96Var == null) {
            x96Var = new x96(this);
            this.a = x96Var;
        }
        x96Var.e(l96.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        x96 x96Var = this.a;
        if (x96Var == null) {
            x96Var = new x96(this);
            this.a = x96Var;
        }
        x96Var.e(l96.ON_DESTROY);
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
