// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fv2 extends tnb {
    public final /* synthetic */ byte a0 = 0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv2(hv2 hv2Var, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.b0 = hv2Var;
    }

    @Override // tnb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int L = hm.L(21.0f);
                hv2 hv2Var = (hv2) obj;
                int measuredHeight = (getMeasuredHeight() - hv2Var.V.getMeasuredHeight()) / 2;
                df0 df0Var = hv2Var.V;
                df0Var.layout(L, measuredHeight, df0Var.getMeasuredWidth() + L, hv2Var.V.getMeasuredHeight() + measuredHeight);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int L2 = hm.L(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((zp8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.x0.getMeasuredHeight()) / 2;
                df0 df0Var2 = privacyControlActivity.x0;
                df0Var2.layout(L2, measuredHeight3, df0Var2.getMeasuredWidth() + L2, privacyControlActivity.x0.getMeasuredHeight() + measuredHeight3);
                break;
        }
    }

    @Override // tnb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                hv2 hv2Var = (hv2) obj;
                hv2Var.V.measure(View.MeasureSpec.makeMeasureSpec(hm.L(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(30.0f), TLObject.FLAG_30));
                hv2Var.V.setRoundRadius(hm.L(30.0f));
                break;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((zp8) obj).d;
                privacyControlActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(hm.L(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(30.0f), TLObject.FLAG_30));
                privacyControlActivity.x0.setRoundRadius(hm.L(30.0f));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv2(zp8 zp8Var, Activity activity) {
        super(activity);
        this.b0 = zp8Var;
    }
}
