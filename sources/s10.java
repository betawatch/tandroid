// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class s10 {
    public boolean a;
    public boolean b;
    public boolean c;

    public s10() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final t10 a() {
        if (this.a || !(this.b || this.c)) {
            return new t10(this);
        }
        bqb.d("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ s10(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
