// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class h8c extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ f9c c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8c(f9c f9cVar, Context context, int i, Rect rect) {
        super(context);
        this.c = f9cVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        f9c f9cVar = this.c;
        Drawable drawable = f9cVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(f9cVar.a0.getLeft() - rect.left, 0, f9cVar.a0.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        f9cVar.r.draw(canvas);
    }
}
