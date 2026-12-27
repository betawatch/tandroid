// default package

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class n02 extends ur0 {
    public boolean s;
    public final /* synthetic */ ChatActivityEnterView w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n02(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.w = chatActivityEnterView;
        this.a = null;
        Paint paint = new Paint(1);
        this.d = paint;
        this.f = true;
        this.b = new ai9((byte) 3);
        cw cwVar = new cw((byte) 1, context, (Object) this);
        this.c = cwVar;
        cwVar.setOverScrollMode(2);
        cwVar.setClipToPadding(false);
        cwVar.setClipToOutline(true);
        cwVar.l(new x(this, (byte) 8));
        addView(cwVar);
        paint.setColor(ord.v0(null, ord.rj, false));
        eo0 eo0Var = this.r;
        if (eo0Var != null) {
            eo0Var.updateColors();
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
        float f = ChatActivityEnterView.s9;
        this.w.B2();
    }
}
