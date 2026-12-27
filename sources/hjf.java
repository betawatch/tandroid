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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class hjf implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ hjf(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: hjf.b(java.util.Set):void");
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
                tkf tkfVar = (tkf) this.d;
                if (tkfVar == null) {
                    wkf wkfVar = (wkf) this;
                    tkf tkfVar2 = new tkf(1, wkfVar.h, wkfVar.f);
                    this.d = tkfVar2;
                    tkfVar = tkfVar2;
                }
                return tkfVar.contains(obj);
            case 1:
                hqf hqfVar = (hqf) this.d;
                if (hqfVar == null) {
                    hqf hqfVar2 = new hqf(1, ((kqf) this).e);
                    this.d = hqfVar2;
                    hqfVar = hqfVar2;
                }
                return hqfVar.contains(obj);
            case 2:
                yrf yrfVar = (yrf) this.d;
                if (yrfVar == null) {
                    yrf yrfVar2 = new yrf(1, ((esf) this).e);
                    this.d = yrfVar2;
                    yrfVar = yrfVar2;
                }
                return yrfVar.contains(obj);
            case 3:
                iuf iufVar = (iuf) this.d;
                if (iufVar == null) {
                    puf pufVar = (puf) this;
                    iuf iufVar2 = new iuf(1, pufVar.h, pufVar.f);
                    this.d = iufVar2;
                    iufVar = iufVar2;
                }
                return iufVar.contains(obj);
            case 4:
                oig oigVar = (oig) this.d;
                if (oigVar == null) {
                    uig uigVar = (uig) this;
                    oig oigVar2 = new oig(1, uigVar.h, uigVar.f);
                    this.d = oigVar2;
                    oigVar = oigVar2;
                }
                return oigVar.contains(obj);
            case 5:
                mth mthVar = (mth) this.d;
                if (mthVar == null) {
                    mth mthVar2 = new mth(1, ((tth) this).e);
                    this.d = mthVar2;
                    mthVar = mthVar2;
                }
                return mthVar.contains(obj);
            default:
                xhf xhfVar = (xhf) this.d;
                if (xhfVar == null) {
                    xhf xhfVar2 = new xhf(1, ((gif) this).e);
                    this.d = xhfVar2;
                    xhfVar = xhfVar2;
                }
                return xhfVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                nkf nkfVar = (nkf) this.b;
                if (nkfVar != null) {
                    return nkfVar;
                }
                wkf wkfVar = (wkf) this;
                nkf nkfVar2 = new nkf(wkfVar, wkfVar.f, wkfVar.h);
                this.b = nkfVar2;
                return nkfVar2;
            case 1:
                aqf aqfVar = (aqf) this.b;
                if (aqfVar != null) {
                    return aqfVar;
                }
                kqf kqfVar = (kqf) this;
                aqf aqfVar2 = new aqf(kqfVar, kqfVar.e);
                this.b = aqfVar2;
                return aqfVar2;
            case 2:
                prf prfVar = (prf) this.b;
                if (prfVar != null) {
                    return prfVar;
                }
                esf esfVar = (esf) this;
                prf prfVar2 = new prf(esfVar, esfVar.e);
                this.b = prfVar2;
                return prfVar2;
            case 3:
                ztf ztfVar = (ztf) this.b;
                if (ztfVar != null) {
                    return ztfVar;
                }
                puf pufVar = (puf) this;
                ztf ztfVar2 = new ztf(pufVar, pufVar.f, pufVar.h);
                this.b = ztfVar2;
                return ztfVar2;
            case 4:
                qhg qhgVar = (qhg) this.b;
                if (qhgVar != null) {
                    return qhgVar;
                }
                uig uigVar = (uig) this;
                qhg qhgVar2 = new qhg(uigVar, uigVar.f, uigVar.h);
                this.b = qhgVar2;
                return qhgVar2;
            case 5:
                osh oshVar = (osh) this.b;
                if (oshVar != null) {
                    return oshVar;
                }
                tth tthVar = (tth) this;
                osh oshVar2 = new osh(tthVar, tthVar.e);
                this.b = oshVar2;
                return oshVar2;
            default:
                hhf hhfVar = (hhf) this.b;
                if (hhfVar != null) {
                    return hhfVar;
                }
                gif gifVar = (gif) this;
                hhf hhfVar2 = new hhf(gifVar, gifVar.e);
                this.b = hhfVar2;
                return hhfVar2;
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
                nkf nkfVar = (nkf) this.b;
                if (nkfVar == null) {
                    wkf wkfVar = (wkf) this;
                    nkf nkfVar2 = new nkf(wkfVar, wkfVar.f, wkfVar.h);
                    this.b = nkfVar2;
                    nkfVar = nkfVar2;
                }
                Iterator it = nkfVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                aqf aqfVar = (aqf) this.b;
                if (aqfVar == null) {
                    kqf kqfVar = (kqf) this;
                    aqf aqfVar2 = new aqf(kqfVar, kqfVar.e);
                    this.b = aqfVar2;
                    aqfVar = aqfVar2;
                }
                Iterator it2 = aqfVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                prf prfVar = (prf) this.b;
                if (prfVar == null) {
                    esf esfVar = (esf) this;
                    prf prfVar2 = new prf(esfVar, esfVar.e);
                    this.b = prfVar2;
                    prfVar = prfVar2;
                }
                Iterator it3 = prfVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                ztf ztfVar = (ztf) this.b;
                if (ztfVar == null) {
                    puf pufVar = (puf) this;
                    ztf ztfVar2 = new ztf(pufVar, pufVar.f, pufVar.h);
                    this.b = ztfVar2;
                    ztfVar = ztfVar2;
                }
                Iterator it4 = ztfVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                qhg qhgVar = (qhg) this.b;
                if (qhgVar == null) {
                    uig uigVar = (uig) this;
                    qhg qhgVar2 = new qhg(uigVar, uigVar.f, uigVar.h);
                    this.b = qhgVar2;
                    qhgVar = qhgVar2;
                }
                Iterator it5 = qhgVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                osh oshVar = (osh) this.b;
                if (oshVar == null) {
                    tth tthVar = (tth) this;
                    osh oshVar2 = new osh(tthVar, tthVar.e);
                    this.b = oshVar2;
                    oshVar = oshVar2;
                }
                Iterator it6 = oshVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                hhf hhfVar = (hhf) this.b;
                if (hhfVar == null) {
                    gif gifVar = (gif) this;
                    hhf hhfVar2 = new hhf(gifVar, gifVar.e);
                    this.b = hhfVar2;
                    hhfVar = hhfVar2;
                }
                Iterator it7 = hhfVar.iterator();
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
                if (((wkf) this).size() == 0) {
                }
                break;
            case 3:
                if (((puf) this).size() == 0) {
                }
                break;
            case 4:
                if (((uig) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                pkf pkfVar = (pkf) this.c;
                if (pkfVar != null) {
                    return pkfVar;
                }
                wkf wkfVar = (wkf) this;
                pkf pkfVar2 = new pkf(wkfVar, new tkf(0, wkfVar.h, wkfVar.f));
                this.c = pkfVar2;
                return pkfVar2;
            case 1:
                eqf eqfVar = (eqf) this.c;
                if (eqfVar != null) {
                    return eqfVar;
                }
                kqf kqfVar = (kqf) this;
                eqf eqfVar2 = new eqf(kqfVar, new hqf(0, kqfVar.e));
                this.c = eqfVar2;
                return eqfVar2;
            case 2:
                urf urfVar = (urf) this.c;
                if (urfVar != null) {
                    return urfVar;
                }
                esf esfVar = (esf) this;
                urf urfVar2 = new urf(esfVar, new yrf(0, esfVar.e));
                this.c = urfVar2;
                return urfVar2;
            case 3:
                fuf fufVar = (fuf) this.c;
                if (fufVar != null) {
                    return fufVar;
                }
                puf pufVar = (puf) this;
                fuf fufVar2 = new fuf(pufVar, new iuf(0, pufVar.h, pufVar.f));
                this.c = fufVar2;
                return fufVar2;
            case 4:
                iig iigVar = (iig) this.c;
                if (iigVar != null) {
                    return iigVar;
                }
                uig uigVar = (uig) this;
                iig iigVar2 = new iig(uigVar, new oig(0, uigVar.h, uigVar.f));
                this.c = iigVar2;
                return iigVar2;
            case 5:
                dth dthVar = (dth) this.c;
                if (dthVar != null) {
                    return dthVar;
                }
                tth tthVar = (tth) this;
                dth dthVar2 = new dth(tthVar, new mth(0, tthVar.e));
                this.c = dthVar2;
                return dthVar2;
            default:
                vhf vhfVar = (vhf) this.c;
                if (vhfVar != null) {
                    return vhfVar;
                }
                gif gifVar = (gif) this;
                vhf vhfVar2 = new vhf(gifVar, new xhf(0, gifVar.e));
                this.c = vhfVar2;
                return vhfVar2;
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
                int i = ((wkf) this).h;
                if (i < 0) {
                    po6.j(ayb.i(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((nkf) entrySet()).iterator();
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
                Iterator it2 = ((aqf) entrySet()).iterator();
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
                Iterator it3 = ((prf) entrySet()).iterator();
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
                int i2 = ((puf) this).h;
                if (i2 < 0) {
                    po6.j(ayb.i(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((ztf) entrySet()).iterator();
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
                int i3 = ((uig) this).h;
                if (i3 < 0) {
                    po6.j(ayb.i(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((qhg) entrySet()).iterator();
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
                Iterator it6 = ((osh) entrySet()).iterator();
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
                Iterator it7 = ((hhf) entrySet()).iterator();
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
                tkf tkfVar = (tkf) this.d;
                if (tkfVar != null) {
                    return tkfVar;
                }
                wkf wkfVar = (wkf) this;
                tkf tkfVar2 = new tkf(1, wkfVar.h, wkfVar.f);
                this.d = tkfVar2;
                return tkfVar2;
            case 1:
                hqf hqfVar = (hqf) this.d;
                if (hqfVar != null) {
                    return hqfVar;
                }
                hqf hqfVar2 = new hqf(1, ((kqf) this).e);
                this.d = hqfVar2;
                return hqfVar2;
            case 2:
                yrf yrfVar = (yrf) this.d;
                if (yrfVar != null) {
                    return yrfVar;
                }
                yrf yrfVar2 = new yrf(1, ((esf) this).e);
                this.d = yrfVar2;
                return yrfVar2;
            case 3:
                iuf iufVar = (iuf) this.d;
                if (iufVar != null) {
                    return iufVar;
                }
                puf pufVar = (puf) this;
                iuf iufVar2 = new iuf(1, pufVar.h, pufVar.f);
                this.d = iufVar2;
                return iufVar2;
            case 4:
                oig oigVar = (oig) this.d;
                if (oigVar != null) {
                    return oigVar;
                }
                uig uigVar = (uig) this;
                oig oigVar2 = new oig(1, uigVar.h, uigVar.f);
                this.d = oigVar2;
                return oigVar2;
            case 5:
                mth mthVar = (mth) this.d;
                if (mthVar != null) {
                    return mthVar;
                }
                mth mthVar2 = new mth(1, ((tth) this).e);
                this.d = mthVar2;
                return mthVar2;
            default:
                xhf xhfVar = (xhf) this.d;
                if (xhfVar != null) {
                    return xhfVar;
                }
                xhf xhfVar2 = new xhf(1, ((gif) this).e);
                this.d = xhfVar2;
                return xhfVar2;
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
