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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class ur2 extends Dialog implements l66, oy9 {
    public n66 a;
    public final px b;
    public final cw7 c;

    public ur2(Context context, int i) {
        super(context, i);
        this.b = new px(this);
        this.c = new cw7(new od2(this, (byte) 13));
    }

    public static final void b(ur2 ur2Var) {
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

    @Override // oy9
    public final no g() {
        return (no) this.b.d;
    }

    @Override // l66
    public final n66 m() {
        n66 n66Var = this.a;
        if (n66Var != null) {
            return n66Var;
        }
        n66 n66Var2 = new n66(this);
        this.a = n66Var2;
        return n66Var2;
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
            cw7 cw7Var = this.c;
            cw7Var.getClass();
            cw7Var.e = onBackInvokedDispatcher;
            cw7Var.b(cw7Var.g);
        }
        this.b.g(bundle);
        n66 n66Var = this.a;
        if (n66Var == null) {
            n66Var = new n66(this);
            this.a = n66Var;
        }
        n66Var.e(b66.ON_CREATE);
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
        n66 n66Var = this.a;
        if (n66Var == null) {
            n66Var = new n66(this);
            this.a = n66Var;
        }
        n66Var.e(b66.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        n66 n66Var = this.a;
        if (n66Var == null) {
            n66Var = new n66(this);
            this.a = n66Var;
        }
        n66Var.e(b66.ON_DESTROY);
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
