// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jmd implements Comparable {
    public final int a;
    public final fmd b;

    public jmd(int i, fmd fmdVar) {
        this.a = i;
        this.b = fmdVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((jmd) obj).a);
    }
}
