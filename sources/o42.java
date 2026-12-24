// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class o42 extends teb {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o42(scc sccVar, Context context, po4 po4Var) {
        super(context, po4Var, 0, null);
        this.M = sccVar;
    }

    @Override // teb
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                scc sccVar = (scc) this.M;
                wac wacVar = sccVar.n;
                if (!z2) {
                    ((TextView) wacVar.d).animate().cancel();
                    ((TextView) sccVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) wacVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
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
                return super.getTranslationY() - ((b52) this.M).b0;
            default:
                return super.getTranslationY();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                wea weaVar = ((sea) this.M).d;
                super.onMeasure(i, vu8.g(weaVar.e, weaVar.n - weaVar.r.getPaddingTop(), TLObject.FLAG_30));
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
                super.setTranslationY(f + ((b52) this.M).b0);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o42(int i, n83 n83Var, sea seaVar, Context context) {
        super(context, null, i, n83Var);
        this.M = seaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o42(b52 b52Var, Context context, po4 po4Var, k0c k0cVar) {
        super(context, po4Var, 1, k0cVar);
        this.M = b52Var;
    }
}
