// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ckc implements View.OnApplyWindowInsetsListener {
    public t5d a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ st7 c;

    public ckc(View view, st7 st7Var) {
        this.b = view;
        this.c = st7Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        t5d h = t5d.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        st7 st7Var = this.c;
        if (i < 30) {
            dkc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return st7Var.R(view, h).g();
            }
        }
        this.a = h;
        t5d R = st7Var.R(view, h);
        if (i >= 30) {
            return R.g();
        }
        WeakHashMap weakHashMap = lkc.a;
        bkc.c(view);
        return R.g();
    }
}
