// default package

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qjc implements View.OnApplyWindowInsetsListener {
    public i5d a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ it7 c;

    public qjc(View view, it7 it7Var) {
        this.b = view;
        this.c = it7Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        i5d h = i5d.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        it7 it7Var = this.c;
        if (i < 30) {
            rjc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return it7Var.S(view, h).g();
            }
        }
        this.a = h;
        i5d S = it7Var.S(view, h);
        if (i >= 30) {
            return S.g();
        }
        WeakHashMap weakHashMap = zjc.a;
        pjc.c(view);
        return S.g();
    }
}
