// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class d4d implements View.OnApplyWindowInsetsListener {
    public rqd a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ x78 c;

    public d4d(View view, x78 x78Var) {
        this.b = view;
        this.c = x78Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        rqd h = rqd.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        x78 x78Var = this.c;
        if (i < 30) {
            e4d.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return x78Var.A1(view, h).g();
            }
        }
        this.a = h;
        rqd A1 = x78Var.A1(view, h);
        if (i >= 30) {
            return A1.g();
        }
        WeakHashMap weakHashMap = m4d.a;
        c4d.c(view);
        return A1.g();
    }
}
