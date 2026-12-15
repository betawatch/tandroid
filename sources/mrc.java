// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class mrc implements View.OnApplyWindowInsetsListener {
    public rdd a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ yz7 c;

    public mrc(View view, yz7 yz7Var) {
        this.b = view;
        this.c = yz7Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        rdd h = rdd.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        yz7 yz7Var = this.c;
        if (i < 30) {
            nrc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return yz7Var.r1(view, h).g();
            }
        }
        this.a = h;
        rdd r1 = yz7Var.r1(view, h);
        if (i >= 30) {
            return r1.g();
        }
        WeakHashMap weakHashMap = vrc.a;
        lrc.c(view);
        return r1.g();
    }
}
