// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class exb extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ cyb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public exb(cyb cybVar, Context context, int i, Rect rect) {
        super(context);
        this.c = cybVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        cyb cybVar = this.c;
        Drawable drawable = cybVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(cybVar.X.getLeft() - rect.left, 0, cybVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        cybVar.r.draw(canvas);
    }
}
