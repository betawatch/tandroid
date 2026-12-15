// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class b0c extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ y0c c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0c(y0c y0cVar, Context context, int i, Rect rect) {
        super(context);
        this.c = y0cVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        y0c y0cVar = this.c;
        Drawable drawable = y0cVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(y0cVar.X.getLeft() - rect.left, 0, y0cVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        y0cVar.r.draw(canvas);
    }
}
