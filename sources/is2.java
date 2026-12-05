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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class is2 extends Dialog implements p76, m0a {
    public r76 a;
    public final ey b;
    public final cy7 c;

    public is2(Context context, int i) {
        super(context, i);
        this.b = new ey(this);
        this.c = new cy7(new be2(this, (byte) 13));
    }

    public static final void b(is2 is2Var) {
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

    @Override // m0a
    public final bp g() {
        return (bp) this.b.d;
    }

    @Override // p76
    public final r76 m() {
        r76 r76Var = this.a;
        if (r76Var != null) {
            return r76Var;
        }
        r76 r76Var2 = new r76(this);
        this.a = r76Var2;
        return r76Var2;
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
            cy7 cy7Var = this.c;
            cy7Var.getClass();
            cy7Var.e = onBackInvokedDispatcher;
            cy7Var.b(cy7Var.g);
        }
        this.b.g(bundle);
        r76 r76Var = this.a;
        if (r76Var == null) {
            r76Var = new r76(this);
            this.a = r76Var;
        }
        r76Var.e(f76.ON_CREATE);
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
        r76 r76Var = this.a;
        if (r76Var == null) {
            r76Var = new r76(this);
            this.a = r76Var;
        }
        r76Var.e(f76.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        r76 r76Var = this.a;
        if (r76Var == null) {
            r76Var = new r76(this);
            this.a = r76Var;
        }
        r76Var.e(f76.ON_DESTROY);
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
