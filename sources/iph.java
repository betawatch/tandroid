// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class iph implements lw7 {
    public static final iph a = new iph();
    public static final hd4 b = new hd4("maxMs", c50.o(emg.i(vvg.class, new qtg(1))));
    public static final hd4 c = new hd4("minMs", c50.o(emg.i(vvg.class, new qtg(2))));
    public static final hd4 d = new hd4("avgMs", c50.o(emg.i(vvg.class, new qtg(3))));
    public static final hd4 e = new hd4("firstQuartileMs", c50.o(emg.i(vvg.class, new qtg(4))));
    public static final hd4 f = new hd4("medianMs", c50.o(emg.i(vvg.class, new qtg(5))));
    public static final hd4 g = new hd4("thirdQuartileMs", c50.o(emg.i(vvg.class, new qtg(6))));

    @Override // u44
    public final void a(Object obj, Object obj2) {
        lgi lgiVar = (lgi) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, lgiVar.a);
        mw7Var.a(c, lgiVar.b);
        mw7Var.a(d, lgiVar.c);
        mw7Var.a(e, lgiVar.d);
        mw7Var.a(f, lgiVar.e);
        mw7Var.a(g, lgiVar.f);
    }
}
