// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c18 extends TextView {
    public final /* synthetic */ d18 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c18(d18 d18Var, Context context, int i) {
        super(context);
        this.a = d18Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d18 d18Var = this.a;
        if (d18Var.e.getAdapter() instanceof m34) {
            ((m34) d18Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        d18 d18Var = this.a;
        if (background != null) {
            lvb.F1(background, d18Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(d18Var.b(z ? 0.8f : 0.6f));
    }
}
