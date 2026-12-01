// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ez7 extends TextView {
    public final /* synthetic */ fz7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez7(fz7 fz7Var, Context context, int i) {
        super(context);
        this.a = fz7Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        fz7 fz7Var = this.a;
        if (fz7Var.e.getAdapter() instanceof r24) {
            ((r24) fz7Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        fz7 fz7Var = this.a;
        if (background != null) {
            ctb.F1(background, fz7Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(fz7Var.b(z ? 0.8f : 0.6f));
    }
}
