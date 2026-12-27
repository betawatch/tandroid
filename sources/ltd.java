// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ltd extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ jud c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ltd(jud judVar, Context context, int i, Rect rect) {
        super(context);
        this.c = judVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        jud judVar = this.c;
        Drawable drawable = judVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(judVar.a0.getLeft() - rect.left, 0, judVar.a0.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        judVar.r.draw(canvas);
    }
}
