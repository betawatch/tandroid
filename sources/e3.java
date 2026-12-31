// default package

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class e3 implements Iterator {
    public final /* synthetic */ byte a;
    public final Iterator b;
    public Object c;
    public final /* synthetic */ Object d;

    public e3(n3 n3Var, byte b) {
        this.a = (byte) 3;
        this.d = n3Var;
        Collection collection = n3Var.c;
        this.c = collection;
        this.b = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public final void a() {
        n3 n3Var = (n3) this.d;
        n3Var.g();
        if (n3Var.c == ((Collection) this.c)) {
            return;
        }
        uh.c();
    }

    public final void b() {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 3:
                n3 n3Var = (n3) obj;
                n3Var.zzb();
                if (n3Var.c != ((Collection) this.c)) {
                    uh.c();
                    break;
                }
                break;
            default:
                n3 n3Var2 = (n3) obj;
                n3Var2.zzb();
                if (n3Var2.c != ((Collection) this.c)) {
                    uh.c();
                    break;
                }
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 2:
                a();
                break;
            case 3:
                b();
                break;
            case 5:
                b();
                break;
        }
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.a;
        Object obj = this.d;
        Iterator it = this.b;
        switch (b) {
            case 0:
                Map.Entry entry = (Map.Entry) it.next();
                this.c = (Collection) entry.getValue();
                return ((f3) obj).b(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) it.next();
                this.c = entry2;
                return entry2.getKey();
            case 2:
                a();
                return it.next();
            case 3:
                b();
                return it.next();
            case 4:
                Map.Entry entry3 = (Map.Entry) it.next();
                this.c = (Collection) entry3.getValue();
                Object key = entry3.getKey();
                Collection collection = (Collection) entry3.getValue();
                avi aviVar = (avi) ((f3) obj).e;
                List list = (List) collection;
                return new smg(key, list instanceof RandomAccess ? new foi(aviVar, key, list, null) : new n3(aviVar, key, list, (n3) null));
            case 5:
                b();
                return it.next();
            case 6:
                Map.Entry entry4 = (Map.Entry) it.next();
                this.c = (Collection) entry4.getValue();
                Object key2 = entry4.getKey();
                blg blgVar = (blg) ((f3) obj).e;
                List list2 = (List) ((Collection) entry4.getValue());
                return new kpg(key2, list2 instanceof RandomAccess ? new fjg(blgVar, key2, list2, null) : new n3(blgVar, key2, list2, (n3) null));
            default:
                Map.Entry entry5 = (Map.Entry) it.next();
                this.c = entry5;
                return entry5.getKey();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.a;
        Object obj = this.d;
        Iterator it = this.b;
        switch (b) {
            case 0:
                a7i.p("no calls to next() since the last call to remove()", ((Collection) this.c) != null);
                it.remove();
                ((a3) ((f3) obj).e).f -= ((Collection) this.c).size();
                ((Collection) this.c).clear();
                this.c = null;
                break;
            case 1:
                a7i.p("no calls to next() since the last call to remove()", ((Map.Entry) this.c) != null);
                Collection collection = (Collection) ((Map.Entry) this.c).getValue();
                it.remove();
                ((g3) obj).c.f -= collection.size();
                collection.clear();
                this.c = null;
                break;
            case 2:
                it.remove();
                n3 n3Var = (n3) obj;
                ((a3) n3Var.f).f--;
                n3Var.h();
                break;
            case 3:
                it.remove();
                n3 n3Var2 = (n3) obj;
                blg blgVar = (blg) n3Var2.f;
                blgVar.d--;
                n3Var2.l();
                break;
            case 4:
                if (!(((Collection) this.c) != null)) {
                    une.b("no calls to next() since the last call to remove()");
                    break;
                } else {
                    it.remove();
                    ((Collection) this.c).size();
                    ((Collection) this.c).clear();
                    this.c = null;
                    break;
                }
            case 5:
                it.remove();
                ((n3) obj).l();
                break;
            case 6:
                if (!(((Collection) this.c) != null)) {
                    une.b("no calls to next() since the last call to remove()");
                    break;
                } else {
                    it.remove();
                    ((blg) ((f3) obj).e).d -= ((Collection) this.c).size();
                    ((Collection) this.c).clear();
                    this.c = null;
                    break;
                }
            default:
                Map.Entry entry = (Map.Entry) this.c;
                if (!(entry != null)) {
                    une.b("no calls to next() since the last call to remove()");
                    break;
                } else {
                    Collection collection2 = (Collection) entry.getValue();
                    it.remove();
                    ((yig) obj).c.d -= collection2.size();
                    collection2.clear();
                    this.c = null;
                    break;
                }
        }
    }

    public e3(n3 n3Var, ListIterator listIterator, char c) {
        this.a = (byte) 5;
        this.d = n3Var;
        this.c = n3Var.c;
        this.b = listIterator;
    }

    public /* synthetic */ e3(AbstractSet abstractSet, Iterator it, byte b) {
        this.a = b;
        this.b = it;
        this.d = abstractSet;
    }

    public e3(f3 f3Var, byte b) {
        this.a = (byte) 4;
        this.d = f3Var;
        this.b = ((sp2) f3Var.d).entrySet().iterator();
    }

    public e3(f3 f3Var, char c) {
        this.a = (byte) 6;
        this.d = f3Var;
        this.b = ((sp2) f3Var.d).entrySet().iterator();
    }

    public e3(n3 n3Var, ListIterator listIterator, byte b) {
        this.a = (byte) 3;
        this.d = n3Var;
        this.c = n3Var.c;
        this.b = listIterator;
    }

    public e3(n3 n3Var, char c) {
        Iterator it;
        this.a = (byte) 5;
        this.d = n3Var;
        Collection collection = n3Var.c;
        this.c = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.b = it;
    }

    public e3(n3 n3Var) {
        Iterator it;
        this.a = (byte) 2;
        this.d = n3Var;
        Collection collection = n3Var.c;
        this.c = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.b = it;
    }

    public e3(n3 n3Var, ListIterator listIterator) {
        this.a = (byte) 2;
        this.d = n3Var;
        this.c = n3Var.c;
        this.b = listIterator;
    }

    public e3(f3 f3Var) {
        this.a = (byte) 0;
        this.d = f3Var;
        this.b = f3Var.d.entrySet().iterator();
    }
}
