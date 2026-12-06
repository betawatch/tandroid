// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class j18 extends TextView {
    public final /* synthetic */ k18 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j18(k18 k18Var, Context context, int i) {
        super(context);
        this.a = k18Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        k18 k18Var = this.a;
        if (k18Var.e.getAdapter() instanceof q34) {
            ((q34) k18Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        k18 k18Var = this.a;
        if (background != null) {
            svb.H1(background, k18Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(k18Var.b(z ? 0.8f : 0.6f));
    }
}
