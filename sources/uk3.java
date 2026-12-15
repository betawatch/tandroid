// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class uk3 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nm3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk3(nm3 nm3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = nm3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = nm3Var;
                break;
        }
    }

    @Override // so
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((nm3) obj).X4(f);
                break;
            default:
                nm3 nm3Var = this.c;
                nm3Var.J0 = f;
                ((View) obj).setTranslationY(nm3Var.K0 + f);
                nm3Var.b3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        nm3 nm3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(nm3Var.O);
            default:
                return Float.valueOf(nm3Var.J0);
        }
    }
}
