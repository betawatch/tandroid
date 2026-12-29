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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class os2 extends Dialog implements ha6, v3a {
    public ja6 a;
    public final cz b;
    public final b28 c;

    public os2(Context context, int i) {
        super(context, i);
        this.b = new cz(this);
        this.c = new b28(new wa2(this, (byte) 15));
    }

    public static final void b(os2 os2Var) {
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

    @Override // v3a
    public final aq g() {
        return (aq) this.b.d;
    }

    @Override // ha6
    public final ja6 m() {
        ja6 ja6Var = this.a;
        if (ja6Var != null) {
            return ja6Var;
        }
        ja6 ja6Var2 = new ja6(this);
        this.a = ja6Var2;
        return ja6Var2;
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
            b28 b28Var = this.c;
            b28Var.getClass();
            b28Var.e = onBackInvokedDispatcher;
            b28Var.b(b28Var.g);
        }
        this.b.g(bundle);
        ja6 ja6Var = this.a;
        if (ja6Var == null) {
            ja6Var = new ja6(this);
            this.a = ja6Var;
        }
        ja6Var.e(x96.ON_CREATE);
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
        ja6 ja6Var = this.a;
        if (ja6Var == null) {
            ja6Var = new ja6(this);
            this.a = ja6Var;
        }
        ja6Var.e(x96.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        ja6 ja6Var = this.a;
        if (ja6Var == null) {
            ja6Var = new ja6(this);
            this.a = ja6Var;
        }
        ja6Var.e(x96.ON_DESTROY);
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
