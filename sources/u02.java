// default package

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u02 extends zr0 {
    public boolean s;
    public final /* synthetic */ ChatActivityEnterView w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u02(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.w = chatActivityEnterView;
        this.a = null;
        Paint paint = new Paint(1);
        this.d = paint;
        this.f = true;
        this.b = new gi9((byte) 3);
        ew ewVar = new ew((byte) 1, context, (Object) this);
        this.c = ewVar;
        ewVar.setOverScrollMode(2);
        ewVar.setClipToPadding(false);
        ewVar.setClipToOutline(true);
        ewVar.l(new x(this, (byte) 8));
        addView(ewVar);
        paint.setColor(l8c.v0(null, l8c.rj, false));
        io0 io0Var = this.r;
        if (io0Var != null) {
            io0Var.updateColors();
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
