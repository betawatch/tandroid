// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class no3 extends tp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ gq3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no3(gq3 gq3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = gq3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = gq3Var;
                break;
        }
    }

    @Override // tp
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((gq3) obj).e5(f);
                break;
            default:
                gq3 gq3Var = this.c;
                gq3Var.M0 = f;
                ((View) obj).setTranslationY(gq3Var.N0 + f);
                gq3Var.i3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        gq3 gq3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(gq3Var.R);
            default:
                return Float.valueOf(gq3Var.M0);
        }
    }
}
