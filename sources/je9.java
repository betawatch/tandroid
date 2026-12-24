// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class je9 implements oa4 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public je9(byte b) {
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
        ie9 ie9Var = new ie9(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        y68 y68Var = (y68) hashMap2.get(obj.getClass());
        if (y68Var != null) {
            y68Var.a(obj, ie9Var);
            return;
        }
        throw new sa4("No encoder for " + obj.getClass());
    }

    @Override // oa4
    public final /* bridge */ /* synthetic */ oa4 c(Class cls, y68 y68Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, y68Var);
                hashMap.remove(cls);
                break;
            case 2:
                hashMap2.put(cls, y68Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, y68Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }

    public je9(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}
