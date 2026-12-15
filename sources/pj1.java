// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pj1 extends RadialProgressView {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj1(fu5 fu5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = fu5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                ql8 ql8Var = ((PhotoViewer) this.P).f0;
                if (ql8Var != null) {
                    ql8Var.invalidate();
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
                ((ej5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((vm6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                ql8 ql8Var = ((PhotoViewer) obj).f0;
                if (ql8Var != null) {
                    ql8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, rxb rxbVar) {
        super(contextThemeWrapper, rxbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
