// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rw2 extends yub {
    public final /* synthetic */ byte b0 = 1;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rw2(tw2 tw2Var, Context context, ayb aybVar) {
        super(context, aybVar);
        this.c0 = tw2Var;
    }

    @Override // yub, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.b0;
        Object obj = this.c0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = bm.M(21.0f);
                tw2 tw2Var = (tw2) obj;
                int measuredHeight = (getMeasuredHeight() - tw2Var.V.getMeasuredHeight()) / 2;
                mf0 mf0Var = tw2Var.V;
                mf0Var.layout(M, measuredHeight, mf0Var.getMeasuredWidth() + M, tw2Var.V.getMeasuredHeight() + measuredHeight);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = bm.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((jw8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.x0.getMeasuredHeight()) / 2;
                mf0 mf0Var2 = privacyControlActivity.x0;
                mf0Var2.layout(M2, measuredHeight3, mf0Var2.getMeasuredWidth() + M2, privacyControlActivity.x0.getMeasuredHeight() + measuredHeight3);
                break;
        }
    }

    @Override // yub, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.b0;
        Object obj = this.c0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                tw2 tw2Var = (tw2) obj;
                tw2Var.V.measure(View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), TLObject.FLAG_30));
                tw2Var.V.setRoundRadius(bm.M(30.0f));
                break;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((jw8) obj).d;
                privacyControlActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), TLObject.FLAG_30));
                privacyControlActivity.x0.setRoundRadius(bm.M(30.0f));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rw2(jw8 jw8Var, Activity activity) {
        super(activity);
        this.c0 = jw8Var;
    }
}
