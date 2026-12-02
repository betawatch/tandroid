// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class k19 implements u44 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public k19(byte b) {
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

    @Override // u44
    public final /* bridge */ /* synthetic */ u44 a(Class cls, hv7 hv7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, hv7Var);
                hashMap.remove(cls);
                break;
            case 2:
                hashMap2.put(cls, hv7Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, hv7Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        j19 j19Var = new j19(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        hv7 hv7Var = (hv7) hashMap2.get(obj.getClass());
        if (hv7Var != null) {
            hv7Var.a(obj, j19Var);
            return;
        }
        throw new w44("No encoder for " + obj.getClass());
    }

    public k19(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}
