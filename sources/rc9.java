// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rc9 implements h94 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public rc9(byte b) {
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

    @Override // h94
    public final /* bridge */ /* synthetic */ h94 a(Class cls, j58 j58Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, j58Var);
                hashMap.remove(cls);
                break;
            case 2:
                hashMap2.put(cls, j58Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, j58Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        qc9 qc9Var = new qc9(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        j58 j58Var = (j58) hashMap2.get(obj.getClass());
        if (j58Var != null) {
            j58Var.a(obj, qc9Var);
            return;
        }
        throw new l94("No encoder for " + obj.getClass());
    }

    public rc9(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}
