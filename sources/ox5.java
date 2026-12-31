// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ox5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ byte a0 = 1;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox5(wx5 wx5Var, Context context, wue wueVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, wueVar, context);
        this.b0 = wx5Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a0) {
            case 1:
                super.onAttachedToWindow();
                cf6.a((u8f) ((rlf) this.b0).k);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a0) {
            case 1:
                super.onDetachedFromWindow();
                cf6.m.remove((u8f) ((rlf) this.b0).k);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        switch (this.a0) {
            case 0:
                wx5 wx5Var = (wx5) this.b0;
                if (this == wx5Var.H && (i3 = wx5Var.p0) > 0) {
                    i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
                }
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox5(rlf rlfVar, ContextThemeWrapper contextThemeWrapper) {
        super(0, 0, null, contextThemeWrapper);
        this.b0 = rlfVar;
    }
}
