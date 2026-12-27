// default package

import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ic0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new kud();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public ic0(sd4 sd4Var, md4 md4Var, rzb rzbVar, int i, int i2, int i3, int i4) {
        this.a = sd4Var;
        this.c = md4Var;
        this.d = rzbVar;
        this.f = rzbVar.a(sd4Var.t, new fv3(this, (byte) 2));
        this.g = new pwb(this, i);
        this.h = new qwb(this, i2);
        this.i = new rwb(this, i3);
        this.j = new swb(this, i4);
        r50 r50Var = new r50(this, (byte) 3);
        this.b = r50Var;
        sd4Var.m.a(r50Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            ujd.b("Property \"autoMetadata\" has not been set");
        }
    }

    public final jc0 b() {
        String str = ((String) this.a) == null ? " transportName" : "";
        if (((da4) this.e) == null) {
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
            return new jc0((String) this.a, (Integer) this.c, (da4) this.e, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (HashMap) this.h, (Integer) this.d, (String) this.b, (byte[]) this.i, (byte[]) this.j);
        }
        ujd.b("Missing required properties:".concat(str));
        return null;
    }
}
