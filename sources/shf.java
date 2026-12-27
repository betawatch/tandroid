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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class shf implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ shf(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: shf.b(java.util.Set):void");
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

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        byte b = this.a;
        return Map.-CC.$default$compute(this, obj, biFunction);
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        byte b = this.a;
        return Map.-CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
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
                ejf ejfVar = (ejf) this.d;
                if (ejfVar == null) {
                    hjf hjfVar = (hjf) this;
                    ejf ejfVar2 = new ejf(1, hjfVar.h, hjfVar.f);
                    this.d = ejfVar2;
                    ejfVar = ejfVar2;
                }
                return ejfVar.contains(obj);
            case 1:
                sof sofVar = (sof) this.d;
                if (sofVar == null) {
                    sof sofVar2 = new sof(1, ((vof) this).e);
                    this.d = sofVar2;
                    sofVar = sofVar2;
                }
                return sofVar.contains(obj);
            case 2:
                jqf jqfVar = (jqf) this.d;
                if (jqfVar == null) {
                    jqf jqfVar2 = new jqf(1, ((pqf) this).e);
                    this.d = jqfVar2;
                    jqfVar = jqfVar2;
                }
                return jqfVar.contains(obj);
            case 3:
                tsf tsfVar = (tsf) this.d;
                if (tsfVar == null) {
                    atf atfVar = (atf) this;
                    tsf tsfVar2 = new tsf(1, atfVar.h, atfVar.f);
                    this.d = tsfVar2;
                    tsfVar = tsfVar2;
                }
                return tsfVar.contains(obj);
            case 4:
                zgg zggVar = (zgg) this.d;
                if (zggVar == null) {
                    fhg fhgVar = (fhg) this;
                    zgg zggVar2 = new zgg(1, fhgVar.h, fhgVar.f);
                    this.d = zggVar2;
                    zggVar = zggVar2;
                }
                return zggVar.contains(obj);
            case 5:
                xrh xrhVar = (xrh) this.d;
                if (xrhVar == null) {
                    xrh xrhVar2 = new xrh(1, ((esh) this).e);
                    this.d = xrhVar2;
                    xrhVar = xrhVar2;
                }
                return xrhVar.contains(obj);
            default:
                igf igfVar = (igf) this.d;
                if (igfVar == null) {
                    igf igfVar2 = new igf(1, ((rgf) this).e);
                    this.d = igfVar2;
                    igfVar = igfVar2;
                }
                return igfVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                yif yifVar = (yif) this.b;
                if (yifVar != null) {
                    return yifVar;
                }
                hjf hjfVar = (hjf) this;
                yif yifVar2 = new yif(hjfVar, hjfVar.f, hjfVar.h);
                this.b = yifVar2;
                return yifVar2;
            case 1:
                lof lofVar = (lof) this.b;
                if (lofVar != null) {
                    return lofVar;
                }
                vof vofVar = (vof) this;
                lof lofVar2 = new lof(vofVar, vofVar.e);
                this.b = lofVar2;
                return lofVar2;
            case 2:
                aqf aqfVar = (aqf) this.b;
                if (aqfVar != null) {
                    return aqfVar;
                }
                pqf pqfVar = (pqf) this;
                aqf aqfVar2 = new aqf(pqfVar, pqfVar.e);
                this.b = aqfVar2;
                return aqfVar2;
            case 3:
                ksf ksfVar = (ksf) this.b;
                if (ksfVar != null) {
                    return ksfVar;
                }
                atf atfVar = (atf) this;
                ksf ksfVar2 = new ksf(atfVar, atfVar.f, atfVar.h);
                this.b = ksfVar2;
                return ksfVar2;
            case 4:
                bgg bggVar = (bgg) this.b;
                if (bggVar != null) {
                    return bggVar;
                }
                fhg fhgVar = (fhg) this;
                bgg bggVar2 = new bgg(fhgVar, fhgVar.f, fhgVar.h);
                this.b = bggVar2;
                return bggVar2;
            case 5:
                zqh zqhVar = (zqh) this.b;
                if (zqhVar != null) {
                    return zqhVar;
                }
                esh eshVar = (esh) this;
                zqh zqhVar2 = new zqh(eshVar, eshVar.e);
                this.b = zqhVar2;
                return zqhVar2;
            default:
                sff sffVar = (sff) this.b;
                if (sffVar != null) {
                    return sffVar;
                }
                rgf rgfVar = (rgf) this;
                sff sffVar2 = new sff(rgfVar, rgfVar.e);
                this.b = sffVar2;
                return sffVar2;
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

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final /* synthetic */ void forEach(BiConsumer biConsumer) {
        byte b = this.a;
        Map.-CC.$default$forEach(this, biConsumer);
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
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
                yif yifVar = (yif) this.b;
                if (yifVar == null) {
                    hjf hjfVar = (hjf) this;
                    yif yifVar2 = new yif(hjfVar, hjfVar.f, hjfVar.h);
                    this.b = yifVar2;
                    yifVar = yifVar2;
                }
                Iterator it = yifVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                lof lofVar = (lof) this.b;
                if (lofVar == null) {
                    vof vofVar = (vof) this;
                    lof lofVar2 = new lof(vofVar, vofVar.e);
                    this.b = lofVar2;
                    lofVar = lofVar2;
                }
                Iterator it2 = lofVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                aqf aqfVar = (aqf) this.b;
                if (aqfVar == null) {
                    pqf pqfVar = (pqf) this;
                    aqf aqfVar2 = new aqf(pqfVar, pqfVar.e);
                    this.b = aqfVar2;
                    aqfVar = aqfVar2;
                }
                Iterator it3 = aqfVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                ksf ksfVar = (ksf) this.b;
                if (ksfVar == null) {
                    atf atfVar = (atf) this;
                    ksf ksfVar2 = new ksf(atfVar, atfVar.f, atfVar.h);
                    this.b = ksfVar2;
                    ksfVar = ksfVar2;
                }
                Iterator it4 = ksfVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                bgg bggVar = (bgg) this.b;
                if (bggVar == null) {
                    fhg fhgVar = (fhg) this;
                    bgg bggVar2 = new bgg(fhgVar, fhgVar.f, fhgVar.h);
                    this.b = bggVar2;
                    bggVar = bggVar2;
                }
                Iterator it5 = bggVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                zqh zqhVar = (zqh) this.b;
                if (zqhVar == null) {
                    esh eshVar = (esh) this;
                    zqh zqhVar2 = new zqh(eshVar, eshVar.e);
                    this.b = zqhVar2;
                    zqhVar = zqhVar2;
                }
                Iterator it6 = zqhVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                sff sffVar = (sff) this.b;
                if (sffVar == null) {
                    rgf rgfVar = (rgf) this;
                    sff sffVar2 = new sff(rgfVar, rgfVar.e);
                    this.b = sffVar2;
                    sffVar = sffVar2;
                }
                Iterator it7 = sffVar.iterator();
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
                if (((hjf) this).size() == 0) {
                }
                break;
            case 3:
                if (((atf) this).size() == 0) {
                }
                break;
            case 4:
                if (((fhg) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                ajf ajfVar = (ajf) this.c;
                if (ajfVar != null) {
                    return ajfVar;
                }
                hjf hjfVar = (hjf) this;
                ajf ajfVar2 = new ajf(hjfVar, new ejf(0, hjfVar.h, hjfVar.f));
                this.c = ajfVar2;
                return ajfVar2;
            case 1:
                pof pofVar = (pof) this.c;
                if (pofVar != null) {
                    return pofVar;
                }
                vof vofVar = (vof) this;
                pof pofVar2 = new pof(vofVar, new sof(0, vofVar.e));
                this.c = pofVar2;
                return pofVar2;
            case 2:
                fqf fqfVar = (fqf) this.c;
                if (fqfVar != null) {
                    return fqfVar;
                }
                pqf pqfVar = (pqf) this;
                fqf fqfVar2 = new fqf(pqfVar, new jqf(0, pqfVar.e));
                this.c = fqfVar2;
                return fqfVar2;
            case 3:
                qsf qsfVar = (qsf) this.c;
                if (qsfVar != null) {
                    return qsfVar;
                }
                atf atfVar = (atf) this;
                qsf qsfVar2 = new qsf(atfVar, new tsf(0, atfVar.h, atfVar.f));
                this.c = qsfVar2;
                return qsfVar2;
            case 4:
                tgg tggVar = (tgg) this.c;
                if (tggVar != null) {
                    return tggVar;
                }
                fhg fhgVar = (fhg) this;
                tgg tggVar2 = new tgg(fhgVar, new zgg(0, fhgVar.h, fhgVar.f));
                this.c = tggVar2;
                return tggVar2;
            case 5:
                orh orhVar = (orh) this.c;
                if (orhVar != null) {
                    return orhVar;
                }
                esh eshVar = (esh) this;
                orh orhVar2 = new orh(eshVar, new xrh(0, eshVar.e));
                this.c = orhVar2;
                return orhVar2;
            default:
                ggf ggfVar = (ggf) this.c;
                if (ggfVar != null) {
                    return ggfVar;
                }
                rgf rgfVar = (rgf) this;
                ggf ggfVar2 = new ggf(rgfVar, new igf(0, rgfVar.e));
                this.c = ggfVar2;
                return ggfVar2;
        }
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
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

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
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

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final /* synthetic */ Object replace(Object obj, Object obj2) {
        byte b = this.a;
        return Map.-CC.$default$replace(this, obj, obj2);
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final /* synthetic */ void replaceAll(BiFunction biFunction) {
        byte b = this.a;
        Map.-CC.$default$replaceAll(this, biFunction);
    }

    public final String toString() {
        boolean z = true;
        switch (this.a) {
            case 0:
                int i = ((hjf) this).h;
                if (i < 0) {
                    no6.j(uwb.i(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((yif) entrySet()).iterator();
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
                Iterator it2 = ((lof) entrySet()).iterator();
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
                Iterator it3 = ((aqf) entrySet()).iterator();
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
                int i2 = ((atf) this).h;
                if (i2 < 0) {
                    no6.j(uwb.i(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((ksf) entrySet()).iterator();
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
                int i3 = ((fhg) this).h;
                if (i3 < 0) {
                    no6.j(uwb.i(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((bgg) entrySet()).iterator();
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
                Iterator it6 = ((zqh) entrySet()).iterator();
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
                Iterator it7 = ((sff) entrySet()).iterator();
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
                ejf ejfVar = (ejf) this.d;
                if (ejfVar != null) {
                    return ejfVar;
                }
                hjf hjfVar = (hjf) this;
                ejf ejfVar2 = new ejf(1, hjfVar.h, hjfVar.f);
                this.d = ejfVar2;
                return ejfVar2;
            case 1:
                sof sofVar = (sof) this.d;
                if (sofVar != null) {
                    return sofVar;
                }
                sof sofVar2 = new sof(1, ((vof) this).e);
                this.d = sofVar2;
                return sofVar2;
            case 2:
                jqf jqfVar = (jqf) this.d;
                if (jqfVar != null) {
                    return jqfVar;
                }
                jqf jqfVar2 = new jqf(1, ((pqf) this).e);
                this.d = jqfVar2;
                return jqfVar2;
            case 3:
                tsf tsfVar = (tsf) this.d;
                if (tsfVar != null) {
                    return tsfVar;
                }
                atf atfVar = (atf) this;
                tsf tsfVar2 = new tsf(1, atfVar.h, atfVar.f);
                this.d = tsfVar2;
                return tsfVar2;
            case 4:
                zgg zggVar = (zgg) this.d;
                if (zggVar != null) {
                    return zggVar;
                }
                fhg fhgVar = (fhg) this;
                zgg zggVar2 = new zgg(1, fhgVar.h, fhgVar.f);
                this.d = zggVar2;
                return zggVar2;
            case 5:
                xrh xrhVar = (xrh) this.d;
                if (xrhVar != null) {
                    return xrhVar;
                }
                xrh xrhVar2 = new xrh(1, ((esh) this).e);
                this.d = xrhVar2;
                return xrhVar2;
            default:
                igf igfVar = (igf) this.d;
                if (igfVar != null) {
                    return igfVar;
                }
                igf igfVar2 = new igf(1, ((rgf) this).e);
                this.d = igfVar2;
                return igfVar2;
        }
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        return Map.-CC.$default$replace(this, obj, obj2, obj3);
    }

    @Override // java.util.Map, j$.util.Map, java.util.concurrent.ConcurrentMap
    public final /* synthetic */ boolean remove(Object obj, Object obj2) {
        byte b = this.a;
        return Map.-CC.$default$remove(this, obj, obj2);
    }
}
