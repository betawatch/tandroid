// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class hq8 implements wyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n17 b;

    public /* synthetic */ hq8(n17 n17Var, byte b) {
        this.a = b;
        this.b = n17Var;
    }

    @Override // wyc
    public final void a(io4 io4Var) {
        byte b = this.a;
        n17 n17Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.i9;
                io4Var.c(new jo4(n17Var, (byte) 0));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                io4Var.c(new jo4(n17Var, (byte) 0));
                break;
        }
    }
}
