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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class ngd implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ ngd(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: ngd.b(java.util.Set):void");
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
                aid aidVar = (aid) this.d;
                if (aidVar == null) {
                    did didVar = (did) this;
                    aid aidVar2 = new aid(1, didVar.h, didVar.f);
                    this.d = aidVar2;
                    aidVar = aidVar2;
                }
                return aidVar.contains(obj);
            case 1:
                pnd pndVar = (pnd) this.d;
                if (pndVar == null) {
                    pnd pndVar2 = new pnd(1, ((snd) this).e);
                    this.d = pndVar2;
                    pndVar = pndVar2;
                }
                return pndVar.contains(obj);
            case 2:
                gpd gpdVar = (gpd) this.d;
                if (gpdVar == null) {
                    gpd gpdVar2 = new gpd(1, ((mpd) this).e);
                    this.d = gpdVar2;
                    gpdVar = gpdVar2;
                }
                return gpdVar.contains(obj);
            case 3:
                qrd qrdVar = (qrd) this.d;
                if (qrdVar == null) {
                    wrd wrdVar = (wrd) this;
                    qrd qrdVar2 = new qrd(1, wrdVar.h, wrdVar.f);
                    this.d = qrdVar2;
                    qrdVar = qrdVar2;
                }
                return qrdVar.contains(obj);
            case 4:
                zfe zfeVar = (zfe) this.d;
                if (zfeVar == null) {
                    gge ggeVar = (gge) this;
                    zfe zfeVar2 = new zfe(1, ggeVar.h, ggeVar.f);
                    this.d = zfeVar2;
                    zfeVar = zfeVar2;
                }
                return zfeVar.contains(obj);
            case 5:
                yqf yqfVar = (yqf) this.d;
                if (yqfVar == null) {
                    yqf yqfVar2 = new yqf(1, ((frf) this).e);
                    this.d = yqfVar2;
                    yqfVar = yqfVar2;
                }
                return yqfVar.contains(obj);
            default:
                afd afdVar = (afd) this.d;
                if (afdVar == null) {
                    afd afdVar2 = new afd(1, ((kfd) this).e);
                    this.d = afdVar2;
                    afdVar = afdVar2;
                }
                return afdVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                thd thdVar = (thd) this.b;
                if (thdVar != null) {
                    return thdVar;
                }
                did didVar = (did) this;
                thd thdVar2 = new thd(didVar, didVar.f, didVar.h);
                this.b = thdVar2;
                return thdVar2;
            case 1:
                ind indVar = (ind) this.b;
                if (indVar != null) {
                    return indVar;
                }
                snd sndVar = (snd) this;
                ind indVar2 = new ind(sndVar, sndVar.e);
                this.b = indVar2;
                return indVar2;
            case 2:
                xod xodVar = (xod) this.b;
                if (xodVar != null) {
                    return xodVar;
                }
                mpd mpdVar = (mpd) this;
                xod xodVar2 = new xod(mpdVar, mpdVar.e);
                this.b = xodVar2;
                return xodVar2;
            case 3:
                hrd hrdVar = (hrd) this.b;
                if (hrdVar != null) {
                    return hrdVar;
                }
                wrd wrdVar = (wrd) this;
                hrd hrdVar2 = new hrd(wrdVar, wrdVar.f, wrdVar.h);
                this.b = hrdVar2;
                return hrdVar2;
            case 4:
                bfe bfeVar = (bfe) this.b;
                if (bfeVar != null) {
                    return bfeVar;
                }
                gge ggeVar = (gge) this;
                bfe bfeVar2 = new bfe(ggeVar, ggeVar.f, ggeVar.h);
                this.b = bfeVar2;
                return bfeVar2;
            case 5:
                aqf aqfVar = (aqf) this.b;
                if (aqfVar != null) {
                    return aqfVar;
                }
                frf frfVar = (frf) this;
                aqf aqfVar2 = new aqf(frfVar, frfVar.e);
                this.b = aqfVar2;
                return aqfVar2;
            default:
                ked kedVar = (ked) this.b;
                if (kedVar != null) {
                    return kedVar;
                }
                kfd kfdVar = (kfd) this;
                ked kedVar2 = new ked(kfdVar, kfdVar.e);
                this.b = kedVar2;
                return kedVar2;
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
                thd thdVar = (thd) this.b;
                if (thdVar == null) {
                    did didVar = (did) this;
                    thd thdVar2 = new thd(didVar, didVar.f, didVar.h);
                    this.b = thdVar2;
                    thdVar = thdVar2;
                }
                Iterator it = thdVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                ind indVar = (ind) this.b;
                if (indVar == null) {
                    snd sndVar = (snd) this;
                    ind indVar2 = new ind(sndVar, sndVar.e);
                    this.b = indVar2;
                    indVar = indVar2;
                }
                Iterator it2 = indVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                xod xodVar = (xod) this.b;
                if (xodVar == null) {
                    mpd mpdVar = (mpd) this;
                    xod xodVar2 = new xod(mpdVar, mpdVar.e);
                    this.b = xodVar2;
                    xodVar = xodVar2;
                }
                Iterator it3 = xodVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                hrd hrdVar = (hrd) this.b;
                if (hrdVar == null) {
                    wrd wrdVar = (wrd) this;
                    hrd hrdVar2 = new hrd(wrdVar, wrdVar.f, wrdVar.h);
                    this.b = hrdVar2;
                    hrdVar = hrdVar2;
                }
                Iterator it4 = hrdVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                bfe bfeVar = (bfe) this.b;
                if (bfeVar == null) {
                    gge ggeVar = (gge) this;
                    bfe bfeVar2 = new bfe(ggeVar, ggeVar.f, ggeVar.h);
                    this.b = bfeVar2;
                    bfeVar = bfeVar2;
                }
                Iterator it5 = bfeVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                aqf aqfVar = (aqf) this.b;
                if (aqfVar == null) {
                    frf frfVar = (frf) this;
                    aqf aqfVar2 = new aqf(frfVar, frfVar.e);
                    this.b = aqfVar2;
                    aqfVar = aqfVar2;
                }
                Iterator it6 = aqfVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                ked kedVar = (ked) this.b;
                if (kedVar == null) {
                    kfd kfdVar = (kfd) this;
                    ked kedVar2 = new ked(kfdVar, kfdVar.e);
                    this.b = kedVar2;
                    kedVar = kedVar2;
                }
                Iterator it7 = kedVar.iterator();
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
                if (((did) this).size() == 0) {
                }
                break;
            case 3:
                if (((wrd) this).size() == 0) {
                }
                break;
            case 4:
                if (((gge) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                vhd vhdVar = (vhd) this.c;
                if (vhdVar != null) {
                    return vhdVar;
                }
                did didVar = (did) this;
                vhd vhdVar2 = new vhd(didVar, new aid(0, didVar.h, didVar.f));
                this.c = vhdVar2;
                return vhdVar2;
            case 1:
                mnd mndVar = (mnd) this.c;
                if (mndVar != null) {
                    return mndVar;
                }
                snd sndVar = (snd) this;
                mnd mndVar2 = new mnd(sndVar, new pnd(0, sndVar.e));
                this.c = mndVar2;
                return mndVar2;
            case 2:
                cpd cpdVar = (cpd) this.c;
                if (cpdVar != null) {
                    return cpdVar;
                }
                mpd mpdVar = (mpd) this;
                cpd cpdVar2 = new cpd(mpdVar, new gpd(0, mpdVar.e));
                this.c = cpdVar2;
                return cpdVar2;
            case 3:
                nrd nrdVar = (nrd) this.c;
                if (nrdVar != null) {
                    return nrdVar;
                }
                wrd wrdVar = (wrd) this;
                nrd nrdVar2 = new nrd(wrdVar, new qrd(0, wrdVar.h, wrdVar.f));
                this.c = nrdVar2;
                return nrdVar2;
            case 4:
                tfe tfeVar = (tfe) this.c;
                if (tfeVar != null) {
                    return tfeVar;
                }
                gge ggeVar = (gge) this;
                tfe tfeVar2 = new tfe(ggeVar, new zfe(0, ggeVar.h, ggeVar.f));
                this.c = tfeVar2;
                return tfeVar2;
            case 5:
                pqf pqfVar = (pqf) this.c;
                if (pqfVar != null) {
                    return pqfVar;
                }
                frf frfVar = (frf) this;
                pqf pqfVar2 = new pqf(frfVar, new yqf(0, frfVar.e));
                this.c = pqfVar2;
                return pqfVar2;
            default:
                yed yedVar = (yed) this.c;
                if (yedVar != null) {
                    return yedVar;
                }
                kfd kfdVar = (kfd) this;
                yed yedVar2 = new yed(kfdVar, new afd(0, kfdVar.e));
                this.c = yedVar2;
                return yedVar2;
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
                int i = ((did) this).h;
                if (i < 0) {
                    wd6.i(jl9.j(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((thd) entrySet()).iterator();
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
                Iterator it2 = ((ind) entrySet()).iterator();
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
                Iterator it3 = ((xod) entrySet()).iterator();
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
                int i2 = ((wrd) this).h;
                if (i2 < 0) {
                    wd6.i(jl9.j(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((hrd) entrySet()).iterator();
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
                int i3 = ((gge) this).h;
                if (i3 < 0) {
                    wd6.i(jl9.j(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((bfe) entrySet()).iterator();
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
                Iterator it6 = ((aqf) entrySet()).iterator();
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
                Iterator it7 = ((ked) entrySet()).iterator();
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
                aid aidVar = (aid) this.d;
                if (aidVar != null) {
                    return aidVar;
                }
                did didVar = (did) this;
                aid aidVar2 = new aid(1, didVar.h, didVar.f);
                this.d = aidVar2;
                return aidVar2;
            case 1:
                pnd pndVar = (pnd) this.d;
                if (pndVar != null) {
                    return pndVar;
                }
                pnd pndVar2 = new pnd(1, ((snd) this).e);
                this.d = pndVar2;
                return pndVar2;
            case 2:
                gpd gpdVar = (gpd) this.d;
                if (gpdVar != null) {
                    return gpdVar;
                }
                gpd gpdVar2 = new gpd(1, ((mpd) this).e);
                this.d = gpdVar2;
                return gpdVar2;
            case 3:
                qrd qrdVar = (qrd) this.d;
                if (qrdVar != null) {
                    return qrdVar;
                }
                wrd wrdVar = (wrd) this;
                qrd qrdVar2 = new qrd(1, wrdVar.h, wrdVar.f);
                this.d = qrdVar2;
                return qrdVar2;
            case 4:
                zfe zfeVar = (zfe) this.d;
                if (zfeVar != null) {
                    return zfeVar;
                }
                gge ggeVar = (gge) this;
                zfe zfeVar2 = new zfe(1, ggeVar.h, ggeVar.f);
                this.d = zfeVar2;
                return zfeVar2;
            case 5:
                yqf yqfVar = (yqf) this.d;
                if (yqfVar != null) {
                    return yqfVar;
                }
                yqf yqfVar2 = new yqf(1, ((frf) this).e);
                this.d = yqfVar2;
                return yqfVar2;
            default:
                afd afdVar = (afd) this.d;
                if (afdVar != null) {
                    return afdVar;
                }
                afd afdVar2 = new afd(1, ((kfd) this).e);
                this.d = afdVar2;
                return afdVar2;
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
