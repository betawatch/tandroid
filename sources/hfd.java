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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class hfd implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ hfd(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: hfd.b(java.util.Set):void");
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
                ugd ugdVar = (ugd) this.d;
                if (ugdVar == null) {
                    xgd xgdVar = (xgd) this;
                    ugd ugdVar2 = new ugd(1, xgdVar.h, xgdVar.f);
                    this.d = ugdVar2;
                    ugdVar = ugdVar2;
                }
                return ugdVar.contains(obj);
            case 1:
                jmd jmdVar = (jmd) this.d;
                if (jmdVar == null) {
                    jmd jmdVar2 = new jmd(1, ((mmd) this).e);
                    this.d = jmdVar2;
                    jmdVar = jmdVar2;
                }
                return jmdVar.contains(obj);
            case 2:
                aod aodVar = (aod) this.d;
                if (aodVar == null) {
                    aod aodVar2 = new aod(1, ((god) this).e);
                    this.d = aodVar2;
                    aodVar = aodVar2;
                }
                return aodVar.contains(obj);
            case 3:
                kqd kqdVar = (kqd) this.d;
                if (kqdVar == null) {
                    qqd qqdVar = (qqd) this;
                    kqd kqdVar2 = new kqd(1, qqdVar.h, qqdVar.f);
                    this.d = kqdVar2;
                    kqdVar = kqdVar2;
                }
                return kqdVar.contains(obj);
            case 4:
                tee teeVar = (tee) this.d;
                if (teeVar == null) {
                    afe afeVar = (afe) this;
                    tee teeVar2 = new tee(1, afeVar.h, afeVar.f);
                    this.d = teeVar2;
                    teeVar = teeVar2;
                }
                return teeVar.contains(obj);
            case 5:
                spf spfVar = (spf) this.d;
                if (spfVar == null) {
                    spf spfVar2 = new spf(1, ((zpf) this).e);
                    this.d = spfVar2;
                    spfVar = spfVar2;
                }
                return spfVar.contains(obj);
            default:
                udd uddVar = (udd) this.d;
                if (uddVar == null) {
                    udd uddVar2 = new udd(1, ((eed) this).e);
                    this.d = uddVar2;
                    uddVar = uddVar2;
                }
                return uddVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                ngd ngdVar = (ngd) this.b;
                if (ngdVar != null) {
                    return ngdVar;
                }
                xgd xgdVar = (xgd) this;
                ngd ngdVar2 = new ngd(xgdVar, xgdVar.f, xgdVar.h);
                this.b = ngdVar2;
                return ngdVar2;
            case 1:
                cmd cmdVar = (cmd) this.b;
                if (cmdVar != null) {
                    return cmdVar;
                }
                mmd mmdVar = (mmd) this;
                cmd cmdVar2 = new cmd(mmdVar, mmdVar.e);
                this.b = cmdVar2;
                return cmdVar2;
            case 2:
                rnd rndVar = (rnd) this.b;
                if (rndVar != null) {
                    return rndVar;
                }
                god godVar = (god) this;
                rnd rndVar2 = new rnd(godVar, godVar.e);
                this.b = rndVar2;
                return rndVar2;
            case 3:
                bqd bqdVar = (bqd) this.b;
                if (bqdVar != null) {
                    return bqdVar;
                }
                qqd qqdVar = (qqd) this;
                bqd bqdVar2 = new bqd(qqdVar, qqdVar.f, qqdVar.h);
                this.b = bqdVar2;
                return bqdVar2;
            case 4:
                vde vdeVar = (vde) this.b;
                if (vdeVar != null) {
                    return vdeVar;
                }
                afe afeVar = (afe) this;
                vde vdeVar2 = new vde(afeVar, afeVar.f, afeVar.h);
                this.b = vdeVar2;
                return vdeVar2;
            case 5:
                uof uofVar = (uof) this.b;
                if (uofVar != null) {
                    return uofVar;
                }
                zpf zpfVar = (zpf) this;
                uof uofVar2 = new uof(zpfVar, zpfVar.e);
                this.b = uofVar2;
                return uofVar2;
            default:
                edd eddVar = (edd) this.b;
                if (eddVar != null) {
                    return eddVar;
                }
                eed eedVar = (eed) this;
                edd eddVar2 = new edd(eedVar, eedVar.e);
                this.b = eddVar2;
                return eddVar2;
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
                ngd ngdVar = (ngd) this.b;
                if (ngdVar == null) {
                    xgd xgdVar = (xgd) this;
                    ngd ngdVar2 = new ngd(xgdVar, xgdVar.f, xgdVar.h);
                    this.b = ngdVar2;
                    ngdVar = ngdVar2;
                }
                Iterator it = ngdVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                cmd cmdVar = (cmd) this.b;
                if (cmdVar == null) {
                    mmd mmdVar = (mmd) this;
                    cmd cmdVar2 = new cmd(mmdVar, mmdVar.e);
                    this.b = cmdVar2;
                    cmdVar = cmdVar2;
                }
                Iterator it2 = cmdVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                rnd rndVar = (rnd) this.b;
                if (rndVar == null) {
                    god godVar = (god) this;
                    rnd rndVar2 = new rnd(godVar, godVar.e);
                    this.b = rndVar2;
                    rndVar = rndVar2;
                }
                Iterator it3 = rndVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                bqd bqdVar = (bqd) this.b;
                if (bqdVar == null) {
                    qqd qqdVar = (qqd) this;
                    bqd bqdVar2 = new bqd(qqdVar, qqdVar.f, qqdVar.h);
                    this.b = bqdVar2;
                    bqdVar = bqdVar2;
                }
                Iterator it4 = bqdVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                vde vdeVar = (vde) this.b;
                if (vdeVar == null) {
                    afe afeVar = (afe) this;
                    vde vdeVar2 = new vde(afeVar, afeVar.f, afeVar.h);
                    this.b = vdeVar2;
                    vdeVar = vdeVar2;
                }
                Iterator it5 = vdeVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                uof uofVar = (uof) this.b;
                if (uofVar == null) {
                    zpf zpfVar = (zpf) this;
                    uof uofVar2 = new uof(zpfVar, zpfVar.e);
                    this.b = uofVar2;
                    uofVar = uofVar2;
                }
                Iterator it6 = uofVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                edd eddVar = (edd) this.b;
                if (eddVar == null) {
                    eed eedVar = (eed) this;
                    edd eddVar2 = new edd(eedVar, eedVar.e);
                    this.b = eddVar2;
                    eddVar = eddVar2;
                }
                Iterator it7 = eddVar.iterator();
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
                if (((xgd) this).size() == 0) {
                }
                break;
            case 3:
                if (((qqd) this).size() == 0) {
                }
                break;
            case 4:
                if (((afe) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                pgd pgdVar = (pgd) this.c;
                if (pgdVar != null) {
                    return pgdVar;
                }
                xgd xgdVar = (xgd) this;
                pgd pgdVar2 = new pgd(xgdVar, new ugd(0, xgdVar.h, xgdVar.f));
                this.c = pgdVar2;
                return pgdVar2;
            case 1:
                gmd gmdVar = (gmd) this.c;
                if (gmdVar != null) {
                    return gmdVar;
                }
                mmd mmdVar = (mmd) this;
                gmd gmdVar2 = new gmd(mmdVar, new jmd(0, mmdVar.e));
                this.c = gmdVar2;
                return gmdVar2;
            case 2:
                wnd wndVar = (wnd) this.c;
                if (wndVar != null) {
                    return wndVar;
                }
                god godVar = (god) this;
                wnd wndVar2 = new wnd(godVar, new aod(0, godVar.e));
                this.c = wndVar2;
                return wndVar2;
            case 3:
                hqd hqdVar = (hqd) this.c;
                if (hqdVar != null) {
                    return hqdVar;
                }
                qqd qqdVar = (qqd) this;
                hqd hqdVar2 = new hqd(qqdVar, new kqd(0, qqdVar.h, qqdVar.f));
                this.c = hqdVar2;
                return hqdVar2;
            case 4:
                nee neeVar = (nee) this.c;
                if (neeVar != null) {
                    return neeVar;
                }
                afe afeVar = (afe) this;
                nee neeVar2 = new nee(afeVar, new tee(0, afeVar.h, afeVar.f));
                this.c = neeVar2;
                return neeVar2;
            case 5:
                jpf jpfVar = (jpf) this.c;
                if (jpfVar != null) {
                    return jpfVar;
                }
                zpf zpfVar = (zpf) this;
                jpf jpfVar2 = new jpf(zpfVar, new spf(0, zpfVar.e));
                this.c = jpfVar2;
                return jpfVar2;
            default:
                sdd sddVar = (sdd) this.c;
                if (sddVar != null) {
                    return sddVar;
                }
                eed eedVar = (eed) this;
                sdd sddVar2 = new sdd(eedVar, new udd(0, eedVar.e));
                this.c = sddVar2;
                return sddVar2;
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
                int i = ((xgd) this).h;
                if (i < 0) {
                    no5.i(mk9.k(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((ngd) entrySet()).iterator();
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
                Iterator it2 = ((cmd) entrySet()).iterator();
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
                Iterator it3 = ((rnd) entrySet()).iterator();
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
                int i2 = ((qqd) this).h;
                if (i2 < 0) {
                    no5.i(mk9.k(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((bqd) entrySet()).iterator();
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
                int i3 = ((afe) this).h;
                if (i3 < 0) {
                    no5.i(mk9.k(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((vde) entrySet()).iterator();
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
                Iterator it6 = ((uof) entrySet()).iterator();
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
                Iterator it7 = ((edd) entrySet()).iterator();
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
                ugd ugdVar = (ugd) this.d;
                if (ugdVar != null) {
                    return ugdVar;
                }
                xgd xgdVar = (xgd) this;
                ugd ugdVar2 = new ugd(1, xgdVar.h, xgdVar.f);
                this.d = ugdVar2;
                return ugdVar2;
            case 1:
                jmd jmdVar = (jmd) this.d;
                if (jmdVar != null) {
                    return jmdVar;
                }
                jmd jmdVar2 = new jmd(1, ((mmd) this).e);
                this.d = jmdVar2;
                return jmdVar2;
            case 2:
                aod aodVar = (aod) this.d;
                if (aodVar != null) {
                    return aodVar;
                }
                aod aodVar2 = new aod(1, ((god) this).e);
                this.d = aodVar2;
                return aodVar2;
            case 3:
                kqd kqdVar = (kqd) this.d;
                if (kqdVar != null) {
                    return kqdVar;
                }
                qqd qqdVar = (qqd) this;
                kqd kqdVar2 = new kqd(1, qqdVar.h, qqdVar.f);
                this.d = kqdVar2;
                return kqdVar2;
            case 4:
                tee teeVar = (tee) this.d;
                if (teeVar != null) {
                    return teeVar;
                }
                afe afeVar = (afe) this;
                tee teeVar2 = new tee(1, afeVar.h, afeVar.f);
                this.d = teeVar2;
                return teeVar2;
            case 5:
                spf spfVar = (spf) this.d;
                if (spfVar != null) {
                    return spfVar;
                }
                spf spfVar2 = new spf(1, ((zpf) this).e);
                this.d = spfVar2;
                return spfVar2;
            default:
                udd uddVar = (udd) this.d;
                if (uddVar != null) {
                    return uddVar;
                }
                udd uddVar2 = new udd(1, ((eed) this).e);
                this.d = uddVar2;
                return uddVar2;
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
