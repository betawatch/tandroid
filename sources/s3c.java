// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class s3c extends t06 {
    public final StringBuilder e;

    public s3c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // t06
    public final t06 s() {
        t06.t(this.e);
        return this;
    }

    @Override // t06
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
