// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pj1 extends RadialProgressView {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj1(iu5 iu5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = iu5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                ul8 ul8Var = ((PhotoViewer) this.P).f0;
                if (ul8Var != null) {
                    ul8Var.invalidate();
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
                ((hj5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((ym6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                ul8 ul8Var = ((PhotoViewer) obj).f0;
                if (ul8Var != null) {
                    ul8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, ayb aybVar) {
        super(contextThemeWrapper, aybVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
