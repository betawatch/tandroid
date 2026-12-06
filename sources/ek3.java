// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ek3 extends ko {
    public final /* synthetic */ byte b;
    public final /* synthetic */ xl3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek3(xl3 xl3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = xl3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = xl3Var;
                break;
        }
    }

    @Override // ko
    public final void b(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((xl3) obj).W4(f);
                break;
            default:
                xl3 xl3Var = this.c;
                xl3Var.J0 = f;
                ((View) obj).setTranslationY(xl3Var.K0 + f);
                xl3Var.a3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        xl3 xl3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(xl3Var.O);
            default:
                return Float.valueOf(xl3Var.J0);
        }
    }
}
