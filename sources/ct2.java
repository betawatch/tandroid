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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class ct2 extends Dialog implements y96, t2a {
    public aa6 a;
    public final oy b;
    public final e08 c;

    public ct2(Context context, int i) {
        super(context, i);
        this.b = new oy(this);
        this.c = new e08(new pe2(this, (byte) 13));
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

    @Override // t2a
    public final op g() {
        return (op) this.b.d;
    }

    @Override // y96
    public final aa6 m() {
        aa6 aa6Var = this.a;
        if (aa6Var != null) {
            return aa6Var;
        }
        aa6 aa6Var2 = new aa6(this);
        this.a = aa6Var2;
        return aa6Var2;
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
            e08 e08Var = this.c;
            e08Var.getClass();
            e08Var.e = onBackInvokedDispatcher;
            e08Var.b(e08Var.g);
        }
        this.b.g(bundle);
        aa6 aa6Var = this.a;
        if (aa6Var == null) {
            aa6Var = new aa6(this);
            this.a = aa6Var;
        }
        aa6Var.e(o96.ON_CREATE);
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
        aa6 aa6Var = this.a;
        if (aa6Var == null) {
            aa6Var = new aa6(this);
            this.a = aa6Var;
        }
        aa6Var.e(o96.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        aa6 aa6Var = this.a;
        if (aa6Var == null) {
            aa6Var = new aa6(this);
            this.a = aa6Var;
        }
        aa6Var.e(o96.ON_DESTROY);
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
