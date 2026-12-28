// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class l20 {
    public boolean a;
    public boolean b;
    public boolean c;

    public l20() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final m20 a() {
        if (this.a || !(this.b || this.c)) {
            return new m20(this);
        }
        vce.b("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ l20(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
