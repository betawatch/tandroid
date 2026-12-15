// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class d0c extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ a1c c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0c(a1c a1cVar, Context context, int i, Rect rect) {
        super(context);
        this.c = a1cVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a1c a1cVar = this.c;
        Drawable drawable = a1cVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(a1cVar.X.getLeft() - rect.left, 0, a1cVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        a1cVar.r.draw(canvas);
    }
}
