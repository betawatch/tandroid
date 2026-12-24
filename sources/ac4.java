// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ac4 implements le9 {
    public final /* synthetic */ byte a;
    public final up4 b;

    public /* synthetic */ ac4(up4 up4Var, byte b) {
        this.a = b;
        this.b = up4Var;
    }

    @Override // me9
    public final Object get() {
        byte b = this.a;
        up4 up4Var = this.b;
        switch (b) {
            case 0:
                return new zb4((ne9) up4Var.b);
            default:
                return new io6((Context) up4Var.b);
        }
    }
}
