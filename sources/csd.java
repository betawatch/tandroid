// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class csd extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ atd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csd(atd atdVar, Context context, int i, Rect rect) {
        super(context);
        this.c = atdVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        atd atdVar = this.c;
        Drawable drawable = atdVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(atdVar.a0.getLeft() - rect.left, 0, atdVar.a0.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        atdVar.r.draw(canvas);
    }
}
