// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gz8 implements r44 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public gz8(byte b) {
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

    @Override // r44
    public final /* bridge */ /* synthetic */ r44 a(Class cls, et7 et7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, et7Var);
                hashMap.remove(cls);
                break;
            case 2:
                hashMap2.put(cls, et7Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, et7Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        fz8 fz8Var = new fz8(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        et7 et7Var = (et7) hashMap2.get(obj.getClass());
        if (et7Var != null) {
            et7Var.a(obj, fz8Var);
            return;
        }
        throw new t44("No encoder for " + obj.getClass());
    }

    public gz8(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}
