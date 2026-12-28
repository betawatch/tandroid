// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class il3 extends ep {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zm3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il3(zm3 zm3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = zm3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = zm3Var;
                break;
        }
    }

    @Override // ep
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((zm3) obj).e5(f);
                break;
            default:
                zm3 zm3Var = this.c;
                zm3Var.M0 = f;
                ((View) obj).setTranslationY(zm3Var.N0 + f);
                zm3Var.i3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        zm3 zm3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(zm3Var.R);
            default:
                return Float.valueOf(zm3Var.M0);
        }
    }
}
