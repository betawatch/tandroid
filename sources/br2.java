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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class br2 extends Dialog implements n56, mx9 {
    public p56 a;
    public final qx b;
    public final yu7 c;

    public br2(Context context, int i) {
        super(context, i);
        this.b = new qx(this);
        this.c = new yu7(new fe2(this, (byte) 11));
    }

    public static final void b(br2 br2Var) {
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

    @Override // mx9
    public final oo g() {
        return (oo) this.b.d;
    }

    @Override // n56
    public final p56 m() {
        p56 p56Var = this.a;
        if (p56Var != null) {
            return p56Var;
        }
        p56 p56Var2 = new p56(this);
        this.a = p56Var2;
        return p56Var2;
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
            yu7 yu7Var = this.c;
            yu7Var.getClass();
            yu7Var.e = onBackInvokedDispatcher;
            yu7Var.b(yu7Var.g);
        }
        this.b.g(bundle);
        p56 p56Var = this.a;
        if (p56Var == null) {
            p56Var = new p56(this);
            this.a = p56Var;
        }
        p56Var.e(d56.ON_CREATE);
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
        p56 p56Var = this.a;
        if (p56Var == null) {
            p56Var = new p56(this);
            this.a = p56Var;
        }
        p56Var.e(d56.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        p56 p56Var = this.a;
        if (p56Var == null) {
            p56Var = new p56(this);
            this.a = p56Var;
        }
        p56Var.e(d56.ON_DESTROY);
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
