// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class dv2 extends xpb {
    public final /* synthetic */ byte a0 = 1;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv2(fv2 fv2Var, Context context, atb atbVar) {
        super(context, atbVar);
        this.b0 = fv2Var;
    }

    @Override // xpb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = gl.M(21.0f);
                fv2 fv2Var = (fv2) obj;
                int measuredHeight = (getMeasuredHeight() - fv2Var.V.getMeasuredHeight()) / 2;
                ne0 ne0Var = fv2Var.V;
                ne0Var.layout(M, measuredHeight, ne0Var.getMeasuredWidth() + M, fv2Var.V.getMeasuredHeight() + measuredHeight);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = gl.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((fs8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.x0.getMeasuredHeight()) / 2;
                ne0 ne0Var2 = privacyControlActivity.x0;
                ne0Var2.layout(M2, measuredHeight3, ne0Var2.getMeasuredWidth() + M2, privacyControlActivity.x0.getMeasuredHeight() + measuredHeight3);
                break;
        }
    }

    @Override // xpb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                fv2 fv2Var = (fv2) obj;
                fv2Var.V.measure(View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), TLObject.FLAG_30));
                fv2Var.V.setRoundRadius(gl.M(30.0f));
                break;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((fs8) obj).d;
                privacyControlActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), TLObject.FLAG_30));
                privacyControlActivity.x0.setRoundRadius(gl.M(30.0f));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv2(fs8 fs8Var, Activity activity) {
        super(activity);
        this.b0 = fs8Var;
    }
}
