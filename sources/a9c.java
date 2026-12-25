// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a9c extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ y9c c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9c(y9c y9cVar, Context context, int i, Rect rect) {
        super(context);
        this.c = y9cVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        y9c y9cVar = this.c;
        Drawable drawable = y9cVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(y9cVar.a0.getLeft() - rect.left, 0, y9cVar.a0.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        y9cVar.r.draw(canvas);
    }
}
