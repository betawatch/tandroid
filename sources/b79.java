// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class b79 implements t64 {
    public final HashMap a;
    public final HashMap b;

    public b79() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override // t64
    public final /* bridge */ /* synthetic */ t64 a(Class cls, s08 s08Var) {
        this.a.put(cls, s08Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        a79 a79Var = new a79(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        s08 s08Var = (s08) hashMap2.get(obj.getClass());
        if (s08Var != null) {
            s08Var.a(obj, a79Var);
            return;
        }
        throw new x64("No encoder for " + obj.getClass());
    }

    public b79(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}
