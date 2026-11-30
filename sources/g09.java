// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class g09 implements y34 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public g09(byte b) {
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

    @Override // y34
    public final /* bridge */ /* synthetic */ y34 a(Class cls, cu7 cu7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, cu7Var);
                hashMap.remove(cls);
                break;
            case 2:
                hashMap2.put(cls, cu7Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, cu7Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        f09 f09Var = new f09(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        cu7 cu7Var = (cu7) hashMap2.get(obj.getClass());
        if (cu7Var != null) {
            cu7Var.a(obj, f09Var);
            return;
        }
        throw new a44("No encoder for " + obj.getClass());
    }

    public g09(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}
