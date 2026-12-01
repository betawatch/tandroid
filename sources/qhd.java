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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class qhd implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ qhd(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: qhd.b(java.util.Set):void");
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
                djd djdVar = (djd) this.d;
                if (djdVar == null) {
                    gjd gjdVar = (gjd) this;
                    djd djdVar2 = new djd(1, gjdVar.h, gjdVar.f);
                    this.d = djdVar2;
                    djdVar = djdVar2;
                }
                return djdVar.contains(obj);
            case 1:
                tod todVar = (tod) this.d;
                if (todVar == null) {
                    tod todVar2 = new tod(1, ((wod) this).e);
                    this.d = todVar2;
                    todVar = todVar2;
                }
                return todVar.contains(obj);
            case 2:
                jqd jqdVar = (jqd) this.d;
                if (jqdVar == null) {
                    jqd jqdVar2 = new jqd(1, ((pqd) this).e);
                    this.d = jqdVar2;
                    jqdVar = jqdVar2;
                }
                return jqdVar.contains(obj);
            case 3:
                usd usdVar = (usd) this.d;
                if (usdVar == null) {
                    atd atdVar = (atd) this;
                    usd usdVar2 = new usd(1, atdVar.h, atdVar.f);
                    this.d = usdVar2;
                    usdVar = usdVar2;
                }
                return usdVar.contains(obj);
            case 4:
                che cheVar = (che) this.d;
                if (cheVar == null) {
                    ihe iheVar = (ihe) this;
                    che cheVar2 = new che(1, iheVar.h, iheVar.f);
                    this.d = cheVar2;
                    cheVar = cheVar2;
                }
                return cheVar.contains(obj);
            case 5:
                asf asfVar = (asf) this.d;
                if (asfVar == null) {
                    asf asfVar2 = new asf(1, ((hsf) this).e);
                    this.d = asfVar2;
                    asfVar = asfVar2;
                }
                return asfVar.contains(obj);
            default:
                dgd dgdVar = (dgd) this.d;
                if (dgdVar == null) {
                    dgd dgdVar2 = new dgd(1, ((ngd) this).e);
                    this.d = dgdVar2;
                    dgdVar = dgdVar2;
                }
                return dgdVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                wid widVar = (wid) this.b;
                if (widVar != null) {
                    return widVar;
                }
                gjd gjdVar = (gjd) this;
                wid widVar2 = new wid(gjdVar, gjdVar.f, gjdVar.h);
                this.b = widVar2;
                return widVar2;
            case 1:
                mod modVar = (mod) this.b;
                if (modVar != null) {
                    return modVar;
                }
                wod wodVar = (wod) this;
                mod modVar2 = new mod(wodVar, wodVar.e);
                this.b = modVar2;
                return modVar2;
            case 2:
                aqd aqdVar = (aqd) this.b;
                if (aqdVar != null) {
                    return aqdVar;
                }
                pqd pqdVar = (pqd) this;
                aqd aqdVar2 = new aqd(pqdVar, pqdVar.e);
                this.b = aqdVar2;
                return aqdVar2;
            case 3:
                ksd ksdVar = (ksd) this.b;
                if (ksdVar != null) {
                    return ksdVar;
                }
                atd atdVar = (atd) this;
                ksd ksdVar2 = new ksd(atdVar, atdVar.f, atdVar.h);
                this.b = ksdVar2;
                return ksdVar2;
            case 4:
                dge dgeVar = (dge) this.b;
                if (dgeVar != null) {
                    return dgeVar;
                }
                ihe iheVar = (ihe) this;
                dge dgeVar2 = new dge(iheVar, iheVar.f, iheVar.h);
                this.b = dgeVar2;
                return dgeVar2;
            case 5:
                crf crfVar = (crf) this.b;
                if (crfVar != null) {
                    return crfVar;
                }
                hsf hsfVar = (hsf) this;
                crf crfVar2 = new crf(hsfVar, hsfVar.e);
                this.b = crfVar2;
                return crfVar2;
            default:
                nfd nfdVar = (nfd) this.b;
                if (nfdVar != null) {
                    return nfdVar;
                }
                ngd ngdVar = (ngd) this;
                nfd nfdVar2 = new nfd(ngdVar, ngdVar.e);
                this.b = nfdVar2;
                return nfdVar2;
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
                wid widVar = (wid) this.b;
                if (widVar == null) {
                    gjd gjdVar = (gjd) this;
                    wid widVar2 = new wid(gjdVar, gjdVar.f, gjdVar.h);
                    this.b = widVar2;
                    widVar = widVar2;
                }
                Iterator it = widVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                mod modVar = (mod) this.b;
                if (modVar == null) {
                    wod wodVar = (wod) this;
                    mod modVar2 = new mod(wodVar, wodVar.e);
                    this.b = modVar2;
                    modVar = modVar2;
                }
                Iterator it2 = modVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                aqd aqdVar = (aqd) this.b;
                if (aqdVar == null) {
                    pqd pqdVar = (pqd) this;
                    aqd aqdVar2 = new aqd(pqdVar, pqdVar.e);
                    this.b = aqdVar2;
                    aqdVar = aqdVar2;
                }
                Iterator it3 = aqdVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                ksd ksdVar = (ksd) this.b;
                if (ksdVar == null) {
                    atd atdVar = (atd) this;
                    ksd ksdVar2 = new ksd(atdVar, atdVar.f, atdVar.h);
                    this.b = ksdVar2;
                    ksdVar = ksdVar2;
                }
                Iterator it4 = ksdVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                dge dgeVar = (dge) this.b;
                if (dgeVar == null) {
                    ihe iheVar = (ihe) this;
                    dge dgeVar2 = new dge(iheVar, iheVar.f, iheVar.h);
                    this.b = dgeVar2;
                    dgeVar = dgeVar2;
                }
                Iterator it5 = dgeVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                crf crfVar = (crf) this.b;
                if (crfVar == null) {
                    hsf hsfVar = (hsf) this;
                    crf crfVar2 = new crf(hsfVar, hsfVar.e);
                    this.b = crfVar2;
                    crfVar = crfVar2;
                }
                Iterator it6 = crfVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                nfd nfdVar = (nfd) this.b;
                if (nfdVar == null) {
                    ngd ngdVar = (ngd) this;
                    nfd nfdVar2 = new nfd(ngdVar, ngdVar.e);
                    this.b = nfdVar2;
                    nfdVar = nfdVar2;
                }
                Iterator it7 = nfdVar.iterator();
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
                if (((gjd) this).size() == 0) {
                }
                break;
            case 3:
                if (((atd) this).size() == 0) {
                }
                break;
            case 4:
                if (((ihe) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                yid yidVar = (yid) this.c;
                if (yidVar != null) {
                    return yidVar;
                }
                gjd gjdVar = (gjd) this;
                yid yidVar2 = new yid(gjdVar, new djd(0, gjdVar.h, gjdVar.f));
                this.c = yidVar2;
                return yidVar2;
            case 1:
                qod qodVar = (qod) this.c;
                if (qodVar != null) {
                    return qodVar;
                }
                wod wodVar = (wod) this;
                qod qodVar2 = new qod(wodVar, new tod(0, wodVar.e));
                this.c = qodVar2;
                return qodVar2;
            case 2:
                fqd fqdVar = (fqd) this.c;
                if (fqdVar != null) {
                    return fqdVar;
                }
                pqd pqdVar = (pqd) this;
                fqd fqdVar2 = new fqd(pqdVar, new jqd(0, pqdVar.e));
                this.c = fqdVar2;
                return fqdVar2;
            case 3:
                rsd rsdVar = (rsd) this.c;
                if (rsdVar != null) {
                    return rsdVar;
                }
                atd atdVar = (atd) this;
                rsd rsdVar2 = new rsd(atdVar, new usd(0, atdVar.h, atdVar.f));
                this.c = rsdVar2;
                return rsdVar2;
            case 4:
                wge wgeVar = (wge) this.c;
                if (wgeVar != null) {
                    return wgeVar;
                }
                ihe iheVar = (ihe) this;
                wge wgeVar2 = new wge(iheVar, new che(0, iheVar.h, iheVar.f));
                this.c = wgeVar2;
                return wgeVar2;
            case 5:
                rrf rrfVar = (rrf) this.c;
                if (rrfVar != null) {
                    return rrfVar;
                }
                hsf hsfVar = (hsf) this;
                rrf rrfVar2 = new rrf(hsfVar, new asf(0, hsfVar.e));
                this.c = rrfVar2;
                return rrfVar2;
            default:
                bgd bgdVar = (bgd) this.c;
                if (bgdVar != null) {
                    return bgdVar;
                }
                ngd ngdVar = (ngd) this;
                bgd bgdVar2 = new bgd(ngdVar, new dgd(0, ngdVar.e));
                this.c = bgdVar2;
                return bgdVar2;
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
                int i = ((gjd) this).h;
                if (i < 0) {
                    ue6.j(mm9.j(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((wid) entrySet()).iterator();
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
                Iterator it2 = ((mod) entrySet()).iterator();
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
                Iterator it3 = ((aqd) entrySet()).iterator();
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
                int i2 = ((atd) this).h;
                if (i2 < 0) {
                    ue6.j(mm9.j(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((ksd) entrySet()).iterator();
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
                int i3 = ((ihe) this).h;
                if (i3 < 0) {
                    ue6.j(mm9.j(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((dge) entrySet()).iterator();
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
                Iterator it6 = ((crf) entrySet()).iterator();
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
                Iterator it7 = ((nfd) entrySet()).iterator();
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
                djd djdVar = (djd) this.d;
                if (djdVar != null) {
                    return djdVar;
                }
                gjd gjdVar = (gjd) this;
                djd djdVar2 = new djd(1, gjdVar.h, gjdVar.f);
                this.d = djdVar2;
                return djdVar2;
            case 1:
                tod todVar = (tod) this.d;
                if (todVar != null) {
                    return todVar;
                }
                tod todVar2 = new tod(1, ((wod) this).e);
                this.d = todVar2;
                return todVar2;
            case 2:
                jqd jqdVar = (jqd) this.d;
                if (jqdVar != null) {
                    return jqdVar;
                }
                jqd jqdVar2 = new jqd(1, ((pqd) this).e);
                this.d = jqdVar2;
                return jqdVar2;
            case 3:
                usd usdVar = (usd) this.d;
                if (usdVar != null) {
                    return usdVar;
                }
                atd atdVar = (atd) this;
                usd usdVar2 = new usd(1, atdVar.h, atdVar.f);
                this.d = usdVar2;
                return usdVar2;
            case 4:
                che cheVar = (che) this.d;
                if (cheVar != null) {
                    return cheVar;
                }
                ihe iheVar = (ihe) this;
                che cheVar2 = new che(1, iheVar.h, iheVar.f);
                this.d = cheVar2;
                return cheVar2;
            case 5:
                asf asfVar = (asf) this.d;
                if (asfVar != null) {
                    return asfVar;
                }
                asf asfVar2 = new asf(1, ((hsf) this).e);
                this.d = asfVar2;
                return asfVar2;
            default:
                dgd dgdVar = (dgd) this.d;
                if (dgdVar != null) {
                    return dgdVar;
                }
                dgd dgdVar2 = new dgd(1, ((ngd) this).e);
                this.d = dgdVar2;
                return dgdVar2;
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
