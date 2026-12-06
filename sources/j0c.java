// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class j0c {
    public final String c;
    public int d;
    public final /* synthetic */ k0c e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public j0c(k0c k0cVar, String str) {
        this.e = k0cVar;
        this.c = str;
        k0cVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : ez6.p(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}
