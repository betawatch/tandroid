// default package

import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mb0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new aze();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public mb0(m64 m64Var, g64 g64Var, peb pebVar, int i, int i2, int i3, int i4) {
        this.a = m64Var;
        this.c = g64Var;
        this.d = pebVar;
        this.f = pebVar.a(m64Var.t, new hp3(this, (byte) 2));
        this.g = new ibb(this, i);
        this.h = new oc(this, i2);
        this.i = new jbb(this, i3);
        this.j = new kbb(this, i4);
        w40 w40Var = new w40(this, (byte) 3);
        this.b = w40Var;
        m64Var.m.a(w40Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            fce.b("Property \"autoMetadata\" has not been set");
        }
    }

    public final nb0 b() {
        String str = ((String) this.a) == null ? " transportName" : "";
        if (((z24) this.e) == null) {
            str = str.concat(" encodedPayload");
        }
        if (((Long) this.f) == null) {
            str = str.concat(" eventMillis");
        }
        if (((Long) this.g) == null) {
            str = str.concat(" uptimeMillis");
        }
        if (((HashMap) this.h) == null) {
            str = str.concat(" autoMetadata");
        }
        if (str.isEmpty()) {
            return new nb0((String) this.a, (Integer) this.c, (z24) this.e, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (HashMap) this.h, (Integer) this.d, (String) this.b, (byte[]) this.i, (byte[]) this.j);
        }
        fce.b("Missing required properties:".concat(str));
        return null;
    }
}
