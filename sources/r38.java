// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r38 extends TextView {
    public final /* synthetic */ s38 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r38(s38 s38Var, Context context, int i) {
        super(context);
        this.a = s38Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        s38 s38Var = this.a;
        if (s38Var.e.getAdapter() instanceof o44) {
            ((o44) s38Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        s38 s38Var = this.a;
        if (background != null) {
            aje.G1(background, s38Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(s38Var.b(z ? 0.8f : 0.6f));
    }
}
