// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class usb extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ stb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public usb(stb stbVar, Context context, int i, Rect rect) {
        super(context);
        this.c = stbVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        stb stbVar = this.c;
        Drawable drawable = stbVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(stbVar.X.getLeft() - rect.left, 0, stbVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        stbVar.r.draw(canvas);
    }
}
