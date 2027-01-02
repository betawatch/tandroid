// default package

import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class mm6 {
    public byte a;
    public String b;
    public tbb e;
    public float c = 0.0f;
    public float d = 24.0f;
    public boolean f = true;
    public final HashMap g = new HashMap();

    public final int a(String str, by4 by4Var, int i) {
        nbb d;
        tbb tbbVar = (tbb) this.g.get(str);
        if (tbbVar != null) {
            Object c = tbbVar.c(by4Var);
            if (c instanceof nbb) {
                return ((nbb) c).a;
            }
            if ((c instanceof String) && (d = tbb.d((String) c)) != null) {
                return d.a;
            }
        }
        return i;
    }

    public final float b(String str, by4 by4Var, float f) {
        tbb tbbVar = (tbb) this.g.get(str);
        return tbbVar == null ? f : tbb.f(tbbVar.c(by4Var), f);
    }

    public final String c(String str, by4 by4Var, String str2) {
        tbb tbbVar = (tbb) this.g.get(str);
        if (tbbVar != null) {
            Object c = tbbVar.c(by4Var);
            String g = c == null ? null : tbb.g(c);
            if (g != null) {
                return g;
            }
        }
        return str2;
    }
}
