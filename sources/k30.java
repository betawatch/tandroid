// default package

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k30 extends ge1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ fq7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k30(fq7 fq7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = fq7Var;
    }

    @Override // ge1
    public final void c(boolean z) {
        byte b = this.b;
        fq7 fq7Var = this.c;
        switch (b) {
            case 0:
                d40 d40Var = (d40) fq7Var;
                d40Var.updateColors();
                rg2 rg2Var = d40Var.G1;
                if (rg2Var != null) {
                    rg2Var.a(up.x());
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer = (PhotoViewer) fq7Var;
                c8 c8Var = photoViewer.J0;
                if (c8Var != null) {
                    c8Var.g(z);
                    photoViewer.J0.setSelectorColor(z ? 259241196 : 268435455);
                }
                aof aofVar = photoViewer.J2;
                if (aofVar != null) {
                    aofVar.s0(up.x() || photoViewer.r);
                }
                rg2 rg2Var2 = photoViewer.A0;
                if (rg2Var2 != null) {
                    rg2Var2.a(up.x());
                    break;
                }
                break;
        }
    }
}
