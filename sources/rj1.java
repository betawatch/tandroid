// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rj1 extends RadialProgressView {
    public final /* synthetic */ byte R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rj1(nu5 nu5Var, Context context, byte b) {
        super(context, null);
        this.R = b;
        this.S = nu5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.R) {
            case 3:
                super.invalidate();
                jl8 jl8Var = ((PhotoViewer) this.S).i0;
                if (jl8Var != null) {
                    jl8Var.invalidate();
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
        byte b = this.R;
        Object obj = this.S;
        switch (b) {
            case 0:
                super.setAlpha(f);
                ((uj1) obj).f.invalidate();
                break;
            case 1:
                super.setAlpha(f);
                ((nj5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((bn6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                jl8 jl8Var = ((PhotoViewer) obj).i0;
                if (jl8Var != null) {
                    jl8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, wie wieVar) {
        super(contextThemeWrapper, wieVar);
        this.R = (byte) 3;
        this.S = photoViewer;
    }
}
