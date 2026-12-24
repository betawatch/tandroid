// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class m2c extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ k3c c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2c(k3c k3cVar, Context context, int i, Rect rect) {
        super(context);
        this.c = k3cVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        k3c k3cVar = this.c;
        Drawable drawable = k3cVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(k3cVar.X.getLeft() - rect.left, 0, k3cVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        k3cVar.r.draw(canvas);
    }
}
