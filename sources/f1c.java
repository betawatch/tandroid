// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class f1c extends qy5 {
    public final StringBuilder e;

    public f1c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // qy5
    public final qy5 s() {
        qy5.t(this.e);
        return this;
    }

    @Override // qy5
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
