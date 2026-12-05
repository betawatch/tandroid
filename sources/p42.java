// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class p42 extends gab {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p42(f7c f7cVar, Context context, vn4 vn4Var) {
        super(context, vn4Var, 0, null);
        this.M = f7cVar;
    }

    @Override // gab
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                f7c f7cVar = (f7c) this.M;
                i5c i5cVar = f7cVar.n;
                if (!z2) {
                    ((TextView) i5cVar.d).animate().cancel();
                    ((TextView) f7cVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) i5cVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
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
                return super.getTranslationY() - ((c52) this.M).b0;
            default:
                return super.getTranslationY();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                raa raaVar = ((naa) this.M).d;
                super.onMeasure(i, xq8.f(raaVar.e, raaVar.n - raaVar.r.getPaddingTop(), TLObject.FLAG_30));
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
                super.setTranslationY(f + ((c52) this.M).b0);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p42(int i, w73 w73Var, naa naaVar, Context context) {
        super(context, null, i, w73Var);
        this.M = naaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p42(c52 c52Var, Context context, vn4 vn4Var, hvb hvbVar) {
        super(context, vn4Var, 1, hvbVar);
        this.M = c52Var;
    }
}
