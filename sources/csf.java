// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class csf {
    public static final fra a(fra fraVar, q6g q6gVar) {
        fraVar.getClass();
        q6gVar.getClass();
        if (!q46.a(fraVar.e(), hra.b)) {
            return fraVar.isInline() ? a(fraVar.i(0), q6gVar) : fraVar;
        }
        g2f.a(fraVar);
        return fraVar;
    }

    public static final ord b(r96 r96Var, fra fraVar) {
        fraVar.getClass();
        fnf e = fraVar.e();
        if (e instanceof xz8) {
            return ord.f;
        }
        if (q46.a(e, txb.c)) {
            return ord.d;
        }
        if (!q46.a(e, txb.d)) {
            return ord.c;
        }
        fra a = a(fraVar.i(0), r96Var.b);
        fnf e2 = a.e();
        if ((e2 instanceof t39) || q46.a(e2, hra.c)) {
            return ord.e;
        }
        throw new x96("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
