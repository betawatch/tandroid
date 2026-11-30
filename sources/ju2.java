// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ju2 extends hnb {
    public final /* synthetic */ byte a0 = 0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju2(lu2 lu2Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.b0 = lu2Var;
    }

    @Override // hnb, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                int M = gl.M(21.0f);
                lu2 lu2Var = (lu2) obj;
                int measuredHeight = (getMeasuredHeight() - lu2Var.V.getMeasuredHeight()) / 2;
                de0 de0Var = lu2Var.V;
                de0Var.layout(M, measuredHeight, de0Var.getMeasuredWidth() + M, lu2Var.V.getMeasuredHeight() + measuredHeight);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                int M2 = gl.M(21.0f);
                int measuredHeight2 = getMeasuredHeight();
                PrivacyControlActivity privacyControlActivity = ((rp8) obj).d;
                int measuredHeight3 = (measuredHeight2 - privacyControlActivity.x0.getMeasuredHeight()) / 2;
                de0 de0Var2 = privacyControlActivity.x0;
                de0Var2.layout(M2, measuredHeight3, de0Var2.getMeasuredWidth() + M2, privacyControlActivity.x0.getMeasuredHeight() + measuredHeight3);
                break;
        }
    }

    @Override // hnb, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a0;
        Object obj = this.b0;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                lu2 lu2Var = (lu2) obj;
                lu2Var.V.measure(View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), TLObject.FLAG_30));
                lu2Var.V.setRoundRadius(gl.M(30.0f));
                break;
            default:
                super.onMeasure(i, i2);
                PrivacyControlActivity privacyControlActivity = ((rp8) obj).d;
                privacyControlActivity.x0.measure(View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), TLObject.FLAG_30));
                privacyControlActivity.x0.setRoundRadius(gl.M(30.0f));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju2(rp8 rp8Var, Activity activity) {
        super(activity);
        this.b0 = rp8Var;
    }
}
