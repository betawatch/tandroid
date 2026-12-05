// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class i10 {
    public boolean a;
    public boolean b;
    public boolean c;

    public i10() {
        this.a = false;
        this.b = false;
        this.c = false;
    }

    public final j10 a() {
        if (this.a || !(this.b || this.c)) {
            return new j10(this);
        }
        xob.c("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public /* synthetic */ i10(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }
}
