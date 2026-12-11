// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hk3 extends ro {
    public final /* synthetic */ byte b;
    public final /* synthetic */ am3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk3(am3 am3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = am3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = am3Var;
                break;
        }
    }

    @Override // ro
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((am3) obj).X4(f);
                break;
            default:
                am3 am3Var = this.c;
                am3Var.J0 = f;
                ((View) obj).setTranslationY(am3Var.K0 + f);
                am3Var.b3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        am3 am3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(am3Var.O);
            default:
                return Float.valueOf(am3Var.J0);
        }
    }
}
