// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class fj3 extends qn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ yk3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj3(yk3 yk3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = yk3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = yk3Var;
                break;
        }
    }

    @Override // qn
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((yk3) obj).W4(f);
                break;
            default:
                yk3 yk3Var = this.c;
                yk3Var.J0 = f;
                ((View) obj).setTranslationY(yk3Var.K0 + f);
                yk3Var.b3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        yk3 yk3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(yk3Var.O);
            default:
                return Float.valueOf(yk3Var.J0);
        }
    }
}
