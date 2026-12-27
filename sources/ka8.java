// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ka8 extends TextView {
    public final /* synthetic */ la8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka8(la8 la8Var, Context context, int i) {
        super(context);
        this.a = la8Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        la8 la8Var = this.a;
        if (la8Var.e.getAdapter() instanceof c84) {
            ((c84) la8Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        la8 la8Var = this.a;
        if (background != null) {
            fqd.G1(background, la8Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(la8Var.b(z ? 0.8f : 0.6f));
    }
}
