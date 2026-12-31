// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class tze {
    public final String c;
    public int d;
    public final /* synthetic */ uze e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public tze(uze uzeVar, String str) {
        this.e = uzeVar;
        this.c = str;
        uzeVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : zo6.r(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}
