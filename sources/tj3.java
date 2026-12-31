// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tj3 extends gp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jl3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj3(jl3 jl3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = jl3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = jl3Var;
                break;
        }
    }

    @Override // gp
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((jl3) obj).f5(f);
                break;
            default:
                jl3 jl3Var = this.c;
                jl3Var.M0 = f;
                ((View) obj).setTranslationY(jl3Var.N0 + f);
                jl3Var.i3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        jl3 jl3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(jl3Var.R);
            default:
                return Float.valueOf(jl3Var.M0);
        }
    }
}
