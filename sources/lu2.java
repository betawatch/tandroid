// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lu2 extends rre {
    public final /* synthetic */ byte e0 = 0;
    public final /* synthetic */ Object f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu2(nu2 nu2Var, Context context, wue wueVar) {
        super(context, wueVar);
        this.f0 = nu2Var;
    }

    @Override // rre, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = pm.M(21.0f);
                nu2 nu2Var = (nu2) obj;
                int measuredHeight = (getMeasuredHeight() - nu2Var.Y.getMeasuredHeight()) / 2;
                wf0 wf0Var = nu2Var.Y;
                wf0Var.layout(M, measuredHeight, wf0Var.getMeasuredWidth() + M, nu2Var.Y.getMeasuredHeight() + measuredHeight);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = pm.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((ts8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.A0.getMeasuredHeight()) / 2;
                wf0 wf0Var2 = privacyControlActivity.A0;
                wf0Var2.layout(M2, measuredHeight3, wf0Var2.getMeasuredWidth() + M2, privacyControlActivity.A0.getMeasuredHeight() + measuredHeight3);
                break;
        }
    }

    @Override // rre, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.e0;
        Object obj = this.f0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                nu2 nu2Var = (nu2) obj;
                nu2Var.Y.measure(View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), TLObject.FLAG_30));
                nu2Var.Y.setRoundRadius(pm.M(30.0f));
                break;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((ts8) obj).d;
                privacyControlActivity.A0.measure(View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), TLObject.FLAG_30));
                privacyControlActivity.A0.setRoundRadius(pm.M(30.0f));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu2(ts8 ts8Var, Activity activity) {
        super(activity);
        this.f0 = ts8Var;
    }
}
