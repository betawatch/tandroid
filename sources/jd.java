// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jd implements it7, hna {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ jd(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        f5d f5dVar = i5dVar.a;
        if (i >= 30) {
            lr5 f = f5dVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(f5dVar.i().a, f5dVar.i().b, f5dVar.i().c, f5dVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + gl.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return i5dVar;
    }

    @Override // hna
    public final void b(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                l99 l99Var = (l99) recyclerView;
                uk0.a(l99Var, canvas, rectF, l99Var, frameLayout);
                break;
            default:
                l99 l99Var2 = (l99) recyclerView;
                uk0.a(l99Var2, canvas, rectF, l99Var2, frameLayout);
                break;
        }
    }
}
