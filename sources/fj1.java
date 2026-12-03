// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fj1 extends RadialProgressView {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fj1(sr5 sr5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = sr5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                di8 di8Var = ((PhotoViewer) this.P).f0;
                if (di8Var != null) {
                    di8Var.invalidate();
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
                ((hj1) obj).h.invalidate();
                break;
            case 1:
                super.setAlpha(f);
                ((sg5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((ek6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                di8 di8Var = ((PhotoViewer) obj).f0;
                if (di8Var != null) {
                    di8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, stb stbVar) {
        super(contextThemeWrapper, stbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
