// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ay7 extends TextView {
    public final /* synthetic */ by7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ay7(by7 by7Var, Context context, int i) {
        super(context);
        this.a = by7Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        by7 by7Var = this.a;
        if (by7Var.e.getAdapter() instanceof u14) {
            ((u14) by7Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        by7 by7Var = this.a;
        if (background != null) {
            xrb.F1(background, by7Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(by7Var.b(z ? 0.8f : 0.6f));
    }
}
