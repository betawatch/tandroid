// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        rfe.b("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ l20(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
