// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bme extends f73 {
    public final fu7 b;

    public bme(fu7 fu7Var) {
        super((byte) 4);
        this.b = fu7Var;
    }

    @Override // f73
    public final Object a(Object obj) {
        zy5 zy5Var = (zy5) obj;
        Context b = this.b.b();
        dc5.b.getClass();
        return new y4f(zy5Var, xc5.a(b) >= 204700000 ? new ccd(b, zy5Var) : new q61(b, zy5Var), zxf.c());
    }
}
