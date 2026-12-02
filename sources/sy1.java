// default package

import android.content.Context;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class sy1 extends xp0 {
    public boolean s;
    public final /* synthetic */ ChatActivityEnterView w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.w = chatActivityEnterView;
        this.a = null;
        Paint paint = new Paint(1);
        this.d = paint;
        this.f = true;
        this.b = new w59((byte) 3);
        ru ruVar = new ru((byte) 1, context, (Object) this);
        this.c = ruVar;
        ruVar.setOverScrollMode(2);
        ruVar.setClipToPadding(false);
        ruVar.setClipToOutline(true);
        ruVar.j(new y(this, (byte) 7));
        addView(ruVar);
        paint.setColor(xtb.w0(null, xtb.zj, false));
        gm0 gm0Var = this.r;
        if (gm0Var != null) {
            gm0Var.updateColors();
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
