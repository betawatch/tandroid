// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class j10 {
    public boolean a;
    public boolean b;
    public boolean c;

    public j10() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final k10 a() {
        if (this.a || !(this.b || this.c)) {
            return new k10(this);
        }
        okb.g("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ j10(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
