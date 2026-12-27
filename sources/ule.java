// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ule implements View.OnApplyWindowInsetsListener {
    public h8f a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ v68 c;

    public ule(View view, v68 v68Var) {
        this.b = view;
        this.c = v68Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        h8f h = h8f.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        v68 v68Var = this.c;
        if (i < 30) {
            vle.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return v68Var.C1(view, h).g();
            }
        }
        this.a = h;
        h8f C1 = v68Var.C1(view, h);
        if (i >= 30) {
            return C1.g();
        }
        WeakHashMap weakHashMap = dme.a;
        tle.c(view);
        return C1.g();
    }
}
