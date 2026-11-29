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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class sy0 extends Dialog {
    public final dz0 a;
    public final ry0 b;
    public final qy0 c;
    public final Paint d;
    public boolean e;

    public sy0(dz0 dz0Var) {
        super(dz0Var.d().getContext(), R.style.TransparentDialog);
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = dz0Var;
        ez0 d = dz0Var.d();
        qy0 qy0Var = new qy0(this, getContext());
        this.c = qy0Var;
        paint.setColor(brb.w0(null, brb.a7, false));
        ry0 ry0Var = new ry0(d);
        this.b = ry0Var;
        setContentView(ry0Var, new ViewGroup.LayoutParams(-1, -1));
        ry0Var.addView(qy0Var, dve.e(-1, -2, 80));
        ry0Var.setClipToPadding(false);
    }

    public static void a(dz0 dz0Var) {
        e S = LaunchActivity.S();
        if (S != null) {
            if (hm.O1() || dz0Var.h() || hm.s1(S)) {
                sy0 sy0Var = new sy0(dz0Var);
                if (dz0Var.k(sy0Var)) {
                    ry0 ry0Var = sy0Var.b;
                    View view = (View) ry0Var.a;
                    hm.B2(view);
                    ry0Var.addView(view, dve.e(-1, -1, op7.D1));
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
                fd4.g(e, true);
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
        hm.m(attributes);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        ry0 ry0Var = this.b;
        ry0Var.setFitsSystemWindows(true);
        ry0Var.setSystemUiVisibility(1792);
        ry0Var.setPadding(0, 0, 0, 0);
        ry0Var.setOnApplyWindowInsetsListener(new ut((byte) 1));
    }
}
