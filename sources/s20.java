// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s20 extends qe1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ut7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s20(ut7 ut7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = ut7Var;
    }

    @Override // qe1
    public final void c(boolean z) {
        byte b = this.b;
        ut7 ut7Var = this.c;
        switch (b) {
            case 0:
                l30 l30Var = (l30) ut7Var;
                l30Var.updateColors();
                yi2 yi2Var = l30Var.D1;
                if (yi2Var != null) {
                    yi2Var.a(yo.w());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) ut7Var;
                c8 c8Var = photoViewer.G0;
                if (c8Var != null) {
                    c8Var.g(z);
                    photoViewer.G0.setSelectorColor(z ? 259241196 : 268435455);
                }
                inc incVar = photoViewer.G2;
                if (incVar != null) {
                    incVar.s0(yo.w() || photoViewer.r);
                }
                yi2 yi2Var2 = photoViewer.x0;
                if (yi2Var2 != null) {
                    yi2Var2.a(yo.w());
                    break;
                }
                break;
        }
    }
}
