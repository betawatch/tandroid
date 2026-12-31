// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class g20 {
    public boolean a;
    public boolean b;
    public boolean c;

    public g20() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final h20 a() {
        if (this.a || !(this.b || this.c)) {
            return new h20(this);
        }
        une.b("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ g20(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
