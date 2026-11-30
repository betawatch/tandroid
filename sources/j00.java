// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        wtb.i("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ j00(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
