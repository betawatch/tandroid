// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rd implements kw7, lqa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ rd(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // lqa
    public final void d(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                lc9 lc9Var = (lc9) recyclerView;
                rl0.a(lc9Var, canvas, rectF, lc9Var, frameLayout);
                break;
            default:
                lc9 lc9Var2 = (lc9) recyclerView;
                rl0.a(lc9Var2, canvas, rectF, lc9Var2, frameLayout);
                break;
        }
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        a9d a9dVar = d9dVar.a;
        if (i >= 30) {
            eu5 f = a9dVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(a9dVar.i().a, a9dVar.i().b, a9dVar.i().c, a9dVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + ol.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return d9dVar;
    }
}
