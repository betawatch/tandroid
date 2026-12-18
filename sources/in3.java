// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class in3 extends to {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bp3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in3(bp3 bp3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = bp3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = bp3Var;
                break;
        }
    }

    @Override // to
    public final void b(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((bp3) obj).e5(f);
                break;
            default:
                bp3 bp3Var = this.c;
                bp3Var.M0 = f;
                ((View) obj).setTranslationY(bp3Var.N0 + f);
                bp3Var.i3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        bp3 bp3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(bp3Var.R);
            default:
                return Float.valueOf(bp3Var.M0);
        }
    }
}
