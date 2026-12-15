// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class k38 extends TextView {
    public final /* synthetic */ l38 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k38(l38 l38Var, Context context, int i) {
        super(context);
        this.a = l38Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        l38 l38Var = this.a;
        if (l38Var.e.getAdapter() instanceof j44) {
            ((j44) l38Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        l38 l38Var = this.a;
        if (background != null) {
            eyb.F1(background, l38Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(l38Var.b(z ? 0.8f : 0.6f));
    }
}
