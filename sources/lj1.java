// default package

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lj1 extends RadialProgressView {
    public final /* synthetic */ byte O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lj1(hs5 hs5Var, Context context, byte b) {
        super(context, null);
        this.O = b;
        this.P = hs5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.O) {
            case 3:
                super.invalidate();
                sj8 sj8Var = ((PhotoViewer) this.P).f0;
                if (sj8Var != null) {
                    sj8Var.invalidate();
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
                ((nj1) obj).h.invalidate();
                break;
            case 1:
                super.setAlpha(f);
                ((gh5) obj).e.invalidate();
                break;
            case 2:
                super.setAlpha(f);
                ((uk6) obj).h.invalidate();
                break;
            default:
                super.setAlpha(f);
                sj8 sj8Var = ((PhotoViewer) obj).f0;
                if (sj8Var != null) {
                    sj8Var.invalidate();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, nvb nvbVar) {
        super(contextThemeWrapper, nvbVar);
        this.O = (byte) 3;
        this.P = photoViewer;
    }
}
