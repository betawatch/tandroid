// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc8 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nq6 b;

    public /* synthetic */ sc8(nq6 nq6Var, byte b) {
        this.a = b;
        this.b = nq6Var;
    }

    @Override // lhc
    public final void a(vg4 vg4Var) {
        byte b = this.a;
        nq6 nq6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                vg4Var.c(new rk6(nq6Var, (byte) 29));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                vg4Var.c(new rk6(nq6Var, (byte) 29));
                break;
        }
    }
}
