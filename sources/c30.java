// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class c30 {
    public boolean a;
    public boolean b;
    public boolean c;

    public c30() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final d30 a() {
        if (this.a || !(this.b || this.c)) {
            return new d30(this);
        }
        w5c.h("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ c30(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
