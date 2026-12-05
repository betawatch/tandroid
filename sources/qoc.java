// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qoc implements View.OnApplyWindowInsetsListener {
    public tad a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ ux7 c;

    public qoc(View view, ux7 ux7Var) {
        this.b = view;
        this.c = ux7Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        tad h = tad.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        ux7 ux7Var = this.c;
        if (i < 30) {
            roc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return ux7Var.A0(view, h).g();
            }
        }
        this.a = h;
        tad A0 = ux7Var.A0(view, h);
        if (i >= 30) {
            return A0.g();
        }
        WeakHashMap weakHashMap = zoc.a;
        poc.c(view);
        return A0.g();
    }
}
