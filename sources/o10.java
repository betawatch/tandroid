// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class o10 extends md1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hq7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o10(hq7 hq7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = hq7Var;
    }

    @Override // md1
    public final void c(boolean z) {
        byte b = this.b;
        hq7 hq7Var = this.c;
        switch (b) {
            case 0:
                i20 i20Var = (i20) hq7Var;
                i20Var.updateColors();
                nh2 nh2Var = i20Var.H1;
                if (nh2Var != null) {
                    nh2Var.a(go.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) hq7Var;
                a8 a8Var = photoViewer.G0;
                if (a8Var != null) {
                    a8Var.f(z);
                    photoViewer.G0.setSelectorColor(z ? 259241196 : 268435455);
                }
                jjc jjcVar = photoViewer.G2;
                if (jjcVar != null) {
                    jjcVar.s0(go.w() || photoViewer.r);
                }
                nh2 nh2Var2 = photoViewer.x0;
                if (nh2Var2 != null) {
                    nh2Var2.a(go.w());
                    break;
                }
                break;
        }
    }
}
