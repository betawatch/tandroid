// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff implements v68, k2b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ ff(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        e8f e8fVar = h8fVar.a;
        if (i >= 30) {
            r26 f = e8fVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(e8fVar.i().a, e8fVar.i().b, e8fVar.i().c, e8fVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + an.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return h8fVar;
    }

    @Override // k2b
    public final void c(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                pn9 pn9Var = (pn9) recyclerView;
                rn0.a(pn9Var, canvas, rectF, pn9Var, frameLayout);
                break;
            default:
                pn9 pn9Var2 = (pn9) recyclerView;
                rn0.a(pn9Var2, canvas, rectF, pn9Var2, frameLayout);
                break;
        }
    }
}
