// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class mj1 extends RadialProgressView {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mj1(uu5 uu5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = uu5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                mn8 mn8Var = ((PhotoViewer) this.P).f0;
                if (mn8Var != null) {
                    mn8Var.invalidate();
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
                ((pj1) obj).f.invalidate();
                break;
            case 1:
                super.setAlpha(f);
                ((uj5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((nn6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                mn8 mn8Var = ((PhotoViewer) obj).f0;
                if (mn8Var != null) {
                    mn8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, k0c k0cVar) {
        super(contextThemeWrapper, k0cVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
