// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mi3 extends rn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ gk3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi3(gk3 gk3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = gk3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = gk3Var;
                break;
        }
    }

    @Override // rn
    public final void b(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((gk3) obj).V4(f);
                break;
            default:
                gk3 gk3Var = this.c;
                gk3Var.J0 = f;
                ((View) obj).setTranslationY(gk3Var.K0 + f);
                gk3Var.a3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        gk3 gk3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(gk3Var.O);
            default:
                return Float.valueOf(gk3Var.J0);
        }
    }
}
