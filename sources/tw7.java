// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tw7 extends TextView {
    public final /* synthetic */ uw7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tw7(uw7 uw7Var, Context context, int i) {
        super(context);
        this.a = uw7Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        uw7 uw7Var = this.a;
        if (uw7Var.e.getAdapter() instanceof r14) {
            ((r14) uw7Var.e.getAdapter()).getClass();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setSelected(boolean z) {
        super.setSelected(z);
        Drawable background = getBackground();
        uw7 uw7Var = this.a;
        if (background != null) {
            pqb.F1(background, uw7Var.b(z ? 0.1f : 0.05f), true);
        }
        setTextColor(uw7Var.b(z ? 0.8f : 0.6f));
    }
}
