// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class a30 {
    public boolean a;
    public boolean b;
    public boolean c;

    public a30() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final b30 a() {
        if (this.a || !(this.b || this.c)) {
            return new b30(this);
        }
        ujd.b("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ a30(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
