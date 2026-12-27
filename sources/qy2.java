// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qy2 extends ymd {
    public final /* synthetic */ byte e0 = 1;
    public final /* synthetic */ Object f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy2(sy2 sy2Var, Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.f0 = sy2Var;
    }

    @Override // ymd, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = an.M(21.0f);
                sy2 sy2Var = (sy2) obj;
                int measuredHeight = (getMeasuredHeight() - sy2Var.Y.getMeasuredHeight()) / 2;
                vg0 vg0Var = sy2Var.Y;
                vg0Var.layout(M, measuredHeight, vg0Var.getMeasuredWidth() + M, sy2Var.Y.getMeasuredHeight() + measuredHeight);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = an.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((m39) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.A0.getMeasuredHeight()) / 2;
                vg0 vg0Var2 = privacyControlActivity.A0;
                vg0Var2.layout(M2, measuredHeight3, vg0Var2.getMeasuredWidth() + M2, privacyControlActivity.A0.getMeasuredHeight() + measuredHeight3);
                break;
        }
    }

    @Override // ymd, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                sy2 sy2Var = (sy2) obj;
                sy2Var.Y.measure(View.MeasureSpec.makeMeasureSpec(an.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(30.0f), TLObject.FLAG_30));
                sy2Var.Y.setRoundRadius(an.M(30.0f));
                break;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((m39) obj).d;
                privacyControlActivity.A0.measure(View.MeasureSpec.makeMeasureSpec(an.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(30.0f), TLObject.FLAG_30));
                privacyControlActivity.A0.setRoundRadius(an.M(30.0f));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy2(m39 m39Var, Activity activity) {
        super(activity);
        this.f0 = m39Var;
    }
}
