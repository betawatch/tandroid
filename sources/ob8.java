// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ob8 extends TextView {
    public final /* synthetic */ pb8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob8(pb8 pb8Var, Context context, int i) {
        super(context);
        this.a = pb8Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        pb8 pb8Var = this.a;
        if (pb8Var.e.getAdapter() instanceof j84) {
            ((j84) pb8Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        pb8 pb8Var = this.a;
        if (background != null) {
            l8c.G1(background, pb8Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(pb8Var.b(z ? 0.8f : 0.6f));
    }
}
