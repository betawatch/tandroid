// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class i10 {
    public boolean a;
    public boolean b;
    public boolean c;

    public i10() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final j10 a() {
        if (this.a || !(this.b || this.c)) {
            return new j10(this);
        }
        knb.g("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ i10(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
