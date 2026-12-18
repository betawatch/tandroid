// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class j64 extends FrameLayout {
    public final /* synthetic */ i84 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j64(i84 i84Var, Context context) {
        super(context);
        this.a = i84Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        i84 i84Var = this.a;
        o64 o64Var = i84Var.M;
        k54 k54Var = i84Var.c0;
        v64 v64Var = i84Var.T;
        if (view != v64Var && view != k54Var) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float y = o64Var.getY() + o64Var.getMeasuredHeight() + 1.0f;
        if (view == v64Var && k54Var != null) {
            y = Math.max(y, k54Var.getY() + k54Var.getMeasuredHeight() + 1.0f);
        }
        canvas.clipRect(0.0f, y - (cm.M(16.0f) * i84Var.b.e), getMeasuredWidth(), getMeasuredHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }
}
