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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class rhd implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ rhd(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: rhd.b(java.util.Set):void");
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
                ejd ejdVar = (ejd) this.d;
                if (ejdVar == null) {
                    hjd hjdVar = (hjd) this;
                    ejd ejdVar2 = new ejd(1, hjdVar.h, hjdVar.f);
                    this.d = ejdVar2;
                    ejdVar = ejdVar2;
                }
                return ejdVar.contains(obj);
            case 1:
                uod uodVar = (uod) this.d;
                if (uodVar == null) {
                    uod uodVar2 = new uod(1, ((xod) this).e);
                    this.d = uodVar2;
                    uodVar = uodVar2;
                }
                return uodVar.contains(obj);
            case 2:
                kqd kqdVar = (kqd) this.d;
                if (kqdVar == null) {
                    kqd kqdVar2 = new kqd(1, ((qqd) this).e);
                    this.d = kqdVar2;
                    kqdVar = kqdVar2;
                }
                return kqdVar.contains(obj);
            case 3:
                vsd vsdVar = (vsd) this.d;
                if (vsdVar == null) {
                    btd btdVar = (btd) this;
                    vsd vsdVar2 = new vsd(1, btdVar.h, btdVar.f);
                    this.d = vsdVar2;
                    vsdVar = vsdVar2;
                }
                return vsdVar.contains(obj);
            case 4:
                dhe dheVar = (dhe) this.d;
                if (dheVar == null) {
                    jhe jheVar = (jhe) this;
                    dhe dheVar2 = new dhe(1, jheVar.h, jheVar.f);
                    this.d = dheVar2;
                    dheVar = dheVar2;
                }
                return dheVar.contains(obj);
            case 5:
                bsf bsfVar = (bsf) this.d;
                if (bsfVar == null) {
                    bsf bsfVar2 = new bsf(1, ((isf) this).e);
                    this.d = bsfVar2;
                    bsfVar = bsfVar2;
                }
                return bsfVar.contains(obj);
            default:
                egd egdVar = (egd) this.d;
                if (egdVar == null) {
                    egd egdVar2 = new egd(1, ((ogd) this).e);
                    this.d = egdVar2;
                    egdVar = egdVar2;
                }
                return egdVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                xid xidVar = (xid) this.b;
                if (xidVar != null) {
                    return xidVar;
                }
                hjd hjdVar = (hjd) this;
                xid xidVar2 = new xid(hjdVar, hjdVar.f, hjdVar.h);
                this.b = xidVar2;
                return xidVar2;
            case 1:
                nod nodVar = (nod) this.b;
                if (nodVar != null) {
                    return nodVar;
                }
                xod xodVar = (xod) this;
                nod nodVar2 = new nod(xodVar, xodVar.e);
                this.b = nodVar2;
                return nodVar2;
            case 2:
                bqd bqdVar = (bqd) this.b;
                if (bqdVar != null) {
                    return bqdVar;
                }
                qqd qqdVar = (qqd) this;
                bqd bqdVar2 = new bqd(qqdVar, qqdVar.e);
                this.b = bqdVar2;
                return bqdVar2;
            case 3:
                lsd lsdVar = (lsd) this.b;
                if (lsdVar != null) {
                    return lsdVar;
                }
                btd btdVar = (btd) this;
                lsd lsdVar2 = new lsd(btdVar, btdVar.f, btdVar.h);
                this.b = lsdVar2;
                return lsdVar2;
            case 4:
                ege egeVar = (ege) this.b;
                if (egeVar != null) {
                    return egeVar;
                }
                jhe jheVar = (jhe) this;
                ege egeVar2 = new ege(jheVar, jheVar.f, jheVar.h);
                this.b = egeVar2;
                return egeVar2;
            case 5:
                drf drfVar = (drf) this.b;
                if (drfVar != null) {
                    return drfVar;
                }
                isf isfVar = (isf) this;
                drf drfVar2 = new drf(isfVar, isfVar.e);
                this.b = drfVar2;
                return drfVar2;
            default:
                ofd ofdVar = (ofd) this.b;
                if (ofdVar != null) {
                    return ofdVar;
                }
                ogd ogdVar = (ogd) this;
                ofd ofdVar2 = new ofd(ogdVar, ogdVar.e);
                this.b = ofdVar2;
                return ofdVar2;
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
                xid xidVar = (xid) this.b;
                if (xidVar == null) {
                    hjd hjdVar = (hjd) this;
                    xid xidVar2 = new xid(hjdVar, hjdVar.f, hjdVar.h);
                    this.b = xidVar2;
                    xidVar = xidVar2;
                }
                Iterator it = xidVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                nod nodVar = (nod) this.b;
                if (nodVar == null) {
                    xod xodVar = (xod) this;
                    nod nodVar2 = new nod(xodVar, xodVar.e);
                    this.b = nodVar2;
                    nodVar = nodVar2;
                }
                Iterator it2 = nodVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                bqd bqdVar = (bqd) this.b;
                if (bqdVar == null) {
                    qqd qqdVar = (qqd) this;
                    bqd bqdVar2 = new bqd(qqdVar, qqdVar.e);
                    this.b = bqdVar2;
                    bqdVar = bqdVar2;
                }
                Iterator it3 = bqdVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                lsd lsdVar = (lsd) this.b;
                if (lsdVar == null) {
                    btd btdVar = (btd) this;
                    lsd lsdVar2 = new lsd(btdVar, btdVar.f, btdVar.h);
                    this.b = lsdVar2;
                    lsdVar = lsdVar2;
                }
                Iterator it4 = lsdVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                ege egeVar = (ege) this.b;
                if (egeVar == null) {
                    jhe jheVar = (jhe) this;
                    ege egeVar2 = new ege(jheVar, jheVar.f, jheVar.h);
                    this.b = egeVar2;
                    egeVar = egeVar2;
                }
                Iterator it5 = egeVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                drf drfVar = (drf) this.b;
                if (drfVar == null) {
                    isf isfVar = (isf) this;
                    drf drfVar2 = new drf(isfVar, isfVar.e);
                    this.b = drfVar2;
                    drfVar = drfVar2;
                }
                Iterator it6 = drfVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                ofd ofdVar = (ofd) this.b;
                if (ofdVar == null) {
                    ogd ogdVar = (ogd) this;
                    ofd ofdVar2 = new ofd(ogdVar, ogdVar.e);
                    this.b = ofdVar2;
                    ofdVar = ofdVar2;
                }
                Iterator it7 = ofdVar.iterator();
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
                if (((hjd) this).size() == 0) {
                }
                break;
            case 3:
                if (((btd) this).size() == 0) {
                }
                break;
            case 4:
                if (((jhe) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                zid zidVar = (zid) this.c;
                if (zidVar != null) {
                    return zidVar;
                }
                hjd hjdVar = (hjd) this;
                zid zidVar2 = new zid(hjdVar, new ejd(0, hjdVar.h, hjdVar.f));
                this.c = zidVar2;
                return zidVar2;
            case 1:
                rod rodVar = (rod) this.c;
                if (rodVar != null) {
                    return rodVar;
                }
                xod xodVar = (xod) this;
                rod rodVar2 = new rod(xodVar, new uod(0, xodVar.e));
                this.c = rodVar2;
                return rodVar2;
            case 2:
                gqd gqdVar = (gqd) this.c;
                if (gqdVar != null) {
                    return gqdVar;
                }
                qqd qqdVar = (qqd) this;
                gqd gqdVar2 = new gqd(qqdVar, new kqd(0, qqdVar.e));
                this.c = gqdVar2;
                return gqdVar2;
            case 3:
                ssd ssdVar = (ssd) this.c;
                if (ssdVar != null) {
                    return ssdVar;
                }
                btd btdVar = (btd) this;
                ssd ssdVar2 = new ssd(btdVar, new vsd(0, btdVar.h, btdVar.f));
                this.c = ssdVar2;
                return ssdVar2;
            case 4:
                xge xgeVar = (xge) this.c;
                if (xgeVar != null) {
                    return xgeVar;
                }
                jhe jheVar = (jhe) this;
                xge xgeVar2 = new xge(jheVar, new dhe(0, jheVar.h, jheVar.f));
                this.c = xgeVar2;
                return xgeVar2;
            case 5:
                srf srfVar = (srf) this.c;
                if (srfVar != null) {
                    return srfVar;
                }
                isf isfVar = (isf) this;
                srf srfVar2 = new srf(isfVar, new bsf(0, isfVar.e));
                this.c = srfVar2;
                return srfVar2;
            default:
                cgd cgdVar = (cgd) this.c;
                if (cgdVar != null) {
                    return cgdVar;
                }
                ogd ogdVar = (ogd) this;
                cgd cgdVar2 = new cgd(ogdVar, new egd(0, ogdVar.e));
                this.c = cgdVar2;
                return cgdVar2;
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
                int i = ((hjd) this).h;
                if (i < 0) {
                    te6.i(nm9.j(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((xid) entrySet()).iterator();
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
                Iterator it2 = ((nod) entrySet()).iterator();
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
                Iterator it3 = ((bqd) entrySet()).iterator();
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
                int i2 = ((btd) this).h;
                if (i2 < 0) {
                    te6.i(nm9.j(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((lsd) entrySet()).iterator();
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
                int i3 = ((jhe) this).h;
                if (i3 < 0) {
                    te6.i(nm9.j(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((ege) entrySet()).iterator();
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
                Iterator it6 = ((drf) entrySet()).iterator();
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
                Iterator it7 = ((ofd) entrySet()).iterator();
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
                ejd ejdVar = (ejd) this.d;
                if (ejdVar != null) {
                    return ejdVar;
                }
                hjd hjdVar = (hjd) this;
                ejd ejdVar2 = new ejd(1, hjdVar.h, hjdVar.f);
                this.d = ejdVar2;
                return ejdVar2;
            case 1:
                uod uodVar = (uod) this.d;
                if (uodVar != null) {
                    return uodVar;
                }
                uod uodVar2 = new uod(1, ((xod) this).e);
                this.d = uodVar2;
                return uodVar2;
            case 2:
                kqd kqdVar = (kqd) this.d;
                if (kqdVar != null) {
                    return kqdVar;
                }
                kqd kqdVar2 = new kqd(1, ((qqd) this).e);
                this.d = kqdVar2;
                return kqdVar2;
            case 3:
                vsd vsdVar = (vsd) this.d;
                if (vsdVar != null) {
                    return vsdVar;
                }
                btd btdVar = (btd) this;
                vsd vsdVar2 = new vsd(1, btdVar.h, btdVar.f);
                this.d = vsdVar2;
                return vsdVar2;
            case 4:
                dhe dheVar = (dhe) this.d;
                if (dheVar != null) {
                    return dheVar;
                }
                jhe jheVar = (jhe) this;
                dhe dheVar2 = new dhe(1, jheVar.h, jheVar.f);
                this.d = dheVar2;
                return dheVar2;
            case 5:
                bsf bsfVar = (bsf) this.d;
                if (bsfVar != null) {
                    return bsfVar;
                }
                bsf bsfVar2 = new bsf(1, ((isf) this).e);
                this.d = bsfVar2;
                return bsfVar2;
            default:
                egd egdVar = (egd) this.d;
                if (egdVar != null) {
                    return egdVar;
                }
                egd egdVar2 = new egd(1, ((ogd) this).e);
                this.d = egdVar2;
                return egdVar2;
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
