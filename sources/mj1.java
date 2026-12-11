// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mj1 extends RadialProgressView {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mj1(kt5 kt5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = kt5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                qk8 qk8Var = ((PhotoViewer) this.P).f0;
                if (qk8Var != null) {
                    qk8Var.invalidate();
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
                ((ji5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((zl6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                qk8 qk8Var = ((PhotoViewer) obj).f0;
                if (qk8Var != null) {
                    qk8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, ewb ewbVar) {
        super(contextThemeWrapper, ewbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
