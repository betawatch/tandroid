// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class u42 extends pab {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u42(l7c l7cVar, Context context, wn4 wn4Var) {
        super(context, wn4Var, 0, null);
        this.M = l7cVar;
    }

    @Override // pab
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                l7c l7cVar = (l7c) this.M;
                p5c p5cVar = l7cVar.n;
                if (!z2) {
                    ((TextView) p5cVar.d).animate().cancel();
                    ((TextView) l7cVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) p5cVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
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
                cba cbaVar = ((yaa) this.M).d;
                super.onMeasure(i, er8.f(cbaVar.e, cbaVar.n - cbaVar.r.getPaddingTop(), TLObject.FLAG_30));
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
    public u42(int i, b83 b83Var, yaa yaaVar, Context context) {
        super(context, null, i, b83Var);
        this.M = yaaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u42(h52 h52Var, Context context, wn4 wn4Var, nvb nvbVar) {
        super(context, wn4Var, 1, nvbVar);
        this.M = h52Var;
    }
}
