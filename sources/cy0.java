// default package

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cy0 extends jy0 {
    public final /* synthetic */ ly0 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy0(ly0 ly0Var, Context context) {
        super(ly0Var, context);
        this.I = ly0Var;
    }

    @Override // jy0, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.I.T(canvas);
    }

    @Override // jy0, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        try {
            return super.drawChild(canvas, view, j);
        } catch (Exception e) {
            ef4.g(e, true);
            return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new oz((byte) 3));
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        ly0 ly0Var = this.I;
        ly0Var.f = null;
        ly0Var.c.requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }
}
