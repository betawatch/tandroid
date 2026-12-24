// default package

import java.util.HashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class gs6 {
    public byte a;
    public String b;
    public mqb e;
    public float c = 0.0f;
    public float d = 24.0f;
    public boolean f = true;
    public final HashMap g = new HashMap();

    public final int a(String str, r15 r15Var, int i) {
        gqb d;
        mqb mqbVar = (mqb) this.g.get(str);
        if (mqbVar != null) {
            Object c = mqbVar.c(r15Var);
            if (c instanceof gqb) {
                return ((gqb) c).a;
            }
            if ((c instanceof String) && (d = mqb.d((String) c)) != null) {
                return d.a;
            }
        }
        return i;
    }

    public final float b(String str, r15 r15Var, float f) {
        mqb mqbVar = (mqb) this.g.get(str);
        return mqbVar == null ? f : mqb.f(mqbVar.c(r15Var), f);
    }

    public final String c(String str, r15 r15Var, String str2) {
        mqb mqbVar = (mqb) this.g.get(str);
        if (mqbVar != null) {
            Object c = mqbVar.c(r15Var);
            String g = c == null ? null : mqb.g(c);
            if (g != null) {
                return g;
            }
        }
        return str2;
    }
}
