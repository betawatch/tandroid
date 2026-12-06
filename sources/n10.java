// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class n10 {
    public boolean a;
    public boolean b;
    public boolean c;

    public n10() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final o10 a() {
        if (this.a || !(this.b || this.c)) {
            return new o10(this);
        }
        fpb.c("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ n10(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
