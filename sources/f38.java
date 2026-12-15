// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class f38 extends TextView {
    public final /* synthetic */ g38 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f38(g38 g38Var, Context context, int i) {
        super(context);
        this.a = g38Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        g38 g38Var = this.a;
        if (g38Var.e.getAdapter() instanceof g44) {
            ((g44) g38Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        g38 g38Var = this.a;
        if (background != null) {
            vxb.F1(background, g38Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(g38Var.b(z ? 0.8f : 0.6f));
    }
}
