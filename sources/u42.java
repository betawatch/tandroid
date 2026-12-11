// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class u42 extends gbb {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u42(z7c z7cVar, Context context, ao4 ao4Var) {
        super(context, ao4Var, 0, null);
        this.M = z7cVar;
    }

    @Override // gbb
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                z7c z7cVar = (z7c) this.M;
                d6c d6cVar = z7cVar.n;
                if (!z2) {
                    ((TextView) d6cVar.d).animate().cancel();
                    ((TextView) z7cVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) d6cVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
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
                qba qbaVar = ((mba) this.M).d;
                super.onMeasure(i, zr8.f(qbaVar.e, qbaVar.n - qbaVar.r.getPaddingTop(), TLObject.FLAG_30));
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
    public u42(int i, e83 e83Var, mba mbaVar, Context context) {
        super(context, null, i, e83Var);
        this.M = mbaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u42(h52 h52Var, Context context, ao4 ao4Var, ewb ewbVar) {
        super(context, ao4Var, 1, ewbVar);
        this.M = h52Var;
    }
}
