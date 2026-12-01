// default package

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fy1 extends lp0 {
    public boolean s;
    public final /* synthetic */ ChatActivityEnterView w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.w = chatActivityEnterView;
        this.a = null;
        Paint paint = new Paint(1);
        this.d = paint;
        this.f = true;
        this.b = new c59((byte) 3);
        eu euVar = new eu((byte) 1, context, (Object) this);
        this.c = euVar;
        euVar.setOverScrollMode(2);
        euVar.setClipToPadding(false);
        euVar.setClipToOutline(true);
        euVar.j(new y(this, (byte) 7));
        addView(euVar);
        paint.setColor(ctb.w0(null, ctb.zj, false));
        ul0 ul0Var = this.r;
        if (ul0Var != null) {
            ul0Var.updateColors();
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
        this.w.u2();
    }
}
