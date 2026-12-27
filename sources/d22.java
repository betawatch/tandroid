// default package

import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d22 extends HashMap {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                byte b = ((g22) this.b).w;
                qi9 qi9Var = (qi9) super.get(obj);
                if (qi9Var != null) {
                    return qi9Var;
                }
                f22 f22Var = (f22) obj;
                qi9 qi9Var2 = new qi9(f22Var.c, an.M(b), an.M(b));
                put(f22Var, qi9Var2);
                return qi9Var2;
            default:
                return super.get(obj);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        switch (this.a) {
            case 1:
                String str = (String) obj;
                String str2 = (String) obj2;
                ((zx7) this.b).f.put(str == null ? str : str.toLowerCase(), str2);
                return (String) super.put(str, str2);
            default:
                return super.put(obj, obj2);
        }
    }
}
