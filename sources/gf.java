// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf implements a78, r2b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ gf(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // r2b
    public final void c(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                un9 un9Var = (un9) recyclerView;
                un0.a(un9Var, canvas, rectF, un9Var, frameLayout);
                break;
            default:
                un9 un9Var2 = (un9) recyclerView;
                un0.a(un9Var2, canvas, rectF, un9Var2, frameLayout);
                break;
        }
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        fpd fpdVar = ipdVar.a;
        if (i >= 30) {
            x26 f = fpdVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(fpdVar.i().a, fpdVar.i().b, fpdVar.i().c, fpdVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + cn.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return ipdVar;
    }
}
