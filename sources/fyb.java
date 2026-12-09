// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fyb extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ dzb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fyb(dzb dzbVar, Context context, int i, Rect rect) {
        super(context);
        this.c = dzbVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        dzb dzbVar = this.c;
        Drawable drawable = dzbVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(dzbVar.X.getLeft() - rect.left, 0, dzbVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        dzbVar.r.draw(canvas);
    }
}
