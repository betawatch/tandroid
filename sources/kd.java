// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kd implements qu7, ooa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ kd(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        x6d x6dVar = a7dVar.a;
        if (i >= 30) {
            os5 f = x6dVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(x6dVar.i().a, x6dVar.i().b, x6dVar.i().c, x6dVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + hl.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return a7dVar;
    }

    @Override // ooa
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                ra9 ra9Var = (ra9) recyclerView;
                uk0.a(ra9Var, canvas, rectF, ra9Var, frameLayout);
                break;
            default:
                ra9 ra9Var2 = (ra9) recyclerView;
                uk0.a(ra9Var2, canvas, rectF, ra9Var2, frameLayout);
                break;
        }
    }
}
