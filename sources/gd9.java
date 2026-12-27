// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gd9 implements ha4 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public gd9(byte b) {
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
        fd9 fd9Var = new fd9(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        f68 f68Var = (f68) hashMap2.get(obj.getClass());
        if (f68Var != null) {
            f68Var.a(obj, fd9Var);
            return;
        }
        throw new la4("No encoder for " + obj.getClass());
    }

    @Override // ha4
    public final /* bridge */ /* synthetic */ ha4 c(Class cls, f68 f68Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, f68Var);
                hashMap.remove(cls);
                break;
            case 2:
                hashMap2.put(cls, f68Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, f68Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }

    public gd9(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}
