// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah8 implements gmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ et6 b;

    public /* synthetic */ ah8(et6 et6Var, byte b) {
        this.a = b;
        this.b = et6Var;
    }

    @Override // gmc
    public final void a(zi4 zi4Var) {
        byte b = this.a;
        et6 et6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                zi4Var.c(new ad3(et6Var, (byte) 5));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                zi4Var.c(new ad3(et6Var, (byte) 5));
                break;
        }
    }
}
