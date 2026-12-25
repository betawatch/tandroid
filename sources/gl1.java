// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gl1 extends RadialProgressView {
    public final /* synthetic */ byte R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gl1(h06 h06Var, Context context, byte b) {
        super(context, null);
        this.R = b;
        this.S = h06Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.R) {
            case 3:
                super.invalidate();
                ys8 ys8Var = ((PhotoViewer) this.S).i0;
                if (ys8Var != null) {
                    ys8Var.invalidate();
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
                ((jl1) obj).f.invalidate();
                break;
            case 1:
                super.setAlpha(f);
                ((fp5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((nt6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                ys8 ys8Var = ((PhotoViewer) obj).i0;
                if (ys8Var != null) {
                    ys8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, z6c z6cVar) {
        super(contextThemeWrapper, z6cVar);
        this.R = (byte) 3;
        this.S = photoViewer;
    }
}
