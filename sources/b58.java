// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class b58 extends TextView {
    public final /* synthetic */ c58 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b58(c58 c58Var, Context context, int i) {
        super(context);
        this.a = c58Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        c58 c58Var = this.a;
        if (c58Var.e.getAdapter() instanceof h44) {
            ((h44) c58Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        c58 c58Var = this.a;
        if (background != null) {
            p0c.F1(background, c58Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(c58Var.b(z ? 0.8f : 0.6f));
    }
}
