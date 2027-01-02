// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ky7 extends TextView {
    public final /* synthetic */ ly7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky7(ly7 ly7Var, Context context, int i) {
        super(context);
        this.a = ly7Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ly7 ly7Var = this.a;
        if (ly7Var.e.getAdapter() instanceof d14) {
            ((d14) ly7Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        ly7 ly7Var = this.a;
        if (background != null) {
            eve.G1(background, ly7Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(ly7Var.b(z ? 0.8f : 0.6f));
    }
}
