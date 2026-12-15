// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class arc implements View.OnApplyWindowInsetsListener {
    public edd a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ sz7 c;

    public arc(View view, sz7 sz7Var) {
        this.b = view;
        this.c = sz7Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        edd h = edd.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        sz7 sz7Var = this.c;
        if (i < 30) {
            brc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return sz7Var.r1(view, h).g();
            }
        }
        this.a = h;
        edd r1 = sz7Var.r1(view, h);
        if (i >= 30) {
            return r1.g();
        }
        WeakHashMap weakHashMap = jrc.a;
        zqc.c(view);
        return r1.g();
    }
}
