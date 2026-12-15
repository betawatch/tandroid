// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class j38 extends TextView {
    public final /* synthetic */ k38 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j38(k38 k38Var, Context context, int i) {
        super(context);
        this.a = k38Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        k38 k38Var = this.a;
        if (k38Var.e.getAdapter() instanceof i44) {
            ((i44) k38Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        k38 k38Var = this.a;
        if (background != null) {
            cyb.F1(background, k38Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(k38Var.b(z ? 0.8f : 0.6f));
    }
}
