// default package

import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ro6 {
    public byte a;
    public String b;
    public bhb e;
    public float c = 0.0f;
    public float d = 24.0f;
    public boolean f = true;
    public final HashMap g = new HashMap();

    public final int a(String str, wz4 wz4Var, int i) {
        vgb d;
        bhb bhbVar = (bhb) this.g.get(str);
        if (bhbVar != null) {
            Object c = bhbVar.c(wz4Var);
            if (c instanceof vgb) {
                return ((vgb) c).a;
            }
            if ((c instanceof String) && (d = bhb.d((String) c)) != null) {
                return d.a;
            }
        }
        return i;
    }

    public final float b(String str, wz4 wz4Var, float f) {
        bhb bhbVar = (bhb) this.g.get(str);
        return bhbVar == null ? f : bhb.f(bhbVar.c(wz4Var), f);
    }

    public final String c(String str, wz4 wz4Var, String str2) {
        bhb bhbVar = (bhb) this.g.get(str);
        if (bhbVar != null) {
            Object c = bhbVar.c(wz4Var);
            String g = c == null ? null : bhb.g(c);
            if (g != null) {
                return g;
            }
        }
        return str2;
    }
}
