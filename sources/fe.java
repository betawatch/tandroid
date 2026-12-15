// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe implements vz7, gua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ fe(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // gua
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                dg9 dg9Var = (dg9) recyclerView;
                em0.a(dg9Var, canvas, rectF, dg9Var, frameLayout);
                break;
            default:
                dg9 dg9Var2 = (dg9) recyclerView;
                em0.a(dg9Var2, canvas, rectF, dg9Var2, frameLayout);
                break;
        }
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        kdd kddVar = nddVar.a;
        if (i >= 30) {
            uw5 f = kddVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(kddVar.i().a, kddVar.i().b, kddVar.i().c, kddVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + bm.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return nddVar;
    }
}
