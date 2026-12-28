// default package

import j$.util.Map;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class o9g implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ o9g(byte b) {
        this.a = b;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [short[], byte[]], vars: [r5v5 ??, r5v11 ??, r5v6 ??, r5v8 ??, r5v7 ??, r5v9 ??, r5v10 ??, r5v13 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.rerun(InitCodeVariables.java:36)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:695)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    public static void b(java.util.Set r18) {
        /*
            Method dump skipped, instructions count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o9g.b(java.util.Set):void");
    }

    @Override // java.util.Map
    public final void clear() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        byte b = this.a;
        return Map.-CC.$default$compute(this, obj, biFunction);
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        byte b = this.a;
        return Map.-CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        byte b = this.a;
        return Map.-CC.$default$computeIfPresent(this, obj, biFunction);
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.a) {
            case 0:
                if (get(obj) != null) {
                }
                break;
            case 1:
                if (get(obj) != null) {
                }
                break;
            case 2:
                if (get(obj) != null) {
                }
                break;
            case 3:
                if (get(obj) != null) {
                }
                break;
            case 4:
                if (get(obj) != null) {
                }
                break;
            case 5:
                if (get(obj) != null) {
                }
                break;
            default:
                if (get(obj) != null) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.a) {
            case 0:
                abg abgVar = (abg) this.d;
                if (abgVar == null) {
                    dbg dbgVar = (dbg) this;
                    abg abgVar2 = new abg(1, dbgVar.h, dbgVar.f);
                    this.d = abgVar2;
                    abgVar = abgVar2;
                }
                return abgVar.contains(obj);
            case 1:
                ogg oggVar = (ogg) this.d;
                if (oggVar == null) {
                    ogg oggVar2 = new ogg(1, ((rgg) this).e);
                    this.d = oggVar2;
                    oggVar = oggVar2;
                }
                return oggVar.contains(obj);
            case 2:
                gig gigVar = (gig) this.d;
                if (gigVar == null) {
                    gig gigVar2 = new gig(1, ((mig) this).e);
                    this.d = gigVar2;
                    gigVar = gigVar2;
                }
                return gigVar.contains(obj);
            case 3:
                qkg qkgVar = (qkg) this.d;
                if (qkgVar == null) {
                    wkg wkgVar = (wkg) this;
                    qkg qkgVar2 = new qkg(1, wkgVar.h, wkgVar.f);
                    this.d = qkgVar2;
                    qkgVar = qkgVar2;
                }
                return qkgVar.contains(obj);
            case 4:
                w8h w8hVar = (w8h) this.d;
                if (w8hVar == null) {
                    c9h c9hVar = (c9h) this;
                    w8h w8hVar2 = new w8h(1, c9hVar.h, c9hVar.f);
                    this.d = w8hVar2;
                    w8hVar = w8hVar2;
                }
                return w8hVar.contains(obj);
            case 5:
                tji tjiVar = (tji) this.d;
                if (tjiVar == null) {
                    tji tjiVar2 = new tji(1, ((aki) this).e);
                    this.d = tjiVar2;
                    tjiVar = tjiVar2;
                }
                return tjiVar.contains(obj);
            default:
                e8g e8gVar = (e8g) this.d;
                if (e8gVar == null) {
                    e8g e8gVar2 = new e8g(1, ((n8g) this).e);
                    this.d = e8gVar2;
                    e8gVar = e8gVar2;
                }
                return e8gVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                uag uagVar = (uag) this.b;
                if (uagVar != null) {
                    return uagVar;
                }
                dbg dbgVar = (dbg) this;
                uag uagVar2 = new uag(dbgVar, dbgVar.f, dbgVar.h);
                this.b = uagVar2;
                return uagVar2;
            case 1:
                hgg hggVar = (hgg) this.b;
                if (hggVar != null) {
                    return hggVar;
                }
                rgg rggVar = (rgg) this;
                hgg hggVar2 = new hgg(rggVar, rggVar.e);
                this.b = hggVar2;
                return hggVar2;
            case 2:
                xhg xhgVar = (xhg) this.b;
                if (xhgVar != null) {
                    return xhgVar;
                }
                mig migVar = (mig) this;
                xhg xhgVar2 = new xhg(migVar, migVar.e);
                this.b = xhgVar2;
                return xhgVar2;
            case 3:
                hkg hkgVar = (hkg) this.b;
                if (hkgVar != null) {
                    return hkgVar;
                }
                wkg wkgVar = (wkg) this;
                hkg hkgVar2 = new hkg(wkgVar, wkgVar.f, wkgVar.h);
                this.b = hkgVar2;
                return hkgVar2;
            case 4:
                y7h y7hVar = (y7h) this.b;
                if (y7hVar != null) {
                    return y7hVar;
                }
                c9h c9hVar = (c9h) this;
                y7h y7hVar2 = new y7h(c9hVar, c9hVar.f, c9hVar.h);
                this.b = y7hVar2;
                return y7hVar2;
            case 5:
                vii viiVar = (vii) this.b;
                if (viiVar != null) {
                    return viiVar;
                }
                aki akiVar = (aki) this;
                vii viiVar2 = new vii(akiVar, akiVar.e);
                this.b = viiVar2;
                return viiVar2;
            default:
                n7g n7gVar = (n7g) this.b;
                if (n7gVar != null) {
                    return n7gVar;
                }
                n8g n8gVar = (n8g) this;
                n7g n7gVar2 = new n7g(n8gVar, n8gVar.e);
                this.b = n7gVar2;
                return n7gVar2;
        }
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        switch (this.a) {
            case 0:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 1:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 2:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 3:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 4:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 5:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            default:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return entrySet().equals(((java.util.Map) obj).entrySet());
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ void forEach(BiConsumer biConsumer) {
        byte b = this.a;
        Map.-CC.$default$forEach(this, biConsumer);
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map, j$.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Object obj3 = get(obj);
                return obj3 != null ? obj3 : obj2;
            case 1:
                Object obj4 = get(obj);
                return obj4 != null ? obj4 : obj2;
            case 2:
                Object obj5 = get(obj);
                return obj5 != null ? obj5 : obj2;
            case 3:
                Object obj6 = get(obj);
                return obj6 != null ? obj6 : obj2;
            case 4:
                Object obj7 = get(obj);
                return obj7 != null ? obj7 : obj2;
            case 5:
                Object obj8 = get(obj);
                return obj8 != null ? obj8 : obj2;
            default:
                Object obj9 = get(obj);
                return obj9 != null ? obj9 : obj2;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        switch (this.a) {
            case 0:
                uag uagVar = (uag) this.b;
                if (uagVar == null) {
                    dbg dbgVar = (dbg) this;
                    uag uagVar2 = new uag(dbgVar, dbgVar.f, dbgVar.h);
                    this.b = uagVar2;
                    uagVar = uagVar2;
                }
                Iterator it = uagVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                hgg hggVar = (hgg) this.b;
                if (hggVar == null) {
                    rgg rggVar = (rgg) this;
                    hgg hggVar2 = new hgg(rggVar, rggVar.e);
                    this.b = hggVar2;
                    hggVar = hggVar2;
                }
                Iterator it2 = hggVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                xhg xhgVar = (xhg) this.b;
                if (xhgVar == null) {
                    mig migVar = (mig) this;
                    xhg xhgVar2 = new xhg(migVar, migVar.e);
                    this.b = xhgVar2;
                    xhgVar = xhgVar2;
                }
                Iterator it3 = xhgVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                hkg hkgVar = (hkg) this.b;
                if (hkgVar == null) {
                    wkg wkgVar = (wkg) this;
                    hkg hkgVar2 = new hkg(wkgVar, wkgVar.f, wkgVar.h);
                    this.b = hkgVar2;
                    hkgVar = hkgVar2;
                }
                Iterator it4 = hkgVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                y7h y7hVar = (y7h) this.b;
                if (y7hVar == null) {
                    c9h c9hVar = (c9h) this;
                    y7h y7hVar2 = new y7h(c9hVar, c9hVar.f, c9hVar.h);
                    this.b = y7hVar2;
                    y7hVar = y7hVar2;
                }
                Iterator it5 = y7hVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                vii viiVar = (vii) this.b;
                if (viiVar == null) {
                    aki akiVar = (aki) this;
                    vii viiVar2 = new vii(akiVar, akiVar.e);
                    this.b = viiVar2;
                    viiVar = viiVar2;
                }
                Iterator it6 = viiVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                n7g n7gVar = (n7g) this.b;
                if (n7gVar == null) {
                    n8g n8gVar = (n8g) this;
                    n7g n7gVar2 = new n7g(n8gVar, n8gVar.e);
                    this.b = n7gVar2;
                    n7gVar = n7gVar2;
                }
                Iterator it7 = n7gVar.iterator();
                int i7 = 0;
                while (it7.hasNext()) {
                    Object next7 = it7.next();
                    i7 += next7 != null ? next7.hashCode() : 0;
                }
                return i7;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        switch (this.a) {
            case 0:
                if (((dbg) this).size() == 0) {
                }
                break;
            case 3:
                if (((wkg) this).size() == 0) {
                }
                break;
            case 4:
                if (((c9h) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                wag wagVar = (wag) this.c;
                if (wagVar != null) {
                    return wagVar;
                }
                dbg dbgVar = (dbg) this;
                wag wagVar2 = new wag(dbgVar, new abg(0, dbgVar.h, dbgVar.f));
                this.c = wagVar2;
                return wagVar2;
            case 1:
                lgg lggVar = (lgg) this.c;
                if (lggVar != null) {
                    return lggVar;
                }
                rgg rggVar = (rgg) this;
                lgg lggVar2 = new lgg(rggVar, new ogg(0, rggVar.e));
                this.c = lggVar2;
                return lggVar2;
            case 2:
                cig cigVar = (cig) this.c;
                if (cigVar != null) {
                    return cigVar;
                }
                mig migVar = (mig) this;
                cig cigVar2 = new cig(migVar, new gig(0, migVar.e));
                this.c = cigVar2;
                return cigVar2;
            case 3:
                nkg nkgVar = (nkg) this.c;
                if (nkgVar != null) {
                    return nkgVar;
                }
                wkg wkgVar = (wkg) this;
                nkg nkgVar2 = new nkg(wkgVar, new qkg(0, wkgVar.h, wkgVar.f));
                this.c = nkgVar2;
                return nkgVar2;
            case 4:
                q8h q8hVar = (q8h) this.c;
                if (q8hVar != null) {
                    return q8hVar;
                }
                c9h c9hVar = (c9h) this;
                q8h q8hVar2 = new q8h(c9hVar, new w8h(0, c9hVar.h, c9hVar.f));
                this.c = q8hVar2;
                return q8hVar2;
            case 5:
                kji kjiVar = (kji) this.c;
                if (kjiVar != null) {
                    return kjiVar;
                }
                aki akiVar = (aki) this;
                kji kjiVar2 = new kji(akiVar, new tji(0, akiVar.e));
                this.c = kjiVar2;
                return kjiVar2;
            default:
                c8g c8gVar = (c8g) this.c;
                if (c8gVar != null) {
                    return c8gVar;
                }
                n8g n8gVar = (n8g) this;
                c8g c8gVar2 = new c8g(n8gVar, new e8g(0, n8gVar.e));
                this.c = c8gVar2;
                return c8gVar2;
        }
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        byte b = this.a;
        return Map.-CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map map) {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        byte b = this.a;
        return Map.-CC.$default$putIfAbsent(this, obj, obj2);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ Object replace(Object obj, Object obj2) {
        byte b = this.a;
        return Map.-CC.$default$replace(this, obj, obj2);
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ void replaceAll(BiFunction biFunction) {
        byte b = this.a;
        Map.-CC.$default$replaceAll(this, biFunction);
    }

    public final String toString() {
        boolean z = true;
        switch (this.a) {
            case 0:
                int i = ((dbg) this).h;
                if (i < 0) {
                    ji6.l(emb.j(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((uag) entrySet()).iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!z) {
                        sb.append(", ");
                    }
                    sb.append(entry.getKey());
                    sb.append('=');
                    sb.append(entry.getValue());
                    z = false;
                }
                sb.append('}');
                return sb.toString();
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((hgg) entrySet()).iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    if (!z) {
                        sb2.append(", ");
                    }
                    sb2.append(entry2.getKey());
                    sb2.append('=');
                    sb2.append(entry2.getValue());
                    z = false;
                }
                sb2.append('}');
                return sb2.toString();
            case 2:
                StringBuilder sb3 = new StringBuilder((int) 8);
                sb3.append('{');
                Iterator it3 = ((xhg) entrySet()).iterator();
                while (it3.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it3.next();
                    if (!z) {
                        sb3.append(", ");
                    }
                    sb3.append(entry3.getKey());
                    sb3.append('=');
                    sb3.append(entry3.getValue());
                    z = false;
                }
                sb3.append('}');
                return sb3.toString();
            case 3:
                int i2 = ((wkg) this).h;
                if (i2 < 0) {
                    ji6.l(emb.j(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((hkg) entrySet()).iterator();
                while (it4.hasNext()) {
                    Map.Entry entry4 = (Map.Entry) it4.next();
                    if (!z) {
                        sb4.append(", ");
                    }
                    sb4.append(entry4.getKey());
                    sb4.append('=');
                    sb4.append(entry4.getValue());
                    z = false;
                }
                sb4.append('}');
                return sb4.toString();
            case 4:
                int i3 = ((c9h) this).h;
                if (i3 < 0) {
                    ji6.l(emb.j(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((y7h) entrySet()).iterator();
                while (it5.hasNext()) {
                    Map.Entry entry5 = (Map.Entry) it5.next();
                    if (!z) {
                        sb5.append(", ");
                    }
                    sb5.append(entry5.getKey());
                    sb5.append('=');
                    sb5.append(entry5.getValue());
                    z = false;
                }
                sb5.append('}');
                return sb5.toString();
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((vii) entrySet()).iterator();
                while (it6.hasNext()) {
                    Map.Entry entry6 = (Map.Entry) it6.next();
                    if (!z) {
                        sb6.append(", ");
                    }
                    sb6.append(entry6.getKey());
                    sb6.append('=');
                    sb6.append(entry6.getValue());
                    z = false;
                }
                sb6.append('}');
                return sb6.toString();
            default:
                StringBuilder sb7 = new StringBuilder((int) 8);
                sb7.append('{');
                Iterator it7 = ((n7g) entrySet()).iterator();
                while (it7.hasNext()) {
                    Map.Entry entry7 = (Map.Entry) it7.next();
                    if (!z) {
                        sb7.append(", ");
                    }
                    sb7.append(entry7.getKey());
                    sb7.append('=');
                    sb7.append(entry7.getValue());
                    z = false;
                }
                sb7.append('}');
                return sb7.toString();
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        switch (this.a) {
            case 0:
                abg abgVar = (abg) this.d;
                if (abgVar != null) {
                    return abgVar;
                }
                dbg dbgVar = (dbg) this;
                abg abgVar2 = new abg(1, dbgVar.h, dbgVar.f);
                this.d = abgVar2;
                return abgVar2;
            case 1:
                ogg oggVar = (ogg) this.d;
                if (oggVar != null) {
                    return oggVar;
                }
                ogg oggVar2 = new ogg(1, ((rgg) this).e);
                this.d = oggVar2;
                return oggVar2;
            case 2:
                gig gigVar = (gig) this.d;
                if (gigVar != null) {
                    return gigVar;
                }
                gig gigVar2 = new gig(1, ((mig) this).e);
                this.d = gigVar2;
                return gigVar2;
            case 3:
                qkg qkgVar = (qkg) this.d;
                if (qkgVar != null) {
                    return qkgVar;
                }
                wkg wkgVar = (wkg) this;
                qkg qkgVar2 = new qkg(1, wkgVar.h, wkgVar.f);
                this.d = qkgVar2;
                return qkgVar2;
            case 4:
                w8h w8hVar = (w8h) this.d;
                if (w8hVar != null) {
                    return w8hVar;
                }
                c9h c9hVar = (c9h) this;
                w8h w8hVar2 = new w8h(1, c9hVar.h, c9hVar.f);
                this.d = w8hVar2;
                return w8hVar2;
            case 5:
                tji tjiVar = (tji) this.d;
                if (tjiVar != null) {
                    return tjiVar;
                }
                tji tjiVar2 = new tji(1, ((aki) this).e);
                this.d = tjiVar2;
                return tjiVar2;
            default:
                e8g e8gVar = (e8g) this.d;
                if (e8gVar != null) {
                    return e8gVar;
                }
                e8g e8gVar2 = new e8g(1, ((n8g) this).e);
                this.d = e8gVar2;
                return e8gVar2;
        }
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        return Map.-CC.$default$replace(this, obj, obj2, obj3);
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ boolean remove(Object obj, Object obj2) {
        byte b = this.a;
        return Map.-CC.$default$remove(this, obj, obj2);
    }
}
