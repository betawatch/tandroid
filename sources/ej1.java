// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ej1 extends RadialProgressView {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ej1(tp5 tp5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = tp5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                kf8 kf8Var = ((PhotoViewer) this.P).f0;
                if (kf8Var != null) {
                    kf8Var.invalidate();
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
                ((gj1) obj).h.invalidate();
                break;
            case 1:
                super.setAlpha(f);
                ((re5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((di6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                kf8 kf8Var = ((PhotoViewer) obj).f0;
                if (kf8Var != null) {
                    kf8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, wqb wqbVar) {
        super(contextThemeWrapper, wqbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
