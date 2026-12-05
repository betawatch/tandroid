// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class i39 implements q54 {
    public final HashMap a;
    public final HashMap b;

    public i39() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override // q54
    public final /* bridge */ /* synthetic */ q54 a(Class cls, gx7 gx7Var) {
        this.a.put(cls, gx7Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        h39 h39Var = new h39(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        gx7 gx7Var = (gx7) hashMap2.get(obj.getClass());
        if (gx7Var != null) {
            gx7Var.a(obj, h39Var);
            return;
        }
        throw new s54("No encoder for " + obj.getClass());
    }

    public i39(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}
