// default package

import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class iy6 {
    public byte a;
    public String b;
    public gyb e;
    public float c = 0.0f;
    public float d = 24.0f;
    public boolean f = true;
    public final HashMap g = new HashMap();

    public final int a(String str, s65 s65Var, int i) {
        ayb d;
        gyb gybVar = (gyb) this.g.get(str);
        if (gybVar != null) {
            Object c = gybVar.c(s65Var);
            if (c instanceof ayb) {
                return ((ayb) c).a;
            }
            if ((c instanceof String) && (d = gyb.d((String) c)) != null) {
                return d.a;
            }
        }
        return i;
    }

    public final float b(String str, s65 s65Var, float f) {
        gyb gybVar = (gyb) this.g.get(str);
        return gybVar == null ? f : gyb.f(gybVar.c(s65Var), f);
    }

    public final String c(String str, s65 s65Var, String str2) {
        gyb gybVar = (gyb) this.g.get(str);
        if (gybVar != null) {
            Object c = gybVar.c(s65Var);
            String g = c == null ? null : gyb.g(c);
            if (g != null) {
                return g;
            }
        }
        return str2;
    }
}
