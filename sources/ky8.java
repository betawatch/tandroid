// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ky8 implements d34 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public ky8(byte b) {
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

    @Override // d34
    public final /* bridge */ /* synthetic */ d34 a(Class cls, vt7 vt7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, vt7Var);
                hashMap.remove(cls);
                break;
            case 2:
                hashMap2.put(cls, vt7Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, vt7Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        jy8 jy8Var = new jy8(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        vt7 vt7Var = (vt7) hashMap2.get(obj.getClass());
        if (vt7Var != null) {
            vt7Var.a(obj, jy8Var);
            return;
        }
        throw new h34("No encoder for " + obj.getClass());
    }

    public ky8(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}
