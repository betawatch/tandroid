// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gi1 extends RadialProgressView {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gi1(bq5 bq5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = bq5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                ig8 ig8Var = ((PhotoViewer) this.P).f0;
                if (ig8Var != null) {
                    ig8Var.invalidate();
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
                ((ze5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((mi6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                ig8 ig8Var = ((PhotoViewer) obj).f0;
                if (ig8Var != null) {
                    ig8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, trb trbVar) {
        super(contextThemeWrapper, trbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
