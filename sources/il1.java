// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class il1 extends RadialProgressView {
    public final /* synthetic */ byte R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ il1(l06 l06Var, Context context, byte b) {
        super(context, null);
        this.R = b;
        this.S = l06Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.R) {
            case 3:
                super.invalidate();
                yt8 yt8Var = ((PhotoViewer) this.S).i0;
                if (yt8Var != null) {
                    yt8Var.invalidate();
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
                ((ll1) obj).f.invalidate();
                break;
            case 1:
                super.setAlpha(f);
                ((jp5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((qt6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                yt8 yt8Var = ((PhotoViewer) obj).i0;
                if (yt8Var != null) {
                    yt8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, h8c h8cVar) {
        super(contextThemeWrapper, h8cVar);
        this.R = (byte) 3;
        this.S = photoViewer;
    }
}
