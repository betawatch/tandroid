// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        knb.g("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ h10(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
