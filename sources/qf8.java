// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf8 implements wlf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs6 b;

    public /* synthetic */ qf8(fs6 fs6Var, byte b) {
        this.a = b;
        this.b = fs6Var;
    }

    @Override // wlf
    public final void a(ci4 ci4Var) {
        byte b = this.a;
        fs6 fs6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.m9;
                ci4Var.c(new bn3(fs6Var, (byte) 3));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.m9;
                ci4Var.c(new bn3(fs6Var, (byte) 3));
                break;
        }
    }
}
