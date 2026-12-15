// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe implements yz7, jua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ fe(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // jua
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                gg9 gg9Var = (gg9) recyclerView;
                em0.a(gg9Var, canvas, rectF, gg9Var, frameLayout);
                break;
            default:
                gg9 gg9Var2 = (gg9) recyclerView;
                em0.a(gg9Var2, canvas, rectF, gg9Var2, frameLayout);
                break;
        }
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        odd oddVar = rddVar.a;
        if (i >= 30) {
            xw5 f = oddVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(oddVar.i().a, oddVar.i().b, oddVar.i().c, oddVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + bm.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return rddVar;
    }
}
