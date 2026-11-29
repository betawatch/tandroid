// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dx7 extends TextView {
    public final /* synthetic */ ex7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx7(ex7 ex7Var, Context context, int i) {
        super(context);
        this.a = ex7Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ex7 ex7Var = this.a;
        if (ex7Var.e.getAdapter() instanceof n24) {
            ((n24) ex7Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        ex7 ex7Var = this.a;
        if (background != null) {
            brb.F1(background, ex7Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(ex7Var.b(z ? 0.8f : 0.6f));
    }
}
