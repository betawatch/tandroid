// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ku2 extends pob {
    public final /* synthetic */ byte a0 = 0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku2(mu2 mu2Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.b0 = mu2Var;
    }

    @Override // pob, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = hl.M(21.0f);
                mu2 mu2Var = (mu2) obj;
                int measuredHeight = (getMeasuredHeight() - mu2Var.V.getMeasuredHeight()) / 2;
                de0 de0Var = mu2Var.V;
                de0Var.layout(M, measuredHeight, de0Var.getMeasuredWidth() + M, mu2Var.V.getMeasuredHeight() + measuredHeight);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = hl.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((zq8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.x0.getMeasuredHeight()) / 2;
                de0 de0Var2 = privacyControlActivity.x0;
                de0Var2.layout(M2, measuredHeight3, de0Var2.getMeasuredWidth() + M2, privacyControlActivity.x0.getMeasuredHeight() + measuredHeight3);
                break;
        }
    }

    @Override // pob, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                mu2 mu2Var = (mu2) obj;
                mu2Var.V.measure(View.MeasureSpec.makeMeasureSpec(hl.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(30.0f), TLObject.FLAG_30));
                mu2Var.V.setRoundRadius(hl.M(30.0f));
                break;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((zq8) obj).d;
                privacyControlActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(hl.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(30.0f), TLObject.FLAG_30));
                privacyControlActivity.x0.setRoundRadius(hl.M(30.0f));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku2(zq8 zq8Var, Activity activity) {
        super(activity);
        this.b0 = zq8Var;
    }
}
