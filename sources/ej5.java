// default package

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ej5 extends pn9 {
    public final /* synthetic */ nl5 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej5(nl5 nl5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.i3 = nl5Var;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        sl5 sl5Var = (sl5) view;
        nl5 nl5Var = this.i3;
        wk5 wk5Var = nl5Var.I1;
        ij5 ij5Var = nl5Var.S3;
        if (ij5Var.r == null && !nl5Var.C4.k()) {
            sl5Var.setAlpha(1.0f);
            sl5Var.setTranslationX(0.0f);
            sl5Var.setTranslationY(0.0f);
        }
        ej5 ej5Var = nl5Var.d4;
        sl5Var.getClass();
        ej5Var.getClass();
        if (RecyclerView.U(sl5Var) == -1 && sl5Var.getRenderer() != null) {
            return true;
        }
        if (sl5Var.getTranslationY() == 0.0f || sl5Var.getRenderer() == null || sl5Var.getRenderer().c == null) {
            return super.drawChild(canvas, view, j);
        }
        float top = wk5Var.getTop() - getTop();
        float measuredHeight = wk5Var.getMeasuredHeight() + top;
        float f = ij5Var.c;
        canvas.save();
        float f2 = 1.0f - f;
        canvas.clipRect(0.0f, top * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
