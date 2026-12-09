// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ik3 extends ro {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bm3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik3(bm3 bm3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = bm3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = bm3Var;
                break;
        }
    }

    @Override // ro
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((bm3) obj).W4(f);
                break;
            default:
                bm3 bm3Var = this.c;
                bm3Var.J0 = f;
                ((View) obj).setTranslationY(bm3Var.K0 + f);
                bm3Var.a3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        bm3 bm3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(bm3Var.O);
            default:
                return Float.valueOf(bm3Var.J0);
        }
    }
}
