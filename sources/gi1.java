// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gi1 extends RadialProgressView {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gi1(xo5 xo5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = xo5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                af8 af8Var = ((PhotoViewer) this.P).f0;
                if (af8Var != null) {
                    af8Var.invalidate();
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
                ((ii1) obj).h.invalidate();
                break;
            case 1:
                super.setAlpha(f);
                ((vd5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((hh6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                af8 af8Var = ((PhotoViewer) obj).f0;
                if (af8Var != null) {
                    af8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, kqb kqbVar) {
        super(contextThemeWrapper, kqbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
