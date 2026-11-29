// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hj3 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bl3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj3(bl3 bl3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = bl3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = bl3Var;
                break;
        }
    }

    @Override // so
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((bl3) obj).W4(f);
                break;
            default:
                bl3 bl3Var = this.c;
                bl3Var.J0 = f;
                ((View) obj).setTranslationY(bl3Var.K0 + f);
                bl3Var.b3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        bl3 bl3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(bl3Var.O);
            default:
                return Float.valueOf(bl3Var.J0);
        }
    }
}
