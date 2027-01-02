// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pi3 extends gp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dk3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi3(dk3 dk3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = dk3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = dk3Var;
                break;
        }
    }

    @Override // gp
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((dk3) obj).f5(f);
                break;
            default:
                dk3 dk3Var = this.c;
                dk3Var.M0 = f;
                ((View) obj).setTranslationY(dk3Var.N0 + f);
                dk3Var.i3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        dk3 dk3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(dk3Var.R);
            default:
                return Float.valueOf(dk3Var.M0);
        }
    }
}
