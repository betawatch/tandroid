// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class u42 extends zcb {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u42(dac dacVar, Context context, ro4 ro4Var) {
        super(context, ro4Var, 0, null);
        this.M = dacVar;
    }

    @Override // zcb
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                dac dacVar = (dac) this.M;
                h8c h8cVar = dacVar.n;
                if (!z2) {
                    ((TextView) h8cVar.d).animate().cancel();
                    ((TextView) dacVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) h8cVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
                    break;
                }
            default:
                super.e(z, z2);
                break;
        }
    }

    @Override // android.view.View
    public final float getTranslationY() {
        switch (this.L) {
            case 0:
                return super.getTranslationY() - ((h52) this.M).b0;
            default:
                return super.getTranslationY();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                ada adaVar = ((wca) this.M).d;
                super.onMeasure(i, ft8.f(adaVar.e, adaVar.n - adaVar.r.getPaddingTop(), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.L) {
            case 0:
                super.setTranslationY(f + ((h52) this.M).b0);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u42(int i, s83 s83Var, wca wcaVar, Context context) {
        super(context, null, i, s83Var);
        this.M = wcaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u42(h52 h52Var, Context context, ro4 ro4Var, cyb cybVar) {
        super(context, ro4Var, 1, cybVar);
        this.M = h52Var;
    }
}
