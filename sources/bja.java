// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class bja extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zja b;

    public /* synthetic */ bja(zja zjaVar, byte b) {
        this.a = b;
        this.b = zjaVar;
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        x21 x21Var;
        byte b = this.a;
        zja zjaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    zjaVar.P0();
                    zjaVar.h2 = zjaVar.g2;
                }
                t31 t31Var = t31.x;
                if (t31Var != null && (x21Var = t31Var.e) != null && (x21Var.getParent() instanceof View) && ((View) t31.x.e.getParent()).getParent() == zjaVar.s1) {
                    t31.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    zjaVar.P0();
                    zjaVar.h2 = zjaVar.g2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    zjaVar.P0();
                    zjaVar.h2 = zjaVar.g2;
                    break;
                }
                break;
        }
    }
}
