// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jne implements View.OnApplyWindowInsetsListener {
    public w9f a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ s78 c;

    public jne(View view, s78 s78Var) {
        this.b = view;
        this.c = s78Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        w9f h = w9f.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        s78 s78Var = this.c;
        if (i < 30) {
            kne.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return s78Var.D1(view, h).g();
            }
        }
        this.a = h;
        w9f D1 = s78Var.D1(view, h);
        if (i >= 30) {
            return D1.g();
        }
        WeakHashMap weakHashMap = sne.a;
        ine.c(view);
        return D1.g();
    }
}
