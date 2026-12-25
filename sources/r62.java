// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class r62 extends plb {
    public final /* synthetic */ byte O = 1;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r62(gjc gjcVar, Context context, nt4 nt4Var) {
        super(context, nt4Var, 0, null);
        this.P = gjcVar;
    }

    @Override // plb
    public final void e(boolean z, boolean z2) {
        switch (this.O) {
            case 2:
                super.e(z, z2);
                gjc gjcVar = (gjc) this.P;
                khc khcVar = gjcVar.n;
                if (!z2) {
                    ((TextView) khcVar.d).animate().cancel();
                    ((TextView) gjcVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) khcVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
                    break;
                }
            default:
                super.e(z, z2);
                break;
        }
    }

    @Override // android.view.View
    public final float getTranslationY() {
        switch (this.O) {
            case 0:
                return super.getTranslationY() - ((e72) this.P).e0;
            default:
                return super.getTranslationY();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.O) {
            case 1:
                mla mlaVar = ((ila) this.P).d;
                super.onMeasure(i, k09.g(mlaVar.e, mlaVar.n - mlaVar.r.getPaddingTop(), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.O) {
            case 0:
                super.setTranslationY(f + ((e72) this.P).e0);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r62(int i, ab3 ab3Var, ila ilaVar, Context context) {
        super(context, null, i, ab3Var);
        this.P = ilaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r62(e72 e72Var, Context context, nt4 nt4Var, z6c z6cVar) {
        super(context, nt4Var, 1, z6cVar);
        this.P = e72Var;
    }
}
