// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uz7 extends TextView {
    public final /* synthetic */ vz7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz7(vz7 vz7Var, Context context, int i) {
        super(context);
        this.a = vz7Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        vz7 vz7Var = this.a;
        if (vz7Var.e.getAdapter() instanceof l34) {
            ((l34) vz7Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        vz7 vz7Var = this.a;
        if (background != null) {
            wtb.F1(background, vz7Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(vz7Var.b(z ? 0.8f : 0.6f));
    }
}
