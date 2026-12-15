// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pj1 extends RadialProgressView {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj1(ku5 ku5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = ku5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                wl8 wl8Var = ((PhotoViewer) this.P).f0;
                if (wl8Var != null) {
                    wl8Var.invalidate();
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
                ((sj1) obj).f.invalidate();
                break;
            case 1:
                super.setAlpha(f);
                ((jj5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((an6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                wl8 wl8Var = ((PhotoViewer) obj).f0;
                if (wl8Var != null) {
                    wl8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, cyb cybVar) {
        super(contextThemeWrapper, cybVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
