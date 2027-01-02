// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mv5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ byte a0 = 1;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mv5(uv5 uv5Var, Context context, ave aveVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, aveVar, context);
        this.b0 = uv5Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a0) {
            case 1:
                super.onAttachedToWindow();
                xc6.a((t9f) ((rlf) this.b0).k);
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
                xc6.m.remove((t9f) ((rlf) this.b0).k);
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
                uv5 uv5Var = (uv5) this.b0;
                if (this == uv5Var.H && (i3 = uv5Var.p0) > 0) {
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
    public mv5(rlf rlfVar, ContextThemeWrapper contextThemeWrapper) {
        super(0, 0, null, contextThemeWrapper);
        this.b0 = rlfVar;
    }
}
