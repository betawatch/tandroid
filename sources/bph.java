// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bph implements vt7 {
    public static final bph a = new bph();
    public static final ob4 b = new ob4("maxMs", b50.o(zlg.i(ovg.class, new jtg(1))));
    public static final ob4 c = new ob4("minMs", b50.o(zlg.i(ovg.class, new jtg(2))));
    public static final ob4 d = new ob4("avgMs", b50.o(zlg.i(ovg.class, new jtg(3))));
    public static final ob4 e = new ob4("firstQuartileMs", b50.o(zlg.i(ovg.class, new jtg(4))));
    public static final ob4 f = new ob4("medianMs", b50.o(zlg.i(ovg.class, new jtg(5))));
    public static final ob4 g = new ob4("thirdQuartileMs", b50.o(zlg.i(ovg.class, new jtg(6))));

    @Override // c34
    public final void a(Object obj, Object obj2) {
        egi egiVar = (egi) obj;
        wt7 wt7Var = (wt7) obj2;
        wt7Var.a(b, egiVar.a);
        wt7Var.a(c, egiVar.b);
        wt7Var.a(d, egiVar.c);
        wt7Var.a(e, egiVar.d);
        wt7Var.a(f, egiVar.e);
        wt7Var.a(g, egiVar.f);
    }
}
