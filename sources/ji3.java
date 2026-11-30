// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ji3 extends qn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dk3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji3(dk3 dk3Var, byte b) {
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

    @Override // qn
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((dk3) obj).V4(f);
                break;
            default:
                dk3 dk3Var = this.c;
                dk3Var.J0 = f;
                ((View) obj).setTranslationY(dk3Var.K0 + f);
                dk3Var.a3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        dk3 dk3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(dk3Var.O);
            default:
                return Float.valueOf(dk3Var.J0);
        }
    }
}
