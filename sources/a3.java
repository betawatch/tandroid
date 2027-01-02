// default package

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class a3 extends s3 implements Serializable {
    public final transient Map e;
    public transient int f;

    public a3(Map map) {
        d7i.f(map.isEmpty());
        this.e = map;
    }

    @Override // s3
    public final void b() {
        Map map = this.e;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f = 0;
    }

    @Override // s3
    public Map d() {
        return new f3(this, this.e, (byte) 0);
    }

    @Override // s3
    public Set f() {
        return new g3(this, this.e);
    }

    @Override // s3
    public final Collection g() {
        return super.g();
    }

    @Override // s3
    public final Iterator h() {
        return new c3(this, (byte) 1);
    }

    @Override // s3
    public final Collection i(Object obj) {
        Collection collection = (Collection) this.e.get(obj);
        if (collection == null) {
            collection = m();
        }
        List list = (List) collection;
        return list instanceof RandomAccess ? new j3(this, obj, list, null) : new n3(this, obj, list, (n3) null);
    }

    @Override // s3
    public final int l() {
        return this.f;
    }

    public Collection m() {
        return new ArrayList(3);
    }

    public final boolean n(Object obj, Object obj2) {
        Map map = this.e;
        Collection collection = (Collection) map.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f++;
            return true;
        }
        Collection m = m();
        if (!m.add(obj2)) {
            ig7.j("New Collection violated the Collection spec");
            return false;
        }
        this.f++;
        map.put(obj, m);
        return true;
    }
}
