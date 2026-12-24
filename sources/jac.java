// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jac extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ hbc c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jac(hbc hbcVar, Context context, int i, Rect rect) {
        super(context);
        this.c = hbcVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        hbc hbcVar = this.c;
        Drawable drawable = hbcVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(hbcVar.a0.getLeft() - rect.left, 0, hbcVar.a0.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        hbcVar.r.draw(canvas);
    }
}
