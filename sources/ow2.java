// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ow2 extends gxb {
    public final /* synthetic */ byte b0 = 1;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow2(qw2 qw2Var, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.c0 = qw2Var;
    }

    @Override // gxb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.b0;
        Object obj = this.c0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = bm.M(21.0f);
                qw2 qw2Var = (qw2) obj;
                int measuredHeight = (getMeasuredHeight() - qw2Var.V.getMeasuredHeight()) / 2;
                mf0 mf0Var = qw2Var.V;
                mf0Var.layout(M, measuredHeight, mf0Var.getMeasuredWidth() + M, qw2Var.V.getMeasuredHeight() + measuredHeight);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = bm.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((ay8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.x0.getMeasuredHeight()) / 2;
                mf0 mf0Var2 = privacyControlActivity.x0;
                mf0Var2.layout(M2, measuredHeight3, mf0Var2.getMeasuredWidth() + M2, privacyControlActivity.x0.getMeasuredHeight() + measuredHeight3);
                break;
        }
    }

    @Override // gxb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.b0;
        Object obj = this.c0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                qw2 qw2Var = (qw2) obj;
                qw2Var.V.measure(View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), TLObject.FLAG_30));
                qw2Var.V.setRoundRadius(bm.M(30.0f));
                break;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((ay8) obj).d;
                privacyControlActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), TLObject.FLAG_30));
                privacyControlActivity.x0.setRoundRadius(bm.M(30.0f));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow2(ay8 ay8Var, Activity activity) {
        super(activity);
        this.c0 = ay8Var;
    }
}
