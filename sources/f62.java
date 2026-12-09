// default package

import android.location.Location;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f62 implements vv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l62 b;

    public /* synthetic */ f62(l62 l62Var, byte b) {
        this.a = b;
        this.b = l62Var;
    }

    @Override // vv2
    public final void accept(Object obj) {
        byte b = this.a;
        l62 l62Var = this.b;
        switch (b) {
            case 0:
                l62Var.h0((a65) obj);
                break;
            default:
                l62Var.o0((Location) obj);
                break;
        }
    }
}
