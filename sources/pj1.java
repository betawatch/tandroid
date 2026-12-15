// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pj1 extends RadialProgressView {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj1(hu5 hu5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = hu5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                tl8 tl8Var = ((PhotoViewer) this.P).f0;
                if (tl8Var != null) {
                    tl8Var.invalidate();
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
                ((gj5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((xm6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                tl8 tl8Var = ((PhotoViewer) obj).f0;
                if (tl8Var != null) {
                    tl8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, yxb yxbVar) {
        super(contextThemeWrapper, yxbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
