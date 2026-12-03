// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class h10 {
    public boolean a;
    public boolean b;
    public boolean c;

    public h10() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final i10 a() {
        if (this.a || !(this.b || this.c)) {
            return new i10(this);
        }
        jnb.g("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ h10(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
