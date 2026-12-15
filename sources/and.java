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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class and implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ and(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: and.b(java.util.Set):void");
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
                nod nodVar = (nod) this.d;
                if (nodVar == null) {
                    qod qodVar = (qod) this;
                    nod nodVar2 = new nod(1, qodVar.h, qodVar.f);
                    this.d = nodVar2;
                    nodVar = nodVar2;
                }
                return nodVar.contains(obj);
            case 1:
                dud dudVar = (dud) this.d;
                if (dudVar == null) {
                    dud dudVar2 = new dud(1, ((gud) this).e);
                    this.d = dudVar2;
                    dudVar = dudVar2;
                }
                return dudVar.contains(obj);
            case 2:
                tvd tvdVar = (tvd) this.d;
                if (tvdVar == null) {
                    tvd tvdVar2 = new tvd(1, ((zvd) this).e);
                    this.d = tvdVar2;
                    tvdVar = tvdVar2;
                }
                return tvdVar.contains(obj);
            case 3:
                eyd eydVar = (eyd) this.d;
                if (eydVar == null) {
                    kyd kydVar = (kyd) this;
                    eyd eydVar2 = new eyd(1, kydVar.h, kydVar.f);
                    this.d = eydVar2;
                    eydVar = eydVar2;
                }
                return eydVar.contains(obj);
            case 4:
                mme mmeVar = (mme) this.d;
                if (mmeVar == null) {
                    sme smeVar = (sme) this;
                    mme mmeVar2 = new mme(1, smeVar.h, smeVar.f);
                    this.d = mmeVar2;
                    mmeVar = mmeVar2;
                }
                return mmeVar.contains(obj);
            case 5:
                lxf lxfVar = (lxf) this.d;
                if (lxfVar == null) {
                    lxf lxfVar2 = new lxf(1, ((sxf) this).e);
                    this.d = lxfVar2;
                    lxfVar = lxfVar2;
                }
                return lxfVar.contains(obj);
            default:
                nld nldVar = (nld) this.d;
                if (nldVar == null) {
                    nld nldVar2 = new nld(1, ((xld) this).e);
                    this.d = nldVar2;
                    nldVar = nldVar2;
                }
                return nldVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                god godVar = (god) this.b;
                if (godVar != null) {
                    return godVar;
                }
                qod qodVar = (qod) this;
                god godVar2 = new god(qodVar, qodVar.f, qodVar.h);
                this.b = godVar2;
                return godVar2;
            case 1:
                wtd wtdVar = (wtd) this.b;
                if (wtdVar != null) {
                    return wtdVar;
                }
                gud gudVar = (gud) this;
                wtd wtdVar2 = new wtd(gudVar, gudVar.e);
                this.b = wtdVar2;
                return wtdVar2;
            case 2:
                kvd kvdVar = (kvd) this.b;
                if (kvdVar != null) {
                    return kvdVar;
                }
                zvd zvdVar = (zvd) this;
                kvd kvdVar2 = new kvd(zvdVar, zvdVar.e);
                this.b = kvdVar2;
                return kvdVar2;
            case 3:
                uxd uxdVar = (uxd) this.b;
                if (uxdVar != null) {
                    return uxdVar;
                }
                kyd kydVar = (kyd) this;
                uxd uxdVar2 = new uxd(kydVar, kydVar.f, kydVar.h);
                this.b = uxdVar2;
                return uxdVar2;
            case 4:
                nle nleVar = (nle) this.b;
                if (nleVar != null) {
                    return nleVar;
                }
                sme smeVar = (sme) this;
                nle nleVar2 = new nle(smeVar, smeVar.f, smeVar.h);
                this.b = nleVar2;
                return nleVar2;
            case 5:
                nwf nwfVar = (nwf) this.b;
                if (nwfVar != null) {
                    return nwfVar;
                }
                sxf sxfVar = (sxf) this;
                nwf nwfVar2 = new nwf(sxfVar, sxfVar.e);
                this.b = nwfVar2;
                return nwfVar2;
            default:
                xkd xkdVar = (xkd) this.b;
                if (xkdVar != null) {
                    return xkdVar;
                }
                xld xldVar = (xld) this;
                xkd xkdVar2 = new xkd(xldVar, xldVar.e);
                this.b = xkdVar2;
                return xkdVar2;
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
                god godVar = (god) this.b;
                if (godVar == null) {
                    qod qodVar = (qod) this;
                    god godVar2 = new god(qodVar, qodVar.f, qodVar.h);
                    this.b = godVar2;
                    godVar = godVar2;
                }
                Iterator it = godVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                wtd wtdVar = (wtd) this.b;
                if (wtdVar == null) {
                    gud gudVar = (gud) this;
                    wtd wtdVar2 = new wtd(gudVar, gudVar.e);
                    this.b = wtdVar2;
                    wtdVar = wtdVar2;
                }
                Iterator it2 = wtdVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                kvd kvdVar = (kvd) this.b;
                if (kvdVar == null) {
                    zvd zvdVar = (zvd) this;
                    kvd kvdVar2 = new kvd(zvdVar, zvdVar.e);
                    this.b = kvdVar2;
                    kvdVar = kvdVar2;
                }
                Iterator it3 = kvdVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                uxd uxdVar = (uxd) this.b;
                if (uxdVar == null) {
                    kyd kydVar = (kyd) this;
                    uxd uxdVar2 = new uxd(kydVar, kydVar.f, kydVar.h);
                    this.b = uxdVar2;
                    uxdVar = uxdVar2;
                }
                Iterator it4 = uxdVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                nle nleVar = (nle) this.b;
                if (nleVar == null) {
                    sme smeVar = (sme) this;
                    nle nleVar2 = new nle(smeVar, smeVar.f, smeVar.h);
                    this.b = nleVar2;
                    nleVar = nleVar2;
                }
                Iterator it5 = nleVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                nwf nwfVar = (nwf) this.b;
                if (nwfVar == null) {
                    sxf sxfVar = (sxf) this;
                    nwf nwfVar2 = new nwf(sxfVar, sxfVar.e);
                    this.b = nwfVar2;
                    nwfVar = nwfVar2;
                }
                Iterator it6 = nwfVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                xkd xkdVar = (xkd) this.b;
                if (xkdVar == null) {
                    xld xldVar = (xld) this;
                    xkd xkdVar2 = new xkd(xldVar, xldVar.e);
                    this.b = xkdVar2;
                    xkdVar = xkdVar2;
                }
                Iterator it7 = xkdVar.iterator();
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
                if (((qod) this).size() == 0) {
                }
                break;
            case 3:
                if (((kyd) this).size() == 0) {
                }
                break;
            case 4:
                if (((sme) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                iod iodVar = (iod) this.c;
                if (iodVar != null) {
                    return iodVar;
                }
                qod qodVar = (qod) this;
                iod iodVar2 = new iod(qodVar, new nod(0, qodVar.h, qodVar.f));
                this.c = iodVar2;
                return iodVar2;
            case 1:
                aud audVar = (aud) this.c;
                if (audVar != null) {
                    return audVar;
                }
                gud gudVar = (gud) this;
                aud audVar2 = new aud(gudVar, new dud(0, gudVar.e));
                this.c = audVar2;
                return audVar2;
            case 2:
                pvd pvdVar = (pvd) this.c;
                if (pvdVar != null) {
                    return pvdVar;
                }
                zvd zvdVar = (zvd) this;
                pvd pvdVar2 = new pvd(zvdVar, new tvd(0, zvdVar.e));
                this.c = pvdVar2;
                return pvdVar2;
            case 3:
                ayd aydVar = (ayd) this.c;
                if (aydVar != null) {
                    return aydVar;
                }
                kyd kydVar = (kyd) this;
                ayd aydVar2 = new ayd(kydVar, new eyd(0, kydVar.h, kydVar.f));
                this.c = aydVar2;
                return aydVar2;
            case 4:
                gme gmeVar = (gme) this.c;
                if (gmeVar != null) {
                    return gmeVar;
                }
                sme smeVar = (sme) this;
                gme gmeVar2 = new gme(smeVar, new mme(0, smeVar.h, smeVar.f));
                this.c = gmeVar2;
                return gmeVar2;
            case 5:
                cxf cxfVar = (cxf) this.c;
                if (cxfVar != null) {
                    return cxfVar;
                }
                sxf sxfVar = (sxf) this;
                cxf cxfVar2 = new cxf(sxfVar, new lxf(0, sxfVar.e));
                this.c = cxfVar2;
                return cxfVar2;
            default:
                lld lldVar = (lld) this.c;
                if (lldVar != null) {
                    return lldVar;
                }
                xld xldVar = (xld) this;
                lld lldVar2 = new lld(xldVar, new nld(0, xldVar.e));
                this.c = lldVar2;
                return lldVar2;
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
                int i = ((qod) this).h;
                if (i < 0) {
                    hi6.j(qs9.j(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((god) entrySet()).iterator();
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
                Iterator it2 = ((wtd) entrySet()).iterator();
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
                Iterator it3 = ((kvd) entrySet()).iterator();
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
                int i2 = ((kyd) this).h;
                if (i2 < 0) {
                    hi6.j(qs9.j(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((uxd) entrySet()).iterator();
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
                int i3 = ((sme) this).h;
                if (i3 < 0) {
                    hi6.j(qs9.j(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((nle) entrySet()).iterator();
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
                Iterator it6 = ((nwf) entrySet()).iterator();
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
                Iterator it7 = ((xkd) entrySet()).iterator();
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
                nod nodVar = (nod) this.d;
                if (nodVar != null) {
                    return nodVar;
                }
                qod qodVar = (qod) this;
                nod nodVar2 = new nod(1, qodVar.h, qodVar.f);
                this.d = nodVar2;
                return nodVar2;
            case 1:
                dud dudVar = (dud) this.d;
                if (dudVar != null) {
                    return dudVar;
                }
                dud dudVar2 = new dud(1, ((gud) this).e);
                this.d = dudVar2;
                return dudVar2;
            case 2:
                tvd tvdVar = (tvd) this.d;
                if (tvdVar != null) {
                    return tvdVar;
                }
                tvd tvdVar2 = new tvd(1, ((zvd) this).e);
                this.d = tvdVar2;
                return tvdVar2;
            case 3:
                eyd eydVar = (eyd) this.d;
                if (eydVar != null) {
                    return eydVar;
                }
                kyd kydVar = (kyd) this;
                eyd eydVar2 = new eyd(1, kydVar.h, kydVar.f);
                this.d = eydVar2;
                return eydVar2;
            case 4:
                mme mmeVar = (mme) this.d;
                if (mmeVar != null) {
                    return mmeVar;
                }
                sme smeVar = (sme) this;
                mme mmeVar2 = new mme(1, smeVar.h, smeVar.f);
                this.d = mmeVar2;
                return mmeVar2;
            case 5:
                lxf lxfVar = (lxf) this.d;
                if (lxfVar != null) {
                    return lxfVar;
                }
                lxf lxfVar2 = new lxf(1, ((sxf) this).e);
                this.d = lxfVar2;
                return lxfVar2;
            default:
                nld nldVar = (nld) this.d;
                if (nldVar != null) {
                    return nldVar;
                }
                nld nldVar2 = new nld(1, ((xld) this).e);
                this.d = nldVar2;
                return nldVar2;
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
