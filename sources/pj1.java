// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pj1 extends RadialProgressView {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj1(lt5 lt5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = lt5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                zk8 zk8Var = ((PhotoViewer) this.P).f0;
                if (zk8Var != null) {
                    zk8Var.invalidate();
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
                ((rj1) obj).h.invalidate();
                break;
            case 1:
                super.setAlpha(f);
                ((ki5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((am6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                zk8 zk8Var = ((PhotoViewer) obj).f0;
                if (zk8Var != null) {
                    zk8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, iwb iwbVar) {
        super(contextThemeWrapper, iwbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
