// default package

import android.location.Location;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b82 implements oy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h82 b;

    public /* synthetic */ b82(h82 h82Var, byte b) {
        this.a = b;
        this.b = h82Var;
    }

    @Override // oy2
    public final void accept(Object obj) {
        byte b = this.a;
        h82 h82Var = this.b;
        switch (b) {
            case 0:
                h82Var.h0((sc5) obj);
                break;
            default:
                h82Var.o0((Location) obj);
                break;
        }
    }
}
