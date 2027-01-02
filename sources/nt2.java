// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nt2 extends wre {
    public final /* synthetic */ byte e0 = 0;
    public final /* synthetic */ Object f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt2(pt2 pt2Var, Context context, ave aveVar) {
        super(context, aveVar);
        this.f0 = pt2Var;
    }

    @Override // wre, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = pm.M(21.0f);
                pt2 pt2Var = (pt2) obj;
                int measuredHeight = (getMeasuredHeight() - pt2Var.Y.getMeasuredHeight()) / 2;
                vf0 vf0Var = pt2Var.Y;
                vf0Var.layout(M, measuredHeight, vf0Var.getMeasuredWidth() + M, pt2Var.Y.getMeasuredHeight() + measuredHeight);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = pm.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((qp8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.A0.getMeasuredHeight()) / 2;
                vf0 vf0Var2 = privacyControlActivity.A0;
                vf0Var2.layout(M2, measuredHeight3, vf0Var2.getMeasuredWidth() + M2, privacyControlActivity.A0.getMeasuredHeight() + measuredHeight3);
                break;
        }
    }

    @Override // wre, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                pt2 pt2Var = (pt2) obj;
                pt2Var.Y.measure(View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), TLObject.FLAG_30));
                pt2Var.Y.setRoundRadius(pm.M(30.0f));
                break;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((qp8) obj).d;
                privacyControlActivity.A0.measure(View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), TLObject.FLAG_30));
                privacyControlActivity.A0.setRoundRadius(pm.M(30.0f));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt2(qp8 qp8Var, Activity activity) {
        super(activity);
        this.f0 = qp8Var;
    }
}
