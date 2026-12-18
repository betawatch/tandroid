// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jk1 extends RadialProgressView {
    public final /* synthetic */ byte R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jk1(ez5 ez5Var, Context context, byte b) {
        super(context, null);
        this.R = b;
        this.S = ez5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.R) {
            case 3:
                super.invalidate();
                ls8 ls8Var = ((PhotoViewer) this.S).i0;
                if (ls8Var != null) {
                    ls8Var.invalidate();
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
                ((mk1) obj).f.invalidate();
                break;
            case 1:
                super.setAlpha(f);
                ((co5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((fs6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                ls8 ls8Var = ((PhotoViewer) obj).i0;
                if (ls8Var != null) {
                    ls8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, f6c f6cVar) {
        super(contextThemeWrapper, f6cVar);
        this.R = (byte) 3;
        this.S = photoViewer;
    }
}
