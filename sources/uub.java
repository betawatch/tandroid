// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class uub extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ svb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uub(svb svbVar, Context context, int i, Rect rect) {
        super(context);
        this.c = svbVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        svb svbVar = this.c;
        Drawable drawable = svbVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(svbVar.X.getLeft() - rect.left, 0, svbVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        svbVar.r.draw(canvas);
    }
}
