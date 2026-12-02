// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jd implements vv7, wpa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ jd(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // wpa
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                ub9 ub9Var = (ub9) recyclerView;
                fl0.a(ub9Var, canvas, rectF, ub9Var, frameLayout);
                break;
            default:
                ub9 ub9Var2 = (ub9) recyclerView;
                fl0.a(ub9Var2, canvas, rectF, ub9Var2, frameLayout);
                break;
        }
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        c8d c8dVar = f8dVar.a;
        if (i >= 30) {
            kt5 f = c8dVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(c8dVar.i().a, c8dVar.i().b, c8dVar.i().c, c8dVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + gl.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return f8dVar;
    }
}
