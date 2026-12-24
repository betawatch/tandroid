// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class tuc implements View.OnApplyWindowInsetsListener {
    public bhd a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ l18 c;

    public tuc(View view, l18 l18Var) {
        this.b = view;
        this.c = l18Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        bhd h = bhd.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        l18 l18Var = this.c;
        if (i < 30) {
            uuc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return l18Var.N1(view, h).g();
            }
        }
        this.a = h;
        bhd N1 = l18Var.N1(view, h);
        if (i >= 30) {
            return N1.g();
        }
        WeakHashMap weakHashMap = cvc.a;
        suc.c(view);
        return N1.g();
    }
}
