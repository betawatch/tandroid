// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class f20 {
    public boolean a;
    public boolean b;
    public boolean c;

    public f20() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final g20 a() {
        if (this.a || !(this.b || this.c)) {
            return new g20(this);
        }
        fce.b("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ f20(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
