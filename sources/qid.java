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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class qid implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ qid(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: qid.b(java.util.Set):void");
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
                dkd dkdVar = (dkd) this.d;
                if (dkdVar == null) {
                    gkd gkdVar = (gkd) this;
                    dkd dkdVar2 = new dkd(1, gkdVar.h, gkdVar.f);
                    this.d = dkdVar2;
                    dkdVar = dkdVar2;
                }
                return dkdVar.contains(obj);
            case 1:
                upd updVar = (upd) this.d;
                if (updVar == null) {
                    upd updVar2 = new upd(1, ((xpd) this).e);
                    this.d = updVar2;
                    updVar = updVar2;
                }
                return updVar.contains(obj);
            case 2:
                krd krdVar = (krd) this.d;
                if (krdVar == null) {
                    krd krdVar2 = new krd(1, ((qrd) this).e);
                    this.d = krdVar2;
                    krdVar = krdVar2;
                }
                return krdVar.contains(obj);
            case 3:
                utd utdVar = (utd) this.d;
                if (utdVar == null) {
                    aud audVar = (aud) this;
                    utd utdVar2 = new utd(1, audVar.h, audVar.f);
                    this.d = utdVar2;
                    utdVar = utdVar2;
                }
                return utdVar.contains(obj);
            case 4:
                cie cieVar = (cie) this.d;
                if (cieVar == null) {
                    iie iieVar = (iie) this;
                    cie cieVar2 = new cie(1, iieVar.h, iieVar.f);
                    this.d = cieVar2;
                    cieVar = cieVar2;
                }
                return cieVar.contains(obj);
            case 5:
                btf btfVar = (btf) this.d;
                if (btfVar == null) {
                    btf btfVar2 = new btf(1, ((itf) this).e);
                    this.d = btfVar2;
                    btfVar = btfVar2;
                }
                return btfVar.contains(obj);
            default:
                dhd dhdVar = (dhd) this.d;
                if (dhdVar == null) {
                    dhd dhdVar2 = new dhd(1, ((nhd) this).e);
                    this.d = dhdVar2;
                    dhdVar = dhdVar2;
                }
                return dhdVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                wjd wjdVar = (wjd) this.b;
                if (wjdVar != null) {
                    return wjdVar;
                }
                gkd gkdVar = (gkd) this;
                wjd wjdVar2 = new wjd(gkdVar, gkdVar.f, gkdVar.h);
                this.b = wjdVar2;
                return wjdVar2;
            case 1:
                npd npdVar = (npd) this.b;
                if (npdVar != null) {
                    return npdVar;
                }
                xpd xpdVar = (xpd) this;
                npd npdVar2 = new npd(xpdVar, xpdVar.e);
                this.b = npdVar2;
                return npdVar2;
            case 2:
                brd brdVar = (brd) this.b;
                if (brdVar != null) {
                    return brdVar;
                }
                qrd qrdVar = (qrd) this;
                brd brdVar2 = new brd(qrdVar, qrdVar.e);
                this.b = brdVar2;
                return brdVar2;
            case 3:
                ltd ltdVar = (ltd) this.b;
                if (ltdVar != null) {
                    return ltdVar;
                }
                aud audVar = (aud) this;
                ltd ltdVar2 = new ltd(audVar, audVar.f, audVar.h);
                this.b = ltdVar2;
                return ltdVar2;
            case 4:
                dhe dheVar = (dhe) this.b;
                if (dheVar != null) {
                    return dheVar;
                }
                iie iieVar = (iie) this;
                dhe dheVar2 = new dhe(iieVar, iieVar.f, iieVar.h);
                this.b = dheVar2;
                return dheVar2;
            case 5:
                dsf dsfVar = (dsf) this.b;
                if (dsfVar != null) {
                    return dsfVar;
                }
                itf itfVar = (itf) this;
                dsf dsfVar2 = new dsf(itfVar, itfVar.e);
                this.b = dsfVar2;
                return dsfVar2;
            default:
                ngd ngdVar = (ngd) this.b;
                if (ngdVar != null) {
                    return ngdVar;
                }
                nhd nhdVar = (nhd) this;
                ngd ngdVar2 = new ngd(nhdVar, nhdVar.e);
                this.b = ngdVar2;
                return ngdVar2;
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
                wjd wjdVar = (wjd) this.b;
                if (wjdVar == null) {
                    gkd gkdVar = (gkd) this;
                    wjd wjdVar2 = new wjd(gkdVar, gkdVar.f, gkdVar.h);
                    this.b = wjdVar2;
                    wjdVar = wjdVar2;
                }
                Iterator it = wjdVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                npd npdVar = (npd) this.b;
                if (npdVar == null) {
                    xpd xpdVar = (xpd) this;
                    npd npdVar2 = new npd(xpdVar, xpdVar.e);
                    this.b = npdVar2;
                    npdVar = npdVar2;
                }
                Iterator it2 = npdVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                brd brdVar = (brd) this.b;
                if (brdVar == null) {
                    qrd qrdVar = (qrd) this;
                    brd brdVar2 = new brd(qrdVar, qrdVar.e);
                    this.b = brdVar2;
                    brdVar = brdVar2;
                }
                Iterator it3 = brdVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                ltd ltdVar = (ltd) this.b;
                if (ltdVar == null) {
                    aud audVar = (aud) this;
                    ltd ltdVar2 = new ltd(audVar, audVar.f, audVar.h);
                    this.b = ltdVar2;
                    ltdVar = ltdVar2;
                }
                Iterator it4 = ltdVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                dhe dheVar = (dhe) this.b;
                if (dheVar == null) {
                    iie iieVar = (iie) this;
                    dhe dheVar2 = new dhe(iieVar, iieVar.f, iieVar.h);
                    this.b = dheVar2;
                    dheVar = dheVar2;
                }
                Iterator it5 = dheVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                dsf dsfVar = (dsf) this.b;
                if (dsfVar == null) {
                    itf itfVar = (itf) this;
                    dsf dsfVar2 = new dsf(itfVar, itfVar.e);
                    this.b = dsfVar2;
                    dsfVar = dsfVar2;
                }
                Iterator it6 = dsfVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                ngd ngdVar = (ngd) this.b;
                if (ngdVar == null) {
                    nhd nhdVar = (nhd) this;
                    ngd ngdVar2 = new ngd(nhdVar, nhdVar.e);
                    this.b = ngdVar2;
                    ngdVar = ngdVar2;
                }
                Iterator it7 = ngdVar.iterator();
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
                if (((gkd) this).size() == 0) {
                }
                break;
            case 3:
                if (((aud) this).size() == 0) {
                }
                break;
            case 4:
                if (((iie) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                yjd yjdVar = (yjd) this.c;
                if (yjdVar != null) {
                    return yjdVar;
                }
                gkd gkdVar = (gkd) this;
                yjd yjdVar2 = new yjd(gkdVar, new dkd(0, gkdVar.h, gkdVar.f));
                this.c = yjdVar2;
                return yjdVar2;
            case 1:
                rpd rpdVar = (rpd) this.c;
                if (rpdVar != null) {
                    return rpdVar;
                }
                xpd xpdVar = (xpd) this;
                rpd rpdVar2 = new rpd(xpdVar, new upd(0, xpdVar.e));
                this.c = rpdVar2;
                return rpdVar2;
            case 2:
                grd grdVar = (grd) this.c;
                if (grdVar != null) {
                    return grdVar;
                }
                qrd qrdVar = (qrd) this;
                grd grdVar2 = new grd(qrdVar, new krd(0, qrdVar.e));
                this.c = grdVar2;
                return grdVar2;
            case 3:
                rtd rtdVar = (rtd) this.c;
                if (rtdVar != null) {
                    return rtdVar;
                }
                aud audVar = (aud) this;
                rtd rtdVar2 = new rtd(audVar, new utd(0, audVar.h, audVar.f));
                this.c = rtdVar2;
                return rtdVar2;
            case 4:
                whe wheVar = (whe) this.c;
                if (wheVar != null) {
                    return wheVar;
                }
                iie iieVar = (iie) this;
                whe wheVar2 = new whe(iieVar, new cie(0, iieVar.h, iieVar.f));
                this.c = wheVar2;
                return wheVar2;
            case 5:
                ssf ssfVar = (ssf) this.c;
                if (ssfVar != null) {
                    return ssfVar;
                }
                itf itfVar = (itf) this;
                ssf ssfVar2 = new ssf(itfVar, new btf(0, itfVar.e));
                this.c = ssfVar2;
                return ssfVar2;
            default:
                bhd bhdVar = (bhd) this.c;
                if (bhdVar != null) {
                    return bhdVar;
                }
                nhd nhdVar = (nhd) this;
                bhd bhdVar2 = new bhd(nhdVar, new dhd(0, nhdVar.e));
                this.c = bhdVar2;
                return bhdVar2;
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
                int i = ((gkd) this).h;
                if (i < 0) {
                    of6.i(dn9.k(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((wjd) entrySet()).iterator();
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
                Iterator it2 = ((npd) entrySet()).iterator();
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
                Iterator it3 = ((brd) entrySet()).iterator();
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
                int i2 = ((aud) this).h;
                if (i2 < 0) {
                    of6.i(dn9.k(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((ltd) entrySet()).iterator();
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
                int i3 = ((iie) this).h;
                if (i3 < 0) {
                    of6.i(dn9.k(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((dhe) entrySet()).iterator();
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
                Iterator it6 = ((dsf) entrySet()).iterator();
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
                Iterator it7 = ((ngd) entrySet()).iterator();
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
                dkd dkdVar = (dkd) this.d;
                if (dkdVar != null) {
                    return dkdVar;
                }
                gkd gkdVar = (gkd) this;
                dkd dkdVar2 = new dkd(1, gkdVar.h, gkdVar.f);
                this.d = dkdVar2;
                return dkdVar2;
            case 1:
                upd updVar = (upd) this.d;
                if (updVar != null) {
                    return updVar;
                }
                upd updVar2 = new upd(1, ((xpd) this).e);
                this.d = updVar2;
                return updVar2;
            case 2:
                krd krdVar = (krd) this.d;
                if (krdVar != null) {
                    return krdVar;
                }
                krd krdVar2 = new krd(1, ((qrd) this).e);
                this.d = krdVar2;
                return krdVar2;
            case 3:
                utd utdVar = (utd) this.d;
                if (utdVar != null) {
                    return utdVar;
                }
                aud audVar = (aud) this;
                utd utdVar2 = new utd(1, audVar.h, audVar.f);
                this.d = utdVar2;
                return utdVar2;
            case 4:
                cie cieVar = (cie) this.d;
                if (cieVar != null) {
                    return cieVar;
                }
                iie iieVar = (iie) this;
                cie cieVar2 = new cie(1, iieVar.h, iieVar.f);
                this.d = cieVar2;
                return cieVar2;
            case 5:
                btf btfVar = (btf) this.d;
                if (btfVar != null) {
                    return btfVar;
                }
                btf btfVar2 = new btf(1, ((itf) this).e);
                this.d = btfVar2;
                return btfVar2;
            default:
                dhd dhdVar = (dhd) this.d;
                if (dhdVar != null) {
                    return dhdVar;
                }
                dhd dhdVar2 = new dhd(1, ((nhd) this).e);
                this.d = dhdVar2;
                return dhdVar2;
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
