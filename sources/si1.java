// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class si1 extends RadialProgressView {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ si1(yq5 yq5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = yq5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                mh8 mh8Var = ((PhotoViewer) this.P).f0;
                if (mh8Var != null) {
                    mh8Var.invalidate();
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
                ((yf5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((kj6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                mh8 mh8Var = ((PhotoViewer) obj).f0;
                if (mh8Var != null) {
                    mh8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, ysb ysbVar) {
        super(contextThemeWrapper, ysbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
