// default package

import android.app.Dialog;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sy0 extends Dialog {
    public final ez0 a;
    public final ry0 b;
    public final qy0 c;
    public final Paint d;
    public boolean e;

    public sy0(ez0 ez0Var) {
        super(ez0Var.d().getContext(), R.style.TransparentDialog);
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = ez0Var;
        fz0 d = ez0Var.d();
        qy0 qy0Var = new qy0(this, getContext());
        this.c = qy0Var;
        paint.setColor(eve.v0(null, eve.U6, false));
        ry0 ry0Var = new ry0(d);
        this.b = ry0Var;
        setContentView(ry0Var, new ViewGroup.LayoutParams(-1, -1));
        ry0Var.addView(qy0Var, f2i.e(-1, -2, 80));
        ry0Var.setClipToPadding(false);
    }

    public static void a(ez0 ez0Var) {
        e T = LaunchActivity.T();
        if (T != null) {
            if (pm.S1() || ez0Var.f() || pm.w1(T)) {
                sy0 sy0Var = new sy0(ez0Var);
                if (ez0Var.k(sy0Var)) {
                    ry0 ry0Var = sy0Var.b;
                    View view = (View) ry0Var.a;
                    pm.F2(view);
                    ry0Var.addView(view, f2i.e(-1, -1, jq7.D1));
                }
            }
        }
    }

    public static /* synthetic */ WindowInsets c(View view, WindowInsets windowInsets) {
        WindowInsets windowInsets2;
        view.setPadding(0, 0, 0, windowInsets.getSystemWindowInsetBottom());
        if (Build.VERSION.SDK_INT < 30) {
            return windowInsets.consumeSystemWindowInsets();
        }
        windowInsets2 = WindowInsets.CONSUMED;
        return windowInsets2;
    }

    public final void b() {
        this.a.k(null);
        if (this.e) {
            this.e = false;
            try {
                super.dismiss();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        this.a.a(false);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (Build.VERSION.SDK_INT >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        window.setWindowAnimations(R.style.DialogNoAnimation);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        attributes.flags &= -3;
        attributes.softInputMode = 16;
        attributes.height = -1;
        pm.m(attributes);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        ry0 ry0Var = this.b;
        ry0Var.setFitsSystemWindows(true);
        ry0Var.setSystemUiVisibility(1792);
        ry0Var.setPadding(0, 0, 0, 0);
        ry0Var.setOnApplyWindowInsetsListener(new gu((byte) 1));
    }
}
