// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class eid extends FrameLayout {
    public final /* synthetic */ gid a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eid(gid gidVar, Context context) {
        super(context);
        this.a = gidVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(-getLeft(), -getTop());
        vhd vhdVar = this.a.j;
        vhdVar.c(canvas);
        canvas.restore();
        super.dispatchDraw(canvas);
        if (vhdVar.d()) {
            postInvalidateOnAnimation();
        }
    }
}
