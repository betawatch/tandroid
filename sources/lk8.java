// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk8 implements tdf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dw6 b;

    public /* synthetic */ lk8(dw6 dw6Var, byte b) {
        this.a = b;
        this.b = dw6Var;
    }

    @Override // tdf
    public final void a(mk4 mk4Var) {
        byte b = this.a;
        dw6 dw6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.m9;
                mk4Var.c(new nk4(dw6Var));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.m9;
                mk4Var.c(new nk4(dw6Var));
                break;
        }
    }
}
