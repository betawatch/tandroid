// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sk8 implements asc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv6 b;

    public /* synthetic */ sk8(zv6 zv6Var, byte b) {
        this.a = b;
        this.b = zv6Var;
    }

    @Override // asc
    public final void a(oj4 oj4Var) {
        byte b = this.a;
        zv6 zv6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                oj4Var.c(new cq6(zv6Var, (byte) 28));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                oj4Var.c(new cq6(zv6Var, (byte) 28));
                break;
        }
    }
}
