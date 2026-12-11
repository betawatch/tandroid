// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class d28 extends TextView {
    public final /* synthetic */ e28 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d28(e28 e28Var, Context context, int i) {
        super(context);
        this.a = e28Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        e28 e28Var = this.a;
        if (e28Var.e.getAdapter() instanceof s34) {
            ((s34) e28Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        e28 e28Var = this.a;
        if (background != null) {
            jwb.H1(background, e28Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(e28Var.b(z ? 0.8f : 0.6f));
    }
}
