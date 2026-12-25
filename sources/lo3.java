// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lo3 extends tp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ eq3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo3(eq3 eq3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = eq3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = eq3Var;
                break;
        }
    }

    @Override // tp
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((eq3) obj).e5(f);
                break;
            default:
                eq3 eq3Var = this.c;
                eq3Var.M0 = f;
                ((View) obj).setTranslationY(eq3Var.N0 + f);
                eq3Var.i3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        eq3 eq3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(eq3Var.R);
            default:
                return Float.valueOf(eq3Var.M0);
        }
    }
}
