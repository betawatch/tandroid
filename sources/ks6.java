// default package

import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ks6 {
    public byte a;
    public String b;
    public lob e;
    public float c = 0.0f;
    public float d = 24.0f;
    public boolean f = true;
    public final HashMap g = new HashMap();

    public final int a(String str, m25 m25Var, int i) {
        fob d;
        lob lobVar = (lob) this.g.get(str);
        if (lobVar != null) {
            Object c = lobVar.c(m25Var);
            if (c instanceof fob) {
                return ((fob) c).a;
            }
            if ((c instanceof String) && (d = lob.d((String) c)) != null) {
                return d.a;
            }
        }
        return i;
    }

    public final float b(String str, m25 m25Var, float f) {
        lob lobVar = (lob) this.g.get(str);
        return lobVar == null ? f : lob.f(lobVar.c(m25Var), f);
    }

    public final String c(String str, m25 m25Var, String str2) {
        lob lobVar = (lob) this.g.get(str);
        if (lobVar != null) {
            Object c = lobVar.c(m25Var);
            String g = c == null ? null : lob.g(c);
            if (g != null) {
                return g;
            }
        }
        return str2;
    }
}
