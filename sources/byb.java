// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class byb extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ zyb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public byb(zyb zybVar, Context context, int i, Rect rect) {
        super(context);
        this.c = zybVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        zyb zybVar = this.c;
        Drawable drawable = zybVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(zybVar.X.getLeft() - rect.left, 0, zybVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        zybVar.r.draw(canvas);
    }
}
