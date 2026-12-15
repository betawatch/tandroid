// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class t59 implements k64 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public t59(byte b) {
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

    @Override // k64
    public final /* bridge */ /* synthetic */ k64 a(Class cls, cz7 cz7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, cz7Var);
                hashMap.remove(cls);
                break;
            case 2:
                hashMap2.put(cls, cz7Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, cz7Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        s59 s59Var = new s59(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        cz7 cz7Var = (cz7) hashMap2.get(obj.getClass());
        if (cz7Var != null) {
            cz7Var.a(obj, s59Var);
            return;
        }
        throw new m64("No encoder for " + obj.getClass());
    }

    public t59(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}
