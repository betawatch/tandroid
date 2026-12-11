// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class r10 {
    public boolean a;
    public boolean b;
    public boolean c;

    public r10() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final s10 a() {
        if (this.a || !(this.b || this.c)) {
            return new s10(this);
        }
        xpb.d("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ r10(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
