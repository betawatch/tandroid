// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class u42 extends tcb {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u42(s9c s9cVar, Context context, oo4 oo4Var) {
        super(context, oo4Var, 0, null);
        this.M = s9cVar;
    }

    @Override // tcb
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                s9c s9cVar = (s9c) this.M;
                w7c w7cVar = s9cVar.n;
                if (!z2) {
                    ((TextView) w7cVar.d).animate().cancel();
                    ((TextView) s9cVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) w7cVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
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
                uca ucaVar = ((qca) this.M).d;
                super.onMeasure(i, zs8.f(ucaVar.e, ucaVar.n - ucaVar.r.getPaddingTop(), TLObject.FLAG_30));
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
    public u42(int i, s83 s83Var, qca qcaVar, Context context) {
        super(context, null, i, s83Var);
        this.M = qcaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u42(h52 h52Var, Context context, oo4 oo4Var, rxb rxbVar) {
        super(context, oo4Var, 1, rxbVar);
        this.M = h52Var;
    }
}
