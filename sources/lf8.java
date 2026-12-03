// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf8 implements kkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ os6 b;

    public /* synthetic */ lf8(os6 os6Var, byte b) {
        this.a = b;
        this.b = os6Var;
    }

    @Override // kkc
    public final void a(mi4 mi4Var) {
        byte b = this.a;
        os6 os6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                mi4Var.c(new oz3(os6Var, (byte) 2));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                mi4Var.c(new oz3(os6Var, (byte) 2));
                break;
        }
    }
}
