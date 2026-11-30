// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gi0 {
    public int a;
    public int b;
    public String c;

    public static h1 a() {
        h1 h1Var = new h1();
        h1Var.b = 0;
        h1Var.c = "";
        return h1Var;
    }

    public final String toString() {
        int i = this.a;
        int i2 = dqd.a;
        wrd wrdVar = nkd.c;
        Integer valueOf = Integer.valueOf(i);
        return se4.r("Response Code: ", (!wrdVar.containsKey(valueOf) ? nkd.b : (nkd) wrdVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
