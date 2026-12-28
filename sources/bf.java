// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf implements c08, lsa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ bf(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // lsa
    public final void d(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                kf9 kf9Var = (kf9) recyclerView;
                vm0.a(kf9Var, canvas, rectF, kf9Var, frameLayout);
                break;
            default:
                kf9 kf9Var2 = (kf9) recyclerView;
                vm0.a(kf9Var2, canvas, rectF, kf9Var2, frameLayout);
                break;
        }
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        d0g d0gVar = g0gVar.a;
        if (i >= 30) {
            dx5 f = d0gVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(d0gVar.i().a, d0gVar.i().b, d0gVar.i().c, d0gVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + nm.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return g0gVar;
    }
}
