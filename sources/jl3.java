// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jl3 extends ep {
    public final /* synthetic */ byte b;
    public final /* synthetic */ an3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl3(an3 an3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = an3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = an3Var;
                break;
        }
    }

    @Override // ep
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((an3) obj).e5(f);
                break;
            default:
                an3 an3Var = this.c;
                an3Var.M0 = f;
                ((View) obj).setTranslationY(an3Var.N0 + f);
                an3Var.i3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        an3 an3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(an3Var.R);
            default:
                return Float.valueOf(an3Var.M0);
        }
    }
}
