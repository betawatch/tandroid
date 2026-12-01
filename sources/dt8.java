// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dt8 implements l19 {
    public final /* synthetic */ byte a = 0;
    public final l19 b;
    public final fo3 c;

    public dt8(fo3 fo3Var, l19 l19Var) {
        this.c = fo3Var;
        this.b = l19Var;
    }

    @Override // m19
    public final Object get() {
        byte b = this.a;
        fo3 fo3Var = this.c;
        l19 l19Var = this.b;
        switch (b) {
            case 0:
                return new ct8((Context) fo3Var.b, (yhc) l19Var.get());
            default:
                return new ve9((rr) l19Var.get(), (qy2) fo3Var.b);
        }
    }

    public dt8(l19 l19Var, fo3 fo3Var) {
        this.b = l19Var;
        this.c = fo3Var;
    }
}
