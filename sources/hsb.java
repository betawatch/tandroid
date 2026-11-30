// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hsb extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ ftb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hsb(ftb ftbVar, Context context, int i, Rect rect) {
        super(context);
        this.c = ftbVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ftb ftbVar = this.c;
        Drawable drawable = ftbVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(ftbVar.X.getLeft() - rect.left, 0, ftbVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        ftbVar.r.draw(canvas);
    }
}
