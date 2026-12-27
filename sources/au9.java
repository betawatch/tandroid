// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class au9 extends b4 {
    public final boolean m(vk6 vk6Var) {
        v3 v3Var;
        Object obj = this.a;
        if (obj == null) {
            if (vk6Var.isDone()) {
                if (b4.f.b(this, null, b4.h(vk6Var))) {
                    b4.e(this);
                    return true;
                }
                return false;
            }
            y3 y3Var = new y3(this, vk6Var);
            if (b4.f.b(this, null, y3Var)) {
                try {
                    vk6Var.b(y3Var, dv3.a);
                    return true;
                } catch (Throwable th) {
                    try {
                        v3Var = new v3(th);
                    } catch (Throwable unused) {
                        v3Var = v3.b;
                    }
                    b4.f.b(this, y3Var, v3Var);
                    return true;
                }
            }
            obj = this.a;
        }
        if (obj instanceof u3) {
            vk6Var.cancel(((u3) obj).a);
        }
        return false;
    }
}
