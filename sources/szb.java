// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class szb extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ p0c c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public szb(p0c p0cVar, Context context, int i, Rect rect) {
        super(context);
        this.c = p0cVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        p0c p0cVar = this.c;
        Drawable drawable = p0cVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(p0cVar.X.getLeft() - rect.left, 0, p0cVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        p0cVar.r.draw(canvas);
    }
}
