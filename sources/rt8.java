// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class rt8 {
    public final String a;
    public final String b;
    public final int c;

    public rt8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rt8)) {
            return false;
        }
        rt8 rt8Var = (rt8) obj;
        return this.a.equals(rt8Var.a) && this.b.equals(rt8Var.b);
    }

    public final int hashCode() {
        return this.c;
    }
}
