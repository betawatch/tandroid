// default package

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gx1 extends lq0 {
    public boolean s;
    public final /* synthetic */ ChatActivityEnterView w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.w = chatActivityEnterView;
        this.a = null;
        Paint paint = new Paint(1);
        this.d = paint;
        this.f = true;
        this.b = new a29((byte) 4);
        pv pvVar = new pv((byte) 1, context, (Object) this);
        this.c = pvVar;
        pvVar.setOverScrollMode(2);
        pvVar.setClipToPadding(false);
        pvVar.setClipToOutline(true);
        pvVar.l(new x(this, (byte) 8));
        addView(pvVar);
        paint.setColor(eve.v0(null, eve.rj, false));
        zm0 zm0Var = this.r;
        if (zm0Var != null) {
            zm0Var.updateColors();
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
        this.w.C2();
    }
}
