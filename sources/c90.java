// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class c90 implements m08 {
    public static final c90 a = new c90();
    public static final pe4 b = pe4.c("processName");
    public static final pe4 c = pe4.c("pid");
    public static final pe4 d = pe4.c("importance");
    public static final pe4 e = pe4.c("defaultProcess");

    @Override // k64
    public final void a(Object obj, Object obj2) {
        zy8 zy8Var = (zy8) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, zy8Var.a);
        n08Var.e(c, zy8Var.b);
        n08Var.e(d, zy8Var.c);
        n08Var.d(e, zy8Var.d);
    }
}
