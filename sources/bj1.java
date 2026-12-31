// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bj1 extends RadialProgressView {
    public final /* synthetic */ byte R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bj1(gr5 gr5Var, Context context, byte b) {
        super(context, null);
        this.R = b;
        this.S = gr5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.R) {
            case 3:
                super.invalidate();
                gi8 gi8Var = ((PhotoViewer) this.S).i0;
                if (gi8Var != null) {
                    gi8Var.invalidate();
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
                ((ej1) obj).f.invalidate();
                break;
            case 1:
                super.setAlpha(f);
                ((qg5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((gk6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                gi8 gi8Var = ((PhotoViewer) obj).i0;
                if (gi8Var != null) {
                    gi8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, wue wueVar) {
        super(contextThemeWrapper, wueVar);
        this.R = (byte) 3;
        this.S = photoViewer;
    }
}
