// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sd implements ux7, sra {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ sd(FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = frameLayout;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        Rect rect = new Rect();
        int i = Build.VERSION.SDK_INT;
        qad qadVar = tadVar.a;
        if (i >= 30) {
            nu5 f = qadVar.f(527);
            rect.set(f.a, f.b, f.c, f.d);
        } else {
            rect.set(qadVar.i().a, qadVar.i().b, qadVar.i().c, qadVar.i().d);
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom + pl.n;
        FrameLayout frameLayout = this.b;
        frameLayout.setPadding(i2, i3, i4, i5);
        frameLayout.requestLayout();
        return tadVar;
    }

    @Override // sra
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        byte b = this.a;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 1:
                td9 td9Var = (td9) recyclerView;
                sl0.a(td9Var, canvas, rectF, td9Var, frameLayout);
                break;
            default:
                td9 td9Var2 = (td9) recyclerView;
                sl0.a(td9Var2, canvas, rectF, td9Var2, frameLayout);
                break;
        }
    }
}
