// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class r39 implements u54 {
    public final HashMap a;
    public final HashMap b;

    public r39() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override // u54
    public final /* bridge */ /* synthetic */ u54 a(Class cls, nx7 nx7Var) {
        this.a.put(cls, nx7Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        q39 q39Var = new q39(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        nx7 nx7Var = (nx7) hashMap2.get(obj.getClass());
        if (nx7Var != null) {
            nx7Var.a(obj, q39Var);
            return;
        }
        throw new w54("No encoder for " + obj.getClass());
    }

    public r39(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}
