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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class hs2 extends Dialog implements e76, ez9 {
    public g76 a;
    public final dy b;
    public final sw7 c;

    public hs2(Context context, int i) {
        super(context, i);
        this.b = new dy(this);
        this.c = new sw7(new be2(this, (byte) 13));
    }

    public static final void b(hs2 hs2Var) {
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

    @Override // ez9
    public final ap g() {
        return (ap) this.b.d;
    }

    @Override // e76
    public final g76 m() {
        g76 g76Var = this.a;
        if (g76Var != null) {
            return g76Var;
        }
        g76 g76Var2 = new g76(this);
        this.a = g76Var2;
        return g76Var2;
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
            sw7 sw7Var = this.c;
            sw7Var.getClass();
            sw7Var.e = onBackInvokedDispatcher;
            sw7Var.b(sw7Var.g);
        }
        this.b.g(bundle);
        g76 g76Var = this.a;
        if (g76Var == null) {
            g76Var = new g76(this);
            this.a = g76Var;
        }
        g76Var.e(u66.ON_CREATE);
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
        g76 g76Var = this.a;
        if (g76Var == null) {
            g76Var = new g76(this);
            this.a = g76Var;
        }
        g76Var.e(u66.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        g76 g76Var = this.a;
        if (g76Var == null) {
            g76Var = new g76(this);
            this.a = g76Var;
        }
        g76Var.e(u66.ON_DESTROY);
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
