// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p28 extends TextView {
    public final /* synthetic */ q28 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p28(q28 q28Var, Context context, int i) {
        super(context);
        this.a = q28Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        q28 q28Var = this.a;
        if (q28Var.e.getAdapter() instanceof u34) {
            ((u34) q28Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        q28 q28Var = this.a;
        if (background != null) {
            nwb.H1(background, q28Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(q28Var.b(z ? 0.8f : 0.6f));
    }
}
