// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fo3 extends rp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ yp3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo3(yp3 yp3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = yp3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = yp3Var;
                break;
        }
    }

    @Override // rp
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((yp3) obj).e5(f);
                break;
            default:
                yp3 yp3Var = this.c;
                yp3Var.M0 = f;
                ((View) obj).setTranslationY(yp3Var.N0 + f);
                yp3Var.i3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        yp3 yp3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(yp3Var.R);
            default:
                return Float.valueOf(yp3Var.M0);
        }
    }
}
