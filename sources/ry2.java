// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ry2 extends hod {
    public final /* synthetic */ byte e0 = 1;
    public final /* synthetic */ Object f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry2(ty2 ty2Var, Context context, krd krdVar) {
        super(context, krdVar);
        this.f0 = ty2Var;
    }

    @Override // hod, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = an.M(21.0f);
                ty2 ty2Var = (ty2) obj;
                int measuredHeight = (getMeasuredHeight() - ty2Var.Y.getMeasuredHeight()) / 2;
                vg0 vg0Var = ty2Var.Y;
                vg0Var.layout(M, measuredHeight, vg0Var.getMeasuredWidth() + M, ty2Var.Y.getMeasuredHeight() + measuredHeight);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = an.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((m49) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.A0.getMeasuredHeight()) / 2;
                vg0 vg0Var2 = privacyControlActivity.A0;
                vg0Var2.layout(M2, measuredHeight3, vg0Var2.getMeasuredWidth() + M2, privacyControlActivity.A0.getMeasuredHeight() + measuredHeight3);
                break;
        }
    }

    @Override // hod, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                ty2 ty2Var = (ty2) obj;
                ty2Var.Y.measure(View.MeasureSpec.makeMeasureSpec(an.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(30.0f), TLObject.FLAG_30));
                ty2Var.Y.setRoundRadius(an.M(30.0f));
                break;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((m49) obj).d;
                privacyControlActivity.A0.measure(View.MeasureSpec.makeMeasureSpec(an.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(30.0f), TLObject.FLAG_30));
                privacyControlActivity.A0.setRoundRadius(an.M(30.0f));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry2(m49 m49Var, Activity activity) {
        super(activity);
        this.f0 = m49Var;
    }
}
