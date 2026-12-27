// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bl1 extends RadialProgressView {
    public final /* synthetic */ byte R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bl1(b06 b06Var, Context context, byte b) {
        super(context, null);
        this.R = b;
        this.S = b06Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.R) {
            case 3:
                super.invalidate();
                us8 us8Var = ((PhotoViewer) this.S).i0;
                if (us8Var != null) {
                    us8Var.invalidate();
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
                ((el1) obj).f.invalidate();
                break;
            case 1:
                super.setAlpha(f);
                ((yo5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((ht6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                us8 us8Var = ((PhotoViewer) obj).i0;
                if (us8Var != null) {
                    us8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, bqd bqdVar) {
        super(contextThemeWrapper, bqdVar);
        this.R = (byte) 3;
        this.S = photoViewer;
    }
}
