// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c42 extends z7b {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c42(w4c w4cVar, Context context, sm4 sm4Var) {
        super(context, sm4Var, 0, null);
        this.M = w4cVar;
    }

    @Override // z7b
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                w4c w4cVar = (w4c) this.M;
                z2c z2cVar = w4cVar.n;
                if (!z2) {
                    ((TextView) z2cVar.d).animate().cancel();
                    ((TextView) w4cVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) z2cVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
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
                return super.getTranslationY() - ((p42) this.M).b0;
            default:
                return super.getTranslationY();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                u8a u8aVar = ((q8a) this.M).d;
                super.onMeasure(i, yo8.f(u8aVar.e, u8aVar.n - u8aVar.r.getPaddingTop(), TLObject.FLAG_30));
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
                super.setTranslationY(f + ((p42) this.M).b0);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c42(int i, d73 d73Var, q8a q8aVar, Context context) {
        super(context, null, i, d73Var);
        this.M = q8aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c42(p42 p42Var, Context context, sm4 sm4Var, ysb ysbVar) {
        super(context, sm4Var, 1, ysbVar);
        this.M = p42Var;
    }
}
