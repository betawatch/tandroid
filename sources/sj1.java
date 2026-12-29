// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sj1 extends RadialProgressView {
    public final /* synthetic */ byte R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sj1(pu5 pu5Var, Context context, byte b) {
        super(context, null);
        this.R = b;
        this.S = pu5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.R) {
            case 3:
                super.invalidate();
                bn8 bn8Var = ((PhotoViewer) this.S).i0;
                if (bn8Var != null) {
                    bn8Var.invalidate();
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
                ((vj1) obj).f.invalidate();
                break;
            case 1:
                super.setAlpha(f);
                ((pj5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((xn6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                bn8 bn8Var = ((PhotoViewer) obj).i0;
                if (bn8Var != null) {
                    bn8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, ule uleVar) {
        super(contextThemeWrapper, uleVar);
        this.R = (byte) 3;
        this.S = photoViewer;
    }
}
