// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kb8 extends TextView {
    public final /* synthetic */ lb8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb8(lb8 lb8Var, Context context, int i) {
        super(context);
        this.a = lb8Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        lb8 lb8Var = this.a;
        if (lb8Var.e.getAdapter() instanceof d84) {
            ((d84) lb8Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        lb8 lb8Var = this.a;
        if (background != null) {
            ord.G1(background, lb8Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(lb8Var.b(z ? 0.8f : 0.6f));
    }
}
