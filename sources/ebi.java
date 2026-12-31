// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ebi implements lw7 {
    public static final ebi a = new ebi();
    public static final hd4 b = new hd4("width", c50.o(emg.i(vvg.class, new qtg(1))));
    public static final hd4 c = new hd4("height", c50.o(emg.i(vvg.class, new qtg(2))));
    public static final hd4 d = new hd4("startX", c50.o(emg.i(vvg.class, new qtg(3))));
    public static final hd4 e = new hd4("startY", c50.o(emg.i(vvg.class, new qtg(4))));

    @Override // u44
    public final void a(Object obj, Object obj2) {
        qpi qpiVar = (qpi) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, qpiVar.a);
        mw7Var.a(c, qpiVar.b);
        mw7Var.a(d, qpiVar.c);
        mw7Var.a(e, qpiVar.d);
    }
}
