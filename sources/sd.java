// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sd implements lw7, mqa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ sd(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // mqa
    public final void d(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                mc9 mc9Var = (mc9) recyclerView;
                sl0.a(mc9Var, canvas, rectF, mc9Var, frameLayout);
                break;
            default:
                mc9 mc9Var2 = (mc9) recyclerView;
                sl0.a(mc9Var2, canvas, rectF, mc9Var2, frameLayout);
                break;
        }
    }

    @Override // lw7
    public final d9d p0(View view, d9d d9dVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        a9d a9dVar = d9dVar.a;
        if (i >= 30) {
            gu5 f = a9dVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(a9dVar.i().a, a9dVar.i().b, a9dVar.i().c, a9dVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + pl.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return d9dVar;
    }
}
