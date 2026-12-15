// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe implements wz7, hua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ fe(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // hua
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                eg9 eg9Var = (eg9) recyclerView;
                em0.a(eg9Var, canvas, rectF, eg9Var, frameLayout);
                break;
            default:
                eg9 eg9Var2 = (eg9) recyclerView;
                em0.a(eg9Var2, canvas, rectF, eg9Var2, frameLayout);
                break;
        }
    }

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        mdd mddVar = pddVar.a;
        if (i >= 30) {
            vw5 f = mddVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(mddVar.i().a, mddVar.i().b, mddVar.i().c, mddVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + bm.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return pddVar;
    }
}
