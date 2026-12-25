// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        qac.g("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ c30(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
