// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class kd9 implements ma4 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public kd9(byte b) {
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
        jd9 jd9Var = new jd9(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        k68 k68Var = (k68) hashMap2.get(obj.getClass());
        if (k68Var != null) {
            k68Var.a(obj, jd9Var);
            return;
        }
        throw new qa4("No encoder for " + obj.getClass());
    }

    @Override // ma4
    public final /* bridge */ /* synthetic */ ma4 c(Class cls, k68 k68Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, k68Var);
                hashMap.remove(cls);
                break;
            case 2:
                hashMap2.put(cls, k68Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, k68Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }

    public kd9(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}
