// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ovb extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ mwb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ovb(mwb mwbVar, Context context, int i, Rect rect) {
        super(context);
        this.c = mwbVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        mwb mwbVar = this.c;
        Drawable drawable = mwbVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(mwbVar.X.getLeft() - rect.left, 0, mwbVar.X.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        mwbVar.r.draw(canvas);
    }
}
