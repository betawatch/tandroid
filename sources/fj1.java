// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fj1 extends RadialProgressView {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fj1(rr5 rr5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = rr5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                ci8 ci8Var = ((PhotoViewer) this.P).f0;
                if (ci8Var != null) {
                    ci8Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // org.telegram.ui.Components.RadialProgressView, android.view.View
    public final void setAlpha(float f) {
        byte b = this.O;
        Object obj = this.P;
        switch (b) {
            case 0:
                super.setAlpha(f);
                ((hj1) obj).h.invalidate();
                break;
            case 1:
                super.setAlpha(f);
                ((rg5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((dk6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                ci8 ci8Var = ((PhotoViewer) obj).f0;
                if (ci8Var != null) {
                    ci8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, rtb rtbVar) {
        super(contextThemeWrapper, rtbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
