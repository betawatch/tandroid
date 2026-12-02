// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class fz7 extends TextView {
    public final /* synthetic */ gz7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz7(gz7 gz7Var, Context context, int i) {
        super(context);
        this.a = gz7Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        gz7 gz7Var = this.a;
        if (gz7Var.e.getAdapter() instanceof q24) {
            ((q24) gz7Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        gz7 gz7Var = this.a;
        if (background != null) {
            etb.F1(background, gz7Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(gz7Var.b(z ? 0.8f : 0.6f));
    }
}
