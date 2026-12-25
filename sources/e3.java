// default package

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class e3 extends AbstractMap {
    public final /* synthetic */ byte a;
    public transient AbstractSet b;
    public transient AbstractCollection c;
    public final transient Map d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ e3(Serializable serializable, Map map, byte b) {
        this.a = b;
        this.e = serializable;
        this.d = map;
    }

    public final t06 b(Map.Entry entry) {
        Object key = entry.getKey();
        z2 z2Var = (z2) this.e;
        List list = (List) ((Collection) entry.getValue());
        return new t06(key, list instanceof RandomAccess ? new i3(z2Var, key, list, null) : new m3(z2Var, key, list, (m3) null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                z2 z2Var = (z2) serializable;
                if (map != z2Var.e) {
                    d3 d3Var = new d3(this);
                    while (d3Var.hasNext()) {
                        d3Var.next();
                        d3Var.remove();
                    }
                    break;
                } else {
                    z2Var.b();
                    break;
                }
            case 1:
                cu2 cu2Var = (cu2) map;
                cu2 cu2Var2 = ((y8g) serializable).c;
                if (cu2Var != cu2Var2) {
                    d3 d3Var2 = new d3(this, (byte) 0);
                    while (d3Var2.hasNext()) {
                        d3Var2.next();
                        d3Var2.remove();
                    }
                    break;
                } else {
                    Iterator it = cu2Var2.values().iterator();
                    while (it.hasNext()) {
                        ((Collection) it.next()).clear();
                    }
                    cu2Var2.clear();
                    break;
                }
            default:
                cu2 cu2Var3 = (cu2) map;
                vyd vydVar = (vyd) serializable;
                cu2 cu2Var4 = vydVar.c;
                if (cu2Var3 != cu2Var4) {
                    d3 d3Var3 = new d3(this, (char) 0);
                    while (d3Var3.hasNext()) {
                        d3Var3.next();
                        d3Var3.remove();
                    }
                    break;
                } else {
                    Iterator it2 = cu2Var4.values().iterator();
                    while (it2.hasNext()) {
                        ((Collection) it2.next()).clear();
                    }
                    cu2Var4.clear();
                    vydVar.d = 0;
                    break;
                }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        byte b = this.a;
        Map map = this.d;
        switch (b) {
            case 0:
                map.getClass();
                try {
                    return map.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            case 1:
                cu2 cu2Var = (cu2) map;
                cu2Var.getClass();
                try {
                    return cu2Var.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    return false;
                }
            default:
                cu2 cu2Var2 = (cu2) map;
                cu2Var2.getClass();
                try {
                    return cu2Var2.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused3) {
                    return false;
                }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                c3 c3Var = (c3) this.b;
                if (c3Var != null) {
                    return c3Var;
                }
                c3 c3Var2 = new c3(this, (byte) 0);
                this.b = c3Var2;
                return c3Var2;
            case 1:
                brf brfVar = (brf) this.b;
                if (brfVar != null) {
                    return brfVar;
                }
                brf brfVar2 = new brf(this);
                this.b = brfVar2;
                return brfVar2;
            default:
                z7g z7gVar = (z7g) this.b;
                if (z7gVar != null) {
                    return z7gVar;
                }
                z7g z7gVar2 = new z7g(this);
                this.b = z7gVar2;
                return z7gVar2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        switch (this.a) {
            case 0:
                if (this == obj || this.d.equals(obj)) {
                }
                break;
            case 1:
                if (this == obj || ((cu2) this.d).equals(obj)) {
                }
                break;
            default:
                if (this == obj || ((cu2) this.d).equals(obj)) {
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object obj3;
        Object obj4;
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                map.getClass();
                try {
                    obj2 = map.get(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    obj2 = null;
                }
                Collection collection = (Collection) obj2;
                if (collection != null) {
                    z2 z2Var = (z2) serializable;
                    List list = (List) collection;
                    break;
                }
                break;
            case 1:
                cu2 cu2Var = (cu2) map;
                cu2Var.getClass();
                try {
                    obj3 = cu2Var.get(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    obj3 = null;
                }
                Collection collection2 = (Collection) obj3;
                if (collection2 != null) {
                    y8g y8gVar = (y8g) serializable;
                    List list2 = (List) collection2;
                    break;
                }
                break;
            default:
                cu2 cu2Var2 = (cu2) map;
                cu2Var2.getClass();
                try {
                    obj4 = cu2Var2.get(obj);
                } catch (ClassCastException | NullPointerException unused3) {
                    obj4 = null;
                }
                Collection collection3 = (Collection) obj4;
                if (collection3 != null) {
                    vyd vydVar = (vyd) serializable;
                    List list3 = (List) collection3;
                    break;
                }
                break;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        switch (this.a) {
        }
        return ((cu2) this.d).hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        byte b = this.a;
        Serializable serializable = this.e;
        switch (b) {
            case 0:
                return ((z2) serializable).j();
            case 1:
                y8g y8gVar = (y8g) serializable;
                brf brfVar = y8gVar.a;
                if (brfVar != null) {
                    return brfVar;
                }
                brf brfVar2 = new brf(y8gVar, y8gVar.c);
                y8gVar.a = brfVar2;
                return brfVar2;
            default:
                vyd vydVar = (vyd) serializable;
                swd swdVar = vydVar.a;
                if (swdVar != null) {
                    return swdVar;
                }
                swd swdVar2 = new swd(vydVar, vydVar.c);
                vydVar.a = swdVar2;
                return swdVar2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                z2 z2Var = (z2) serializable;
                Collection collection = (Collection) map.remove(obj);
                if (collection == null) {
                    return null;
                }
                Collection m = z2Var.m();
                m.addAll(collection);
                z2Var.f -= collection.size();
                collection.clear();
                return m;
            case 1:
                Collection collection2 = (Collection) ((cu2) map).remove(obj);
                if (collection2 == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(3);
                arrayList.addAll(collection2);
                collection2.size();
                collection2.clear();
                return arrayList;
            default:
                vyd vydVar = (vyd) serializable;
                Collection collection3 = (Collection) ((cu2) map).remove(obj);
                if (collection3 == null) {
                    return null;
                }
                ArrayList arrayList2 = new ArrayList(3);
                arrayList2.addAll(collection3);
                vydVar.d -= collection3.size();
                collection3.clear();
                return arrayList2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        switch (this.a) {
        }
        return ((cu2) this.d).size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        switch (this.a) {
        }
        return ((cu2) this.d).toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        switch (this.a) {
            case 0:
                q3 q3Var = (q3) this.c;
                if (q3Var != null) {
                    return q3Var;
                }
                q3 q3Var2 = new q3((AbstractMap) this, (byte) 3);
                this.c = q3Var2;
                return q3Var2;
            case 1:
                q3 q3Var3 = (q3) this.c;
                if (q3Var3 != null) {
                    return q3Var3;
                }
                q3 q3Var4 = new q3((AbstractMap) this, (byte) 6);
                this.c = q3Var4;
                return q3Var4;
            default:
                q3 q3Var5 = (q3) this.c;
                if (q3Var5 != null) {
                    return q3Var5;
                }
                q3 q3Var6 = new q3((AbstractMap) this, (byte) 7);
                this.c = q3Var6;
                return q3Var6;
        }
    }
}
