// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf8 implements kkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ns6 b;

    public /* synthetic */ lf8(ns6 ns6Var, byte b) {
        this.a = b;
        this.b = ns6Var;
    }

    @Override // kkc
    public final void a(mi4 mi4Var) {
        byte b = this.a;
        ns6 ns6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                mi4Var.c(new nz3(ns6Var, (byte) 2));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                mi4Var.c(new nz3(ns6Var, (byte) 2));
                break;
        }
    }
}
