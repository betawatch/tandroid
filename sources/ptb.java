// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ptb extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ nub c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ptb(nub nubVar, Context context, int i, Rect rect) {
        super(context);
        this.c = nubVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        nub nubVar = this.c;
        Drawable drawable = nubVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(nubVar.X.getLeft() - rect.left, 0, nubVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        nubVar.r.draw(canvas);
    }
}
