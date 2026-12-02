// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class u00 {
    public boolean a;
    public boolean b;
    public boolean c;

    public u00() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final v00 a() {
        if (this.a || !(this.b || this.c)) {
            return new v00(this);
        }
        rmb.g("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ u00(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
