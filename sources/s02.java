// default package

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s02 extends yr0 {
    public boolean s;
    public final /* synthetic */ ChatActivityEnterView w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s02(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.w = chatActivityEnterView;
        this.a = null;
        Paint paint = new Paint(1);
        this.d = paint;
        this.f = true;
        this.b = new gh9((byte) 3);
        ew ewVar = new ew((byte) 1, context, (Object) this);
        this.c = ewVar;
        ewVar.setOverScrollMode(2);
        ewVar.setClipToPadding(false);
        ewVar.setClipToOutline(true);
        ewVar.l(new x(this, (byte) 8));
        addView(ewVar);
        paint.setColor(d7c.v0(null, d7c.rj, false));
        ho0 ho0Var = this.r;
        if (ho0Var != null) {
            ho0Var.updateColors();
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
