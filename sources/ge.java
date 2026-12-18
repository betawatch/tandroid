// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge implements i68, d2b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ ge(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        znd zndVar = codVar.a;
        if (i >= 30) {
            u16 f = zndVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(zndVar.i().a, zndVar.i().b, zndVar.i().c, zndVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + cm.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return codVar;
    }

    @Override // d2b
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                bn9 bn9Var = (bn9) recyclerView;
                um0.a(bn9Var, canvas, rectF, bn9Var, frameLayout);
                break;
            default:
                bn9 bn9Var2 = (bn9) recyclerView;
                um0.a(bn9Var2, canvas, rectF, bn9Var2, frameLayout);
                break;
        }
    }
}
