// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
