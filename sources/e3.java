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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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

    public final es5 b(Map.Entry entry) {
        Object key = entry.getKey();
        hn7 hn7Var = (hn7) this.e;
        List list = (List) ((Collection) entry.getValue());
        return new es5(key, list instanceof RandomAccess ? new i3(hn7Var, key, list, null) : new m3(hn7Var, key, list, (m3) null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                hn7 hn7Var = (hn7) serializable;
                if (map != hn7Var.e) {
                    d3 d3Var = new d3(this);
                    while (d3Var.hasNext()) {
                        d3Var.next();
                        d3Var.remove();
                    }
                    break;
                } else {
                    hn7Var.b();
                    break;
                }
            case 1:
                br2 br2Var = (br2) map;
                br2 br2Var2 = ((dtf) serializable).c;
                if (br2Var != br2Var2) {
                    d3 d3Var2 = new d3(this, (byte) 0);
                    while (d3Var2.hasNext()) {
                        d3Var2.next();
                        d3Var2.remove();
                    }
                    break;
                } else {
                    Iterator it = br2Var2.values().iterator();
                    while (it.hasNext()) {
                        ((Collection) it.next()).clear();
                    }
                    br2Var2.clear();
                    break;
                }
            default:
                br2 br2Var3 = (br2) map;
                uid uidVar = (uid) serializable;
                br2 br2Var4 = uidVar.c;
                if (br2Var3 != br2Var4) {
                    d3 d3Var3 = new d3(this, (char) 0);
                    while (d3Var3.hasNext()) {
                        d3Var3.next();
                        d3Var3.remove();
                    }
                    break;
                } else {
                    Iterator it2 = br2Var4.values().iterator();
                    while (it2.hasNext()) {
                        ((Collection) it2.next()).clear();
                    }
                    br2Var4.clear();
                    uidVar.d = 0;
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
                br2 br2Var = (br2) map;
                br2Var.getClass();
                try {
                    return br2Var.containsKey(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    return false;
                }
            default:
                br2 br2Var2 = (br2) map;
                br2Var2.getClass();
                try {
                    return br2Var2.containsKey(obj);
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
                gbf gbfVar = (gbf) this.b;
                if (gbfVar != null) {
                    return gbfVar;
                }
                gbf gbfVar2 = new gbf(this);
                this.b = gbfVar2;
                return gbfVar2;
            default:
                esf esfVar = (esf) this.b;
                if (esfVar != null) {
                    return esfVar;
                }
                esf esfVar2 = new esf(this);
                this.b = esfVar2;
                return esfVar2;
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
                if (this == obj || ((br2) this.d).equals(obj)) {
                }
                break;
            default:
                if (this == obj || ((br2) this.d).equals(obj)) {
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
                    hn7 hn7Var = (hn7) serializable;
                    List list = (List) collection;
                    break;
                }
                break;
            case 1:
                br2 br2Var = (br2) map;
                br2Var.getClass();
                try {
                    obj3 = br2Var.get(obj);
                } catch (ClassCastException | NullPointerException unused2) {
                    obj3 = null;
                }
                Collection collection2 = (Collection) obj3;
                if (collection2 != null) {
                    dtf dtfVar = (dtf) serializable;
                    List list2 = (List) collection2;
                    break;
                }
                break;
            default:
                br2 br2Var2 = (br2) map;
                br2Var2.getClass();
                try {
                    obj4 = br2Var2.get(obj);
                } catch (ClassCastException | NullPointerException unused3) {
                    obj4 = null;
                }
                Collection collection3 = (Collection) obj4;
                if (collection3 != null) {
                    uid uidVar = (uid) serializable;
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
        return ((br2) this.d).hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        byte b = this.a;
        Serializable serializable = this.e;
        switch (b) {
            case 0:
                return ((hn7) serializable).j();
            case 1:
                dtf dtfVar = (dtf) serializable;
                gbf gbfVar = dtfVar.a;
                if (gbfVar != null) {
                    return gbfVar;
                }
                gbf gbfVar2 = new gbf(dtfVar, dtfVar.c);
                dtfVar.a = gbfVar2;
                return gbfVar2;
            default:
                uid uidVar = (uid) serializable;
                ogd ogdVar = uidVar.a;
                if (ogdVar != null) {
                    return ogdVar;
                }
                ogd ogdVar2 = new ogd(uidVar, uidVar.c);
                uidVar.a = ogdVar2;
                return ogdVar2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        byte b = this.a;
        Serializable serializable = this.e;
        Map map = this.d;
        switch (b) {
            case 0:
                hn7 hn7Var = (hn7) serializable;
                Collection collection = (Collection) map.remove(obj);
                if (collection == null) {
                    return null;
                }
                Collection m = hn7Var.m();
                m.addAll(collection);
                hn7Var.f -= collection.size();
                collection.clear();
                return m;
            case 1:
                Collection collection2 = (Collection) ((br2) map).remove(obj);
                if (collection2 == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(3);
                arrayList.addAll(collection2);
                collection2.size();
                collection2.clear();
                return arrayList;
            default:
                uid uidVar = (uid) serializable;
                Collection collection3 = (Collection) ((br2) map).remove(obj);
                if (collection3 == null) {
                    return null;
                }
                ArrayList arrayList2 = new ArrayList(3);
                arrayList2.addAll(collection3);
                uidVar.d -= collection3.size();
                collection3.clear();
                return arrayList2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        switch (this.a) {
        }
        return ((br2) this.d).size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        switch (this.a) {
        }
        return ((br2) this.d).toString();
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
