// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j59 implements s64 {
    public final HashMap a;
    public final HashMap b;

    public j59() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override // s64
    public final /* bridge */ /* synthetic */ s64 a(Class cls, mz7 mz7Var) {
        this.a.put(cls, mz7Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        i59 i59Var = new i59(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        mz7 mz7Var = (mz7) hashMap2.get(obj.getClass());
        if (mz7Var != null) {
            mz7Var.a(obj, i59Var);
            return;
        }
        throw new w64("No encoder for " + obj.getClass());
    }

    public j59(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}
