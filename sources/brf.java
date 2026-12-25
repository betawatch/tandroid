// default package

import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class brf extends cta {
    public final /* synthetic */ byte b = 0;
    public final AbstractMap c;

    public brf(y8g y8gVar, cu2 cu2Var) {
        super((byte) 2);
        cu2Var.getClass();
        this.c = cu2Var;
    }

    @Override // cta, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.b) {
            case 0:
                ((e3) this.c).clear();
                break;
            default:
                Iterator it = iterator();
                while (true) {
                    kyf kyfVar = (kyf) it;
                    if (!kyfVar.hasNext()) {
                        break;
                    } else {
                        kyfVar.next();
                        kyfVar.remove();
                    }
                }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.b;
        AbstractMap abstractMap = this.c;
        switch (b) {
            case 0:
                try {
                    return ((cu2) ((e3) abstractMap).d).entrySet().contains(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            default:
                return ((cu2) abstractMap).containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        switch (this.b) {
            case 1:
                return ((cu2) this.c).keySet().containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        switch (this.b) {
            case 1:
                return this == obj || ((cu2) this.c).keySet().equals(obj);
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        switch (this.b) {
            case 1:
                return ((cu2) this.c).keySet().hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        byte b = this.b;
        AbstractMap abstractMap = this.c;
        switch (b) {
            case 0:
                return ((e3) abstractMap).isEmpty();
            default:
                return ((cu2) abstractMap).isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.b;
        AbstractMap abstractMap = this.c;
        switch (b) {
            case 0:
                return new d3((e3) abstractMap, (byte) 0);
            default:
                return new kyf(this, ((cu2) abstractMap).entrySet().iterator());
        }
    }

    @Override // cta, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Object obj2;
        byte b = this.b;
        AbstractMap abstractMap = this.c;
        switch (b) {
            case 0:
                if (contains(obj)) {
                    Map.Entry entry = (Map.Entry) obj;
                    entry.getClass();
                    Object key = entry.getKey();
                    cu2 cu2Var = ((y8g) ((e3) abstractMap).e).c;
                    cu2Var.getClass();
                    try {
                        obj2 = cu2Var.remove(key);
                    } catch (ClassCastException | NullPointerException unused) {
                        obj2 = null;
                    }
                    Collection collection = (Collection) obj2;
                    if (collection != null) {
                        collection.size();
                        collection.clear();
                    }
                    break;
                }
                break;
            default:
                Collection collection2 = (Collection) ((cu2) abstractMap).remove(obj);
                if (collection2 != null) {
                    int size = collection2.size();
                    collection2.clear();
                    if (size > 0) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // cta, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        switch (this.b) {
            case 0:
                try {
                    if (collection != null) {
                        return rsf.a(this, collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    Iterator it = collection.iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        z |= remove(it.next());
                    }
                    return z;
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // cta, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        int ceil;
        switch (this.b) {
            case 0:
                try {
                    if (collection != null) {
                        return super.retainAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    int size = collection.size();
                    if (size >= 3) {
                        ceil = size < 1073741824 ? (int) Math.ceil(size / 0.75d) : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    } else {
                        if (size < 0) {
                            to6.k(bxb.i(size, "expectedSize cannot be negative but was: "));
                            return false;
                        }
                        ceil = size + 1;
                    }
                    HashSet hashSet = new HashSet(ceil);
                    for (Object obj : collection) {
                        if (contains(obj) && (obj instanceof Map.Entry)) {
                            hashSet.add(((Map.Entry) obj).getKey());
                        }
                    }
                    y8g y8gVar = (y8g) ((e3) this.c).e;
                    brf brfVar = y8gVar.a;
                    if (brfVar == null) {
                        brfVar = new brf(y8gVar, y8gVar.c);
                        y8gVar.a = brfVar;
                    }
                    return brfVar.retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.b;
        AbstractMap abstractMap = this.c;
        switch (b) {
            case 0:
                return ((cu2) ((e3) abstractMap).d).size();
            default:
                return ((cu2) abstractMap).size();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public brf(e3 e3Var) {
        super((byte) 2);
        this.c = e3Var;
    }
}
