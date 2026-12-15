// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class u42 extends xcb {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u42(bac bacVar, Context context, ro4 ro4Var) {
        super(context, ro4Var, 0, null);
        this.M = bacVar;
    }

    @Override // xcb
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                bac bacVar = (bac) this.M;
                f8c f8cVar = bacVar.n;
                if (!z2) {
                    ((TextView) f8cVar.d).animate().cancel();
                    ((TextView) bacVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) f8cVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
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
                yca ycaVar = ((uca) this.M).d;
                super.onMeasure(i, dt8.f(ycaVar.e, ycaVar.n - ycaVar.r.getPaddingTop(), TLObject.FLAG_30));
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
    public u42(int i, s83 s83Var, uca ucaVar, Context context) {
        super(context, null, i, s83Var);
        this.M = ucaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u42(h52 h52Var, Context context, ro4 ro4Var, ayb aybVar) {
        super(context, ro4Var, 1, aybVar);
        this.M = h52Var;
    }
}
