// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe implements sz7, dua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ fe(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // dua
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                ag9 ag9Var = (ag9) recyclerView;
                em0.a(ag9Var, canvas, rectF, ag9Var, frameLayout);
                break;
            default:
                ag9 ag9Var2 = (ag9) recyclerView;
                em0.a(ag9Var2, canvas, rectF, ag9Var2, frameLayout);
                break;
        }
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        bdd bddVar = eddVar.a;
        if (i >= 30) {
            sw5 f = bddVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(bddVar.i().a, bddVar.i().b, bddVar.i().c, bddVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + bm.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return eddVar;
    }
}
