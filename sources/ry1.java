// default package

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ry1 extends hq0 {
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
        this.b = new mb9((byte) 3);
        cv cvVar = new cv((byte) 1, context, (Object) this);
        this.c = cvVar;
        cvVar.setOverScrollMode(2);
        cvVar.setClipToPadding(false);
        cvVar.setClipToOutline(true);
        cvVar.l(new y(this, (byte) 7));
        addView(cvVar);
        paint.setColor(p0c.v0(null, p0c.rj, false));
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.updateColors();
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
        this.w.t2();
    }
}
