// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class b20 {
    public boolean a;
    public boolean b;
    public boolean c;

    public b20() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final c20 a() {
        if (this.a || !(this.b || this.c)) {
            return new c20(this);
        }
        wzb.b("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ b20(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
