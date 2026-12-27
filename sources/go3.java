// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class go3 extends rp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zp3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go3(zp3 zp3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = zp3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = zp3Var;
                break;
        }
    }

    @Override // rp
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((zp3) obj).e5(f);
                break;
            default:
                zp3 zp3Var = this.c;
                zp3Var.M0 = f;
                ((View) obj).setTranslationY(zp3Var.N0 + f);
                zp3Var.i3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        zp3 zp3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(zp3Var.R);
            default:
                return Float.valueOf(zp3Var.M0);
        }
    }
}
