// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class b29 implements q54 {
    public final HashMap a;
    public final HashMap b;

    public b29() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override // q54
    public final /* bridge */ /* synthetic */ q54 a(Class cls, xv7 xv7Var) {
        this.a.put(cls, xv7Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        a29 a29Var = new a29(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        xv7 xv7Var = (xv7) hashMap2.get(obj.getClass());
        if (xv7Var != null) {
            xv7Var.a(obj, a29Var);
            return;
        }
        throw new s54("No encoder for " + obj.getClass());
    }

    public b29(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}
