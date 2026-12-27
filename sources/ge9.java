// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ge9 implements ia4 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public ge9(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 3:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            default:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
        }
    }

    public final void a(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        fe9 fe9Var = new fe9(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        t68 t68Var = (t68) hashMap2.get(obj.getClass());
        if (t68Var != null) {
            t68Var.a(obj, fe9Var);
            return;
        }
        throw new ma4("No encoder for " + obj.getClass());
    }

    @Override // ia4
    public final /* bridge */ /* synthetic */ ia4 c(Class cls, t68 t68Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, t68Var);
                hashMap.remove(cls);
                break;
            case 2:
                hashMap2.put(cls, t68Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, t68Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }

    public ge9(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}
