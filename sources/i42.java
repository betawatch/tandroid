// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class i42 extends v5b {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i42(u2c u2cVar, Context context, xl4 xl4Var) {
        super(context, xl4Var, 0, null);
        this.M = u2cVar;
    }

    @Override // v5b
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                u2c u2cVar = (u2c) this.M;
                w0c w0cVar = u2cVar.n;
                if (!z2) {
                    ((TextView) w0cVar.d).animate().cancel();
                    ((TextView) u2cVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) w0cVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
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
                return super.getTranslationY() - ((v42) this.M).N;
            default:
                return super.getTranslationY();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                r6a r6aVar = ((n6a) this.M).d;
                super.onMeasure(i, um8.f(r6aVar.e, r6aVar.n - r6aVar.r.getPaddingTop(), TLObject.FLAG_30));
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
                super.setTranslationY(f + ((v42) this.M).N);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i42(int i, f73 f73Var, n6a n6aVar, Context context) {
        super(context, null, i, f73Var);
        this.M = n6aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i42(v42 v42Var, Context context, xl4 xl4Var, wqb wqbVar) {
        super(context, xl4Var, 1, wqbVar);
        this.M = v42Var;
    }
}
