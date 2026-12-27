// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cl1 extends RadialProgressView {
    public final /* synthetic */ byte R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cl1(d06 d06Var, Context context, byte b) {
        super(context, null);
        this.R = b;
        this.S = d06Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.R) {
            case 3:
                super.invalidate();
                ut8 ut8Var = ((PhotoViewer) this.S).i0;
                if (ut8Var != null) {
                    ut8Var.invalidate();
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
                ((fl1) obj).f.invalidate();
                break;
            case 1:
                super.setAlpha(f);
                ((ap5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((jt6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                ut8 ut8Var = ((PhotoViewer) obj).i0;
                if (ut8Var != null) {
                    ut8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, krd krdVar) {
        super(contextThemeWrapper, krdVar);
        this.R = (byte) 3;
        this.S = photoViewer;
    }
}
