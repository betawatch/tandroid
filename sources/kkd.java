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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class kkd implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ kkd(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: kkd.b(java.util.Set):void");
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
                xld xldVar = (xld) this.d;
                if (xldVar == null) {
                    amd amdVar = (amd) this;
                    xld xldVar2 = new xld(1, amdVar.h, amdVar.f);
                    this.d = xldVar2;
                    xldVar = xldVar2;
                }
                return xldVar.contains(obj);
            case 1:
                ord ordVar = (ord) this.d;
                if (ordVar == null) {
                    ord ordVar2 = new ord(1, ((rrd) this).e);
                    this.d = ordVar2;
                    ordVar = ordVar2;
                }
                return ordVar.contains(obj);
            case 2:
                etd etdVar = (etd) this.d;
                if (etdVar == null) {
                    etd etdVar2 = new etd(1, ((ktd) this).e);
                    this.d = etdVar2;
                    etdVar = etdVar2;
                }
                return etdVar.contains(obj);
            case 3:
                ovd ovdVar = (ovd) this.d;
                if (ovdVar == null) {
                    uvd uvdVar = (uvd) this;
                    ovd ovdVar2 = new ovd(1, uvdVar.h, uvdVar.f);
                    this.d = ovdVar2;
                    ovdVar = ovdVar2;
                }
                return ovdVar.contains(obj);
            case 4:
                wje wjeVar = (wje) this.d;
                if (wjeVar == null) {
                    cke ckeVar = (cke) this;
                    wje wjeVar2 = new wje(1, ckeVar.h, ckeVar.f);
                    this.d = wjeVar2;
                    wjeVar = wjeVar2;
                }
                return wjeVar.contains(obj);
            case 5:
                wuf wufVar = (wuf) this.d;
                if (wufVar == null) {
                    wuf wufVar2 = new wuf(1, ((dvf) this).e);
                    this.d = wufVar2;
                    wufVar = wufVar2;
                }
                return wufVar.contains(obj);
            default:
                xid xidVar = (xid) this.d;
                if (xidVar == null) {
                    xid xidVar2 = new xid(1, ((hjd) this).e);
                    this.d = xidVar2;
                    xidVar = xidVar2;
                }
                return xidVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                qld qldVar = (qld) this.b;
                if (qldVar != null) {
                    return qldVar;
                }
                amd amdVar = (amd) this;
                qld qldVar2 = new qld(amdVar, amdVar.f, amdVar.h);
                this.b = qldVar2;
                return qldVar2;
            case 1:
                hrd hrdVar = (hrd) this.b;
                if (hrdVar != null) {
                    return hrdVar;
                }
                rrd rrdVar = (rrd) this;
                hrd hrdVar2 = new hrd(rrdVar, rrdVar.e);
                this.b = hrdVar2;
                return hrdVar2;
            case 2:
                vsd vsdVar = (vsd) this.b;
                if (vsdVar != null) {
                    return vsdVar;
                }
                ktd ktdVar = (ktd) this;
                vsd vsdVar2 = new vsd(ktdVar, ktdVar.e);
                this.b = vsdVar2;
                return vsdVar2;
            case 3:
                fvd fvdVar = (fvd) this.b;
                if (fvdVar != null) {
                    return fvdVar;
                }
                uvd uvdVar = (uvd) this;
                fvd fvdVar2 = new fvd(uvdVar, uvdVar.f, uvdVar.h);
                this.b = fvdVar2;
                return fvdVar2;
            case 4:
                xie xieVar = (xie) this.b;
                if (xieVar != null) {
                    return xieVar;
                }
                cke ckeVar = (cke) this;
                xie xieVar2 = new xie(ckeVar, ckeVar.f, ckeVar.h);
                this.b = xieVar2;
                return xieVar2;
            case 5:
                xtf xtfVar = (xtf) this.b;
                if (xtfVar != null) {
                    return xtfVar;
                }
                dvf dvfVar = (dvf) this;
                xtf xtfVar2 = new xtf(dvfVar, dvfVar.e);
                this.b = xtfVar2;
                return xtfVar2;
            default:
                hid hidVar = (hid) this.b;
                if (hidVar != null) {
                    return hidVar;
                }
                hjd hjdVar = (hjd) this;
                hid hidVar2 = new hid(hjdVar, hjdVar.e);
                this.b = hidVar2;
                return hidVar2;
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
                qld qldVar = (qld) this.b;
                if (qldVar == null) {
                    amd amdVar = (amd) this;
                    qld qldVar2 = new qld(amdVar, amdVar.f, amdVar.h);
                    this.b = qldVar2;
                    qldVar = qldVar2;
                }
                Iterator it = qldVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                hrd hrdVar = (hrd) this.b;
                if (hrdVar == null) {
                    rrd rrdVar = (rrd) this;
                    hrd hrdVar2 = new hrd(rrdVar, rrdVar.e);
                    this.b = hrdVar2;
                    hrdVar = hrdVar2;
                }
                Iterator it2 = hrdVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                vsd vsdVar = (vsd) this.b;
                if (vsdVar == null) {
                    ktd ktdVar = (ktd) this;
                    vsd vsdVar2 = new vsd(ktdVar, ktdVar.e);
                    this.b = vsdVar2;
                    vsdVar = vsdVar2;
                }
                Iterator it3 = vsdVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                fvd fvdVar = (fvd) this.b;
                if (fvdVar == null) {
                    uvd uvdVar = (uvd) this;
                    fvd fvdVar2 = new fvd(uvdVar, uvdVar.f, uvdVar.h);
                    this.b = fvdVar2;
                    fvdVar = fvdVar2;
                }
                Iterator it4 = fvdVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                xie xieVar = (xie) this.b;
                if (xieVar == null) {
                    cke ckeVar = (cke) this;
                    xie xieVar2 = new xie(ckeVar, ckeVar.f, ckeVar.h);
                    this.b = xieVar2;
                    xieVar = xieVar2;
                }
                Iterator it5 = xieVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                xtf xtfVar = (xtf) this.b;
                if (xtfVar == null) {
                    dvf dvfVar = (dvf) this;
                    xtf xtfVar2 = new xtf(dvfVar, dvfVar.e);
                    this.b = xtfVar2;
                    xtfVar = xtfVar2;
                }
                Iterator it6 = xtfVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                hid hidVar = (hid) this.b;
                if (hidVar == null) {
                    hjd hjdVar = (hjd) this;
                    hid hidVar2 = new hid(hjdVar, hjdVar.e);
                    this.b = hidVar2;
                    hidVar = hidVar2;
                }
                Iterator it7 = hidVar.iterator();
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
                if (((amd) this).size() == 0) {
                }
                break;
            case 3:
                if (((uvd) this).size() == 0) {
                }
                break;
            case 4:
                if (((cke) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                sld sldVar = (sld) this.c;
                if (sldVar != null) {
                    return sldVar;
                }
                amd amdVar = (amd) this;
                sld sldVar2 = new sld(amdVar, new xld(0, amdVar.h, amdVar.f));
                this.c = sldVar2;
                return sldVar2;
            case 1:
                lrd lrdVar = (lrd) this.c;
                if (lrdVar != null) {
                    return lrdVar;
                }
                rrd rrdVar = (rrd) this;
                lrd lrdVar2 = new lrd(rrdVar, new ord(0, rrdVar.e));
                this.c = lrdVar2;
                return lrdVar2;
            case 2:
                atd atdVar = (atd) this.c;
                if (atdVar != null) {
                    return atdVar;
                }
                ktd ktdVar = (ktd) this;
                atd atdVar2 = new atd(ktdVar, new etd(0, ktdVar.e));
                this.c = atdVar2;
                return atdVar2;
            case 3:
                lvd lvdVar = (lvd) this.c;
                if (lvdVar != null) {
                    return lvdVar;
                }
                uvd uvdVar = (uvd) this;
                lvd lvdVar2 = new lvd(uvdVar, new ovd(0, uvdVar.h, uvdVar.f));
                this.c = lvdVar2;
                return lvdVar2;
            case 4:
                qje qjeVar = (qje) this.c;
                if (qjeVar != null) {
                    return qjeVar;
                }
                cke ckeVar = (cke) this;
                qje qjeVar2 = new qje(ckeVar, new wje(0, ckeVar.h, ckeVar.f));
                this.c = qjeVar2;
                return qjeVar2;
            case 5:
                nuf nufVar = (nuf) this.c;
                if (nufVar != null) {
                    return nufVar;
                }
                dvf dvfVar = (dvf) this;
                nuf nufVar2 = new nuf(dvfVar, new wuf(0, dvfVar.e));
                this.c = nufVar2;
                return nufVar2;
            default:
                vid vidVar = (vid) this.c;
                if (vidVar != null) {
                    return vidVar;
                }
                hjd hjdVar = (hjd) this;
                vid vidVar2 = new vid(hjdVar, new xid(0, hjdVar.e));
                this.c = vidVar2;
                return vidVar2;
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
                int i = ((amd) this).h;
                if (i < 0) {
                    eg6.i(to9.k(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((qld) entrySet()).iterator();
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
                Iterator it2 = ((hrd) entrySet()).iterator();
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
                Iterator it3 = ((vsd) entrySet()).iterator();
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
                int i2 = ((uvd) this).h;
                if (i2 < 0) {
                    eg6.i(to9.k(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((fvd) entrySet()).iterator();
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
                int i3 = ((cke) this).h;
                if (i3 < 0) {
                    eg6.i(to9.k(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((xie) entrySet()).iterator();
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
                Iterator it6 = ((xtf) entrySet()).iterator();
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
                Iterator it7 = ((hid) entrySet()).iterator();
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
                xld xldVar = (xld) this.d;
                if (xldVar != null) {
                    return xldVar;
                }
                amd amdVar = (amd) this;
                xld xldVar2 = new xld(1, amdVar.h, amdVar.f);
                this.d = xldVar2;
                return xldVar2;
            case 1:
                ord ordVar = (ord) this.d;
                if (ordVar != null) {
                    return ordVar;
                }
                ord ordVar2 = new ord(1, ((rrd) this).e);
                this.d = ordVar2;
                return ordVar2;
            case 2:
                etd etdVar = (etd) this.d;
                if (etdVar != null) {
                    return etdVar;
                }
                etd etdVar2 = new etd(1, ((ktd) this).e);
                this.d = etdVar2;
                return etdVar2;
            case 3:
                ovd ovdVar = (ovd) this.d;
                if (ovdVar != null) {
                    return ovdVar;
                }
                uvd uvdVar = (uvd) this;
                ovd ovdVar2 = new ovd(1, uvdVar.h, uvdVar.f);
                this.d = ovdVar2;
                return ovdVar2;
            case 4:
                wje wjeVar = (wje) this.d;
                if (wjeVar != null) {
                    return wjeVar;
                }
                cke ckeVar = (cke) this;
                wje wjeVar2 = new wje(1, ckeVar.h, ckeVar.f);
                this.d = wjeVar2;
                return wjeVar2;
            case 5:
                wuf wufVar = (wuf) this.d;
                if (wufVar != null) {
                    return wufVar;
                }
                wuf wufVar2 = new wuf(1, ((dvf) this).e);
                this.d = wufVar2;
                return wufVar2;
            default:
                xid xidVar = (xid) this.d;
                if (xidVar != null) {
                    return xidVar;
                }
                xid xidVar2 = new xid(1, ((hjd) this).e);
                this.d = xidVar2;
                return xidVar2;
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
