// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe implements gz7, bta {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ fe(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // bta
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                hf9 hf9Var = (hf9) recyclerView;
                dm0.a(hf9Var, canvas, rectF, hf9Var, frameLayout);
                break;
            default:
                hf9 hf9Var2 = (hf9) recyclerView;
                dm0.a(hf9Var2, canvas, rectF, hf9Var2, frameLayout);
                break;
        }
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        pbd pbdVar = sbdVar.a;
        if (i >= 30) {
            yv5 f = pbdVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(pbdVar.i().a, pbdVar.i().b, pbdVar.i().c, pbdVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + bm.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return sbdVar;
    }
}
