// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l62 extends ilb {
    public final /* synthetic */ byte O = 1;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l62(h2e h2eVar, Context context, ht4 ht4Var) {
        super(context, ht4Var, 0, null);
        this.P = h2eVar;
    }

    @Override // ilb
    public final void e(boolean z, boolean z2) {
        switch (this.O) {
            case 2:
                super.e(z, z2);
                h2e h2eVar = (h2e) this.P;
                l0e l0eVar = h2eVar.n;
                if (!z2) {
                    ((TextView) l0eVar.d).animate().cancel();
                    ((TextView) h2eVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) l0eVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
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
                return super.getTranslationY() - ((y62) this.P).e0;
            default:
                return super.getTranslationY();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.O) {
            case 1:
                ela elaVar = ((ala) this.P).d;
                super.onMeasure(i, g09.g(elaVar.e, elaVar.n - elaVar.r.getPaddingTop(), TLObject.FLAG_30));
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
                super.setTranslationY(f + ((y62) this.P).e0);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l62(int i, ta3 ta3Var, ala alaVar, Context context) {
        super(context, null, i, ta3Var);
        this.P = alaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l62(y62 y62Var, Context context, ht4 ht4Var, bqd bqdVar) {
        super(context, ht4Var, 1, bqdVar);
        this.P = y62Var;
    }
}
