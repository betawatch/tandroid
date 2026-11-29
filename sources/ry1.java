// default package

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ry1 extends aq0 {
    public boolean s;
    public final /* synthetic */ ChatActivityEnterView w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.w = chatActivityEnterView;
        this.a = null;
        Paint paint = new Paint(1);
        this.d = paint;
        this.f = true;
        this.b = new b39((byte) 3);
        fv fvVar = new fv((byte) 1, context, (Object) this);
        this.c = fvVar;
        fvVar.setOverScrollMode(2);
        fvVar.setClipToPadding(false);
        fvVar.setClipToOutline(true);
        fvVar.j(new y(this, (byte) 8));
        addView(fvVar);
        paint.setColor(brb.w0(null, brb.zj, false));
        jm0 jm0Var = this.r;
        if (jm0Var != null) {
            jm0Var.updateColors();
        }
        invalidate();
        setClipChildren(false);
        this.s = false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.s) {
            return;
        }
        this.s = true;
        this.w.y2();
    }
}
