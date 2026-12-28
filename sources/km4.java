// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class km4 {
    public final int a;
    public final int b;
    public final String c;
    public final byte d;
    public final agc e;
    public TLObject f;
    public im4 g;
    public boolean h;

    /* JADX WARN: Multi-variable type inference failed */
    public km4(int i, int i2, String str) {
        this.h = true;
        this.a = i;
        this.c = str;
        this.e = null;
        this.d = i2;
    }

    public final boolean a() {
        byte b = this.d;
        return b == 0 || b == 1 || b == 2 || b == 3 || b == 5;
    }

    public final boolean b(km4 km4Var) {
        if (this.d != km4Var.d) {
            return a() && km4Var.a();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public km4(int i, int i2, agc agcVar, int i3) {
        this.h = true;
        this.a = i;
        this.b = i2;
        this.e = agcVar;
        this.d = i3;
    }
}
