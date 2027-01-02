// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class o8g implements Comparable {
    public final int a;
    public final k8g b;

    public o8g(int i, k8g k8gVar) {
        this.a = i;
        this.b = k8gVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.a, ((o8g) obj).a);
    }
}
