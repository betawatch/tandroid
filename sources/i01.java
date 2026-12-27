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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class i01 extends Dialog {
    public final u01 a;
    public final h01 b;
    public final g01 c;
    public final Paint d;
    public boolean e;

    public i01(u01 u01Var) {
        super(u01Var.d().getContext(), R.style.TransparentDialog);
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = u01Var;
        v01 d = u01Var.d();
        g01 g01Var = new g01(this, getContext());
        this.c = g01Var;
        paint.setColor(ord.v0(null, ord.U6, false));
        h01 h01Var = new h01(d);
        this.b = h01Var;
        setContentView(h01Var, new ViewGroup.LayoutParams(-1, -1));
        h01Var.addView(g01Var, tzg.e(-1, -2, 80));
        h01Var.setClipToPadding(false);
    }

    public static void a(u01 u01Var) {
        e T = LaunchActivity.T();
        if (T != null) {
            if (an.S1() || u01Var.i() || an.w1(T)) {
                i01 i01Var = new i01(u01Var);
                if (u01Var.k(i01Var)) {
                    h01 h01Var = i01Var.b;
                    View view = (View) h01Var.a;
                    an.F2(view);
                    h01Var.addView(view, tzg.e(-1, -1, e38.D1));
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
                mk4.g(e, true);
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
        an.m(attributes);
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        h01 h01Var = this.b;
        h01Var.setFitsSystemWindows(true);
        h01Var.setSystemUiVisibility(1792);
        h01Var.setPadding(0, 0, 0, 0);
        h01Var.setOnApplyWindowInsetsListener(new tu((byte) 1));
    }
}
