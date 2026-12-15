// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class m38 extends TextView {
    public final /* synthetic */ n38 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m38(n38 n38Var, Context context, int i) {
        super(context);
        this.a = n38Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        n38 n38Var = this.a;
        if (n38Var.e.getAdapter() instanceof j44) {
            ((j44) n38Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        n38 n38Var = this.a;
        if (background != null) {
            gyb.F1(background, n38Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(n38Var.b(z ? 0.8f : 0.6f));
    }
}
