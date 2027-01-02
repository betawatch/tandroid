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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class cq2 extends Dialog implements r46, pt9 {
    public t46 a;
    public final xy b;
    public final dv7 c;

    public cq2(Context context, int i) {
        super(context, i);
        this.b = new xy(this);
        this.c = new dv7(new w82(this, (byte) 15));
    }

    public static final void b(cq2 cq2Var) {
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

    @Override // pt9
    public final cq g() {
        return (cq) this.b.d;
    }

    @Override // r46
    public final t46 m() {
        t46 t46Var = this.a;
        if (t46Var != null) {
            return t46Var;
        }
        t46 t46Var2 = new t46(this);
        this.a = t46Var2;
        return t46Var2;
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
            dv7 dv7Var = this.c;
            dv7Var.getClass();
            dv7Var.e = onBackInvokedDispatcher;
            dv7Var.b(dv7Var.g);
        }
        this.b.g(bundle);
        t46 t46Var = this.a;
        if (t46Var == null) {
            t46Var = new t46(this);
            this.a = t46Var;
        }
        t46Var.e(h46.ON_CREATE);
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
        t46 t46Var = this.a;
        if (t46Var == null) {
            t46Var = new t46(this);
            this.a = t46Var;
        }
        t46Var.e(h46.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        t46 t46Var = this.a;
        if (t46Var == null) {
            t46Var = new t46(this);
            this.a = t46Var;
        }
        t46Var.e(h46.ON_DESTROY);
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
