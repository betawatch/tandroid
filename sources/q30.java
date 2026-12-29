// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class q30 extends bf1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ax7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q30(ax7 ax7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = ax7Var;
    }

    @Override // bf1
    public final void c(boolean z) {
        byte b = this.b;
        ax7 ax7Var = this.c;
        switch (b) {
            case 0:
                j40 j40Var = (j40) ax7Var;
                j40Var.updateColors();
                zi2 zi2Var = j40Var.G1;
                if (zi2Var != null) {
                    zi2Var.a(sp.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) ax7Var;
                a8 a8Var = photoViewer.J0;
                if (a8Var != null) {
                    a8Var.g(z);
                    photoViewer.J0.setSelectorColor(z ? 259241196 : 268435455);
                }
                yff yffVar = photoViewer.J2;
                if (yffVar != null) {
                    yffVar.s0(sp.w() || photoViewer.r);
                }
                zi2 zi2Var2 = photoViewer.A0;
                if (zi2Var2 != null) {
                    zi2Var2.a(sp.w());
                    break;
                }
                break;
        }
    }
}
