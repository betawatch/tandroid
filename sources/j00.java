// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class j00 {
    public boolean a;
    public boolean b;
    public boolean c;

    public j00() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final k00 a() {
        if (this.a || !(this.b || this.c)) {
            return new k00(this);
        }
        llb.g("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ j00(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
