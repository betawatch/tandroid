// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class bnc implements View.OnApplyWindowInsetsListener {
    public d9d a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ lw7 c;

    public bnc(View view, lw7 lw7Var) {
        this.b = view;
        this.c = lw7Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        d9d h = d9d.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        lw7 lw7Var = this.c;
        if (i < 30) {
            cnc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return lw7Var.p0(view, h).g();
            }
        }
        this.a = h;
        d9d p0 = lw7Var.p0(view, h);
        if (i >= 30) {
            return p0.g();
        }
        WeakHashMap weakHashMap = knc.a;
        anc.c(view);
        return p0.g();
    }
}
