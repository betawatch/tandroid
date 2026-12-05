// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fj1 extends RadialProgressView {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fj1(as5 as5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = as5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                kj8 kj8Var = ((PhotoViewer) this.P).f0;
                if (kj8Var != null) {
                    kj8Var.invalidate();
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
                ((ah5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((pk6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                kj8 kj8Var = ((PhotoViewer) obj).f0;
                if (kj8Var != null) {
                    kj8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, hvb hvbVar) {
        super(contextThemeWrapper, hvbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
