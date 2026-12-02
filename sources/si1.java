// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class si1 extends RadialProgressView {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ si1(xq5 xq5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = xq5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                nh8 nh8Var = ((PhotoViewer) this.P).f0;
                if (nh8Var != null) {
                    nh8Var.invalidate();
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
                ((ui1) obj).h.invalidate();
                break;
            case 1:
                super.setAlpha(f);
                ((xf5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((jj6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                nh8 nh8Var = ((PhotoViewer) obj).f0;
                if (nh8Var != null) {
                    nh8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, atb atbVar) {
        super(contextThemeWrapper, atbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
