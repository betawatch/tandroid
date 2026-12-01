// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class gmc implements View.OnApplyWindowInsetsListener {
    public f8d a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ vv7 c;

    public gmc(View view, vv7 vv7Var) {
        this.b = view;
        this.c = vv7Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        f8d h = f8d.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        vv7 vv7Var = this.c;
        if (i < 30) {
            hmc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return vv7Var.q0(view, h).g();
            }
        }
        this.a = h;
        f8d q0 = vv7Var.q0(view, h);
        if (i >= 30) {
            return q0.g();
        }
        WeakHashMap weakHashMap = pmc.a;
        fmc.c(view);
        return q0.g();
    }
}
