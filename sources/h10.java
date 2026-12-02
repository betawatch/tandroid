// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class h10 {
    public boolean a;
    public boolean b;
    public boolean c;

    public h10() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final i10 a() {
        if (this.a || !(this.b || this.c)) {
            return new i10(this);
        }
        knb.g("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ h10(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
