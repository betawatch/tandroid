// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ui1 extends RadialProgressView {
    public final /* synthetic */ byte R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ui1(ip5 ip5Var, Context context, byte b) {
        super(context, null);
        this.R = b;
        this.S = ip5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.R) {
            case 3:
                super.invalidate();
                mf8 mf8Var = ((PhotoViewer) this.S).i0;
                if (mf8Var != null) {
                    mf8Var.invalidate();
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
                ((xi1) obj).f.invalidate();
                break;
            case 1:
                super.setAlpha(f);
                ((ue5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((bi6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                mf8 mf8Var = ((PhotoViewer) obj).i0;
                if (mf8Var != null) {
                    mf8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, ave aveVar) {
        super(contextThemeWrapper, aveVar);
        this.R = (byte) 3;
        this.S = photoViewer;
    }
}
