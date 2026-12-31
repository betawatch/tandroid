// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a18 extends TextView {
    public final /* synthetic */ b18 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a18(b18 b18Var, Context context, int i) {
        super(context);
        this.a = b18Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        b18 b18Var = this.a;
        if (b18Var.e.getAdapter() instanceof u24) {
            ((u24) b18Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        b18 b18Var = this.a;
        if (background != null) {
            ave.G1(background, b18Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(b18Var.b(z ? 0.8f : 0.6f));
    }
}
