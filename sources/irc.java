// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class irc implements View.OnApplyWindowInsetsListener {
    public ndd a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ vz7 c;

    public irc(View view, vz7 vz7Var) {
        this.b = view;
        this.c = vz7Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        ndd h = ndd.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        vz7 vz7Var = this.c;
        if (i < 30) {
            jrc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return vz7Var.r1(view, h).g();
            }
        }
        this.a = h;
        ndd r1 = vz7Var.r1(view, h);
        if (i >= 30) {
            return r1.g();
        }
        WeakHashMap weakHashMap = rrc.a;
        hrc.c(view);
        return r1.g();
    }
}
