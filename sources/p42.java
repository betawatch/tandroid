// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class p42 extends s8b {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p42(q5c q5cVar, Context context, kn4 kn4Var) {
        super(context, kn4Var, 0, null);
        this.M = q5cVar;
    }

    @Override // s8b
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                q5c q5cVar = (q5c) this.M;
                t3c t3cVar = q5cVar.n;
                if (!z2) {
                    ((TextView) t3cVar.d).animate().cancel();
                    ((TextView) q5cVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) t3cVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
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
                j9a j9aVar = ((f9a) this.M).d;
                super.onMeasure(i, np8.f(j9aVar.e, j9aVar.n - j9aVar.r.getPaddingTop(), TLObject.FLAG_30));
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
    public p42(int i, w73 w73Var, f9a f9aVar, Context context) {
        super(context, null, i, w73Var);
        this.M = f9aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p42(c52 c52Var, Context context, kn4 kn4Var, rtb rtbVar) {
        super(context, kn4Var, 1, rtbVar);
        this.M = c52Var;
    }
}
