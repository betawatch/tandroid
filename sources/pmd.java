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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class pmd implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ pmd(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: pmd.b(java.util.Set):void");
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
                cod codVar = (cod) this.d;
                if (codVar == null) {
                    fod fodVar = (fod) this;
                    cod codVar2 = new cod(1, fodVar.h, fodVar.f);
                    this.d = codVar2;
                    codVar = codVar2;
                }
                return codVar.contains(obj);
            case 1:
                rtd rtdVar = (rtd) this.d;
                if (rtdVar == null) {
                    rtd rtdVar2 = new rtd(1, ((utd) this).e);
                    this.d = rtdVar2;
                    rtdVar = rtdVar2;
                }
                return rtdVar.contains(obj);
            case 2:
                hvd hvdVar = (hvd) this.d;
                if (hvdVar == null) {
                    hvd hvdVar2 = new hvd(1, ((nvd) this).e);
                    this.d = hvdVar2;
                    hvdVar = hvdVar2;
                }
                return hvdVar.contains(obj);
            case 3:
                sxd sxdVar = (sxd) this.d;
                if (sxdVar == null) {
                    yxd yxdVar = (yxd) this;
                    sxd sxdVar2 = new sxd(1, yxdVar.h, yxdVar.f);
                    this.d = sxdVar2;
                    sxdVar = sxdVar2;
                }
                return sxdVar.contains(obj);
            case 4:
                ame ameVar = (ame) this.d;
                if (ameVar == null) {
                    gme gmeVar = (gme) this;
                    ame ameVar2 = new ame(1, gmeVar.h, gmeVar.f);
                    this.d = ameVar2;
                    ameVar = ameVar2;
                }
                return ameVar.contains(obj);
            case 5:
                zwf zwfVar = (zwf) this.d;
                if (zwfVar == null) {
                    zwf zwfVar2 = new zwf(1, ((gxf) this).e);
                    this.d = zwfVar2;
                    zwfVar = zwfVar2;
                }
                return zwfVar.contains(obj);
            default:
                cld cldVar = (cld) this.d;
                if (cldVar == null) {
                    cld cldVar2 = new cld(1, ((mld) this).e);
                    this.d = cldVar2;
                    cldVar = cldVar2;
                }
                return cldVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                vnd vndVar = (vnd) this.b;
                if (vndVar != null) {
                    return vndVar;
                }
                fod fodVar = (fod) this;
                vnd vndVar2 = new vnd(fodVar, fodVar.f, fodVar.h);
                this.b = vndVar2;
                return vndVar2;
            case 1:
                ktd ktdVar = (ktd) this.b;
                if (ktdVar != null) {
                    return ktdVar;
                }
                utd utdVar = (utd) this;
                ktd ktdVar2 = new ktd(utdVar, utdVar.e);
                this.b = ktdVar2;
                return ktdVar2;
            case 2:
                yud yudVar = (yud) this.b;
                if (yudVar != null) {
                    return yudVar;
                }
                nvd nvdVar = (nvd) this;
                yud yudVar2 = new yud(nvdVar, nvdVar.e);
                this.b = yudVar2;
                return yudVar2;
            case 3:
                ixd ixdVar = (ixd) this.b;
                if (ixdVar != null) {
                    return ixdVar;
                }
                yxd yxdVar = (yxd) this;
                ixd ixdVar2 = new ixd(yxdVar, yxdVar.f, yxdVar.h);
                this.b = ixdVar2;
                return ixdVar2;
            case 4:
                ble bleVar = (ble) this.b;
                if (bleVar != null) {
                    return bleVar;
                }
                gme gmeVar = (gme) this;
                ble bleVar2 = new ble(gmeVar, gmeVar.f, gmeVar.h);
                this.b = bleVar2;
                return bleVar2;
            case 5:
                bwf bwfVar = (bwf) this.b;
                if (bwfVar != null) {
                    return bwfVar;
                }
                gxf gxfVar = (gxf) this;
                bwf bwfVar2 = new bwf(gxfVar, gxfVar.e);
                this.b = bwfVar2;
                return bwfVar2;
            default:
                mkd mkdVar = (mkd) this.b;
                if (mkdVar != null) {
                    return mkdVar;
                }
                mld mldVar = (mld) this;
                mkd mkdVar2 = new mkd(mldVar, mldVar.e);
                this.b = mkdVar2;
                return mkdVar2;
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
                vnd vndVar = (vnd) this.b;
                if (vndVar == null) {
                    fod fodVar = (fod) this;
                    vnd vndVar2 = new vnd(fodVar, fodVar.f, fodVar.h);
                    this.b = vndVar2;
                    vndVar = vndVar2;
                }
                Iterator it = vndVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                ktd ktdVar = (ktd) this.b;
                if (ktdVar == null) {
                    utd utdVar = (utd) this;
                    ktd ktdVar2 = new ktd(utdVar, utdVar.e);
                    this.b = ktdVar2;
                    ktdVar = ktdVar2;
                }
                Iterator it2 = ktdVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                yud yudVar = (yud) this.b;
                if (yudVar == null) {
                    nvd nvdVar = (nvd) this;
                    yud yudVar2 = new yud(nvdVar, nvdVar.e);
                    this.b = yudVar2;
                    yudVar = yudVar2;
                }
                Iterator it3 = yudVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                ixd ixdVar = (ixd) this.b;
                if (ixdVar == null) {
                    yxd yxdVar = (yxd) this;
                    ixd ixdVar2 = new ixd(yxdVar, yxdVar.f, yxdVar.h);
                    this.b = ixdVar2;
                    ixdVar = ixdVar2;
                }
                Iterator it4 = ixdVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                ble bleVar = (ble) this.b;
                if (bleVar == null) {
                    gme gmeVar = (gme) this;
                    ble bleVar2 = new ble(gmeVar, gmeVar.f, gmeVar.h);
                    this.b = bleVar2;
                    bleVar = bleVar2;
                }
                Iterator it5 = bleVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                bwf bwfVar = (bwf) this.b;
                if (bwfVar == null) {
                    gxf gxfVar = (gxf) this;
                    bwf bwfVar2 = new bwf(gxfVar, gxfVar.e);
                    this.b = bwfVar2;
                    bwfVar = bwfVar2;
                }
                Iterator it6 = bwfVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                mkd mkdVar = (mkd) this.b;
                if (mkdVar == null) {
                    mld mldVar = (mld) this;
                    mkd mkdVar2 = new mkd(mldVar, mldVar.e);
                    this.b = mkdVar2;
                    mkdVar = mkdVar2;
                }
                Iterator it7 = mkdVar.iterator();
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
                if (((fod) this).size() == 0) {
                }
                break;
            case 3:
                if (((yxd) this).size() == 0) {
                }
                break;
            case 4:
                if (((gme) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                xnd xndVar = (xnd) this.c;
                if (xndVar != null) {
                    return xndVar;
                }
                fod fodVar = (fod) this;
                xnd xndVar2 = new xnd(fodVar, new cod(0, fodVar.h, fodVar.f));
                this.c = xndVar2;
                return xndVar2;
            case 1:
                otd otdVar = (otd) this.c;
                if (otdVar != null) {
                    return otdVar;
                }
                utd utdVar = (utd) this;
                otd otdVar2 = new otd(utdVar, new rtd(0, utdVar.e));
                this.c = otdVar2;
                return otdVar2;
            case 2:
                dvd dvdVar = (dvd) this.c;
                if (dvdVar != null) {
                    return dvdVar;
                }
                nvd nvdVar = (nvd) this;
                dvd dvdVar2 = new dvd(nvdVar, new hvd(0, nvdVar.e));
                this.c = dvdVar2;
                return dvdVar2;
            case 3:
                oxd oxdVar = (oxd) this.c;
                if (oxdVar != null) {
                    return oxdVar;
                }
                yxd yxdVar = (yxd) this;
                oxd oxdVar2 = new oxd(yxdVar, new sxd(0, yxdVar.h, yxdVar.f));
                this.c = oxdVar2;
                return oxdVar2;
            case 4:
                ule uleVar = (ule) this.c;
                if (uleVar != null) {
                    return uleVar;
                }
                gme gmeVar = (gme) this;
                ule uleVar2 = new ule(gmeVar, new ame(0, gmeVar.h, gmeVar.f));
                this.c = uleVar2;
                return uleVar2;
            case 5:
                qwf qwfVar = (qwf) this.c;
                if (qwfVar != null) {
                    return qwfVar;
                }
                gxf gxfVar = (gxf) this;
                qwf qwfVar2 = new qwf(gxfVar, new zwf(0, gxfVar.e));
                this.c = qwfVar2;
                return qwfVar2;
            default:
                ald aldVar = (ald) this.c;
                if (aldVar != null) {
                    return aldVar;
                }
                mld mldVar = (mld) this;
                ald aldVar2 = new ald(mldVar, new cld(0, mldVar.e));
                this.c = aldVar2;
                return aldVar2;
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
                int i = ((fod) this).h;
                if (i < 0) {
                    ei6.j(ms9.j(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((vnd) entrySet()).iterator();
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
                Iterator it2 = ((ktd) entrySet()).iterator();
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
                Iterator it3 = ((yud) entrySet()).iterator();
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
                int i2 = ((yxd) this).h;
                if (i2 < 0) {
                    ei6.j(ms9.j(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((ixd) entrySet()).iterator();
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
                int i3 = ((gme) this).h;
                if (i3 < 0) {
                    ei6.j(ms9.j(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((ble) entrySet()).iterator();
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
                Iterator it6 = ((bwf) entrySet()).iterator();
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
                Iterator it7 = ((mkd) entrySet()).iterator();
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
                cod codVar = (cod) this.d;
                if (codVar != null) {
                    return codVar;
                }
                fod fodVar = (fod) this;
                cod codVar2 = new cod(1, fodVar.h, fodVar.f);
                this.d = codVar2;
                return codVar2;
            case 1:
                rtd rtdVar = (rtd) this.d;
                if (rtdVar != null) {
                    return rtdVar;
                }
                rtd rtdVar2 = new rtd(1, ((utd) this).e);
                this.d = rtdVar2;
                return rtdVar2;
            case 2:
                hvd hvdVar = (hvd) this.d;
                if (hvdVar != null) {
                    return hvdVar;
                }
                hvd hvdVar2 = new hvd(1, ((nvd) this).e);
                this.d = hvdVar2;
                return hvdVar2;
            case 3:
                sxd sxdVar = (sxd) this.d;
                if (sxdVar != null) {
                    return sxdVar;
                }
                yxd yxdVar = (yxd) this;
                sxd sxdVar2 = new sxd(1, yxdVar.h, yxdVar.f);
                this.d = sxdVar2;
                return sxdVar2;
            case 4:
                ame ameVar = (ame) this.d;
                if (ameVar != null) {
                    return ameVar;
                }
                gme gmeVar = (gme) this;
                ame ameVar2 = new ame(1, gmeVar.h, gmeVar.f);
                this.d = ameVar2;
                return ameVar2;
            case 5:
                zwf zwfVar = (zwf) this.d;
                if (zwfVar != null) {
                    return zwfVar;
                }
                zwf zwfVar2 = new zwf(1, ((gxf) this).e);
                this.d = zwfVar2;
                return zwfVar2;
            default:
                cld cldVar = (cld) this.d;
                if (cldVar != null) {
                    return cldVar;
                }
                cld cldVar2 = new cld(1, ((mld) this).e);
                this.d = cldVar2;
                return cldVar2;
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
