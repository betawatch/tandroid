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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class dld implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ dld(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: dld.b(java.util.Set):void");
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
                qmd qmdVar = (qmd) this.d;
                if (qmdVar == null) {
                    tmd tmdVar = (tmd) this;
                    qmd qmdVar2 = new qmd(1, tmdVar.h, tmdVar.f);
                    this.d = qmdVar2;
                    qmdVar = qmdVar2;
                }
                return qmdVar.contains(obj);
            case 1:
                gsd gsdVar = (gsd) this.d;
                if (gsdVar == null) {
                    gsd gsdVar2 = new gsd(1, ((jsd) this).e);
                    this.d = gsdVar2;
                    gsdVar = gsdVar2;
                }
                return gsdVar.contains(obj);
            case 2:
                wtd wtdVar = (wtd) this.d;
                if (wtdVar == null) {
                    wtd wtdVar2 = new wtd(1, ((cud) this).e);
                    this.d = wtdVar2;
                    wtdVar = wtdVar2;
                }
                return wtdVar.contains(obj);
            case 3:
                hwd hwdVar = (hwd) this.d;
                if (hwdVar == null) {
                    nwd nwdVar = (nwd) this;
                    hwd hwdVar2 = new hwd(1, nwdVar.h, nwdVar.f);
                    this.d = hwdVar2;
                    hwdVar = hwdVar2;
                }
                return hwdVar.contains(obj);
            case 4:
                pke pkeVar = (pke) this.d;
                if (pkeVar == null) {
                    vke vkeVar = (vke) this;
                    pke pkeVar2 = new pke(1, vkeVar.h, vkeVar.f);
                    this.d = pkeVar2;
                    pkeVar = pkeVar2;
                }
                return pkeVar.contains(obj);
            case 5:
                pvf pvfVar = (pvf) this.d;
                if (pvfVar == null) {
                    pvf pvfVar2 = new pvf(1, ((wvf) this).e);
                    this.d = pvfVar2;
                    pvfVar = pvfVar2;
                }
                return pvfVar.contains(obj);
            default:
                qjd qjdVar = (qjd) this.d;
                if (qjdVar == null) {
                    qjd qjdVar2 = new qjd(1, ((akd) this).e);
                    this.d = qjdVar2;
                    qjdVar = qjdVar2;
                }
                return qjdVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                jmd jmdVar = (jmd) this.b;
                if (jmdVar != null) {
                    return jmdVar;
                }
                tmd tmdVar = (tmd) this;
                jmd jmdVar2 = new jmd(tmdVar, tmdVar.f, tmdVar.h);
                this.b = jmdVar2;
                return jmdVar2;
            case 1:
                zrd zrdVar = (zrd) this.b;
                if (zrdVar != null) {
                    return zrdVar;
                }
                jsd jsdVar = (jsd) this;
                zrd zrdVar2 = new zrd(jsdVar, jsdVar.e);
                this.b = zrdVar2;
                return zrdVar2;
            case 2:
                ntd ntdVar = (ntd) this.b;
                if (ntdVar != null) {
                    return ntdVar;
                }
                cud cudVar = (cud) this;
                ntd ntdVar2 = new ntd(cudVar, cudVar.e);
                this.b = ntdVar2;
                return ntdVar2;
            case 3:
                xvd xvdVar = (xvd) this.b;
                if (xvdVar != null) {
                    return xvdVar;
                }
                nwd nwdVar = (nwd) this;
                xvd xvdVar2 = new xvd(nwdVar, nwdVar.f, nwdVar.h);
                this.b = xvdVar2;
                return xvdVar2;
            case 4:
                qje qjeVar = (qje) this.b;
                if (qjeVar != null) {
                    return qjeVar;
                }
                vke vkeVar = (vke) this;
                qje qjeVar2 = new qje(vkeVar, vkeVar.f, vkeVar.h);
                this.b = qjeVar2;
                return qjeVar2;
            case 5:
                quf qufVar = (quf) this.b;
                if (qufVar != null) {
                    return qufVar;
                }
                wvf wvfVar = (wvf) this;
                quf qufVar2 = new quf(wvfVar, wvfVar.e);
                this.b = qufVar2;
                return qufVar2;
            default:
                ajd ajdVar = (ajd) this.b;
                if (ajdVar != null) {
                    return ajdVar;
                }
                akd akdVar = (akd) this;
                ajd ajdVar2 = new ajd(akdVar, akdVar.e);
                this.b = ajdVar2;
                return ajdVar2;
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
                jmd jmdVar = (jmd) this.b;
                if (jmdVar == null) {
                    tmd tmdVar = (tmd) this;
                    jmd jmdVar2 = new jmd(tmdVar, tmdVar.f, tmdVar.h);
                    this.b = jmdVar2;
                    jmdVar = jmdVar2;
                }
                Iterator it = jmdVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                zrd zrdVar = (zrd) this.b;
                if (zrdVar == null) {
                    jsd jsdVar = (jsd) this;
                    zrd zrdVar2 = new zrd(jsdVar, jsdVar.e);
                    this.b = zrdVar2;
                    zrdVar = zrdVar2;
                }
                Iterator it2 = zrdVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                ntd ntdVar = (ntd) this.b;
                if (ntdVar == null) {
                    cud cudVar = (cud) this;
                    ntd ntdVar2 = new ntd(cudVar, cudVar.e);
                    this.b = ntdVar2;
                    ntdVar = ntdVar2;
                }
                Iterator it3 = ntdVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                xvd xvdVar = (xvd) this.b;
                if (xvdVar == null) {
                    nwd nwdVar = (nwd) this;
                    xvd xvdVar2 = new xvd(nwdVar, nwdVar.f, nwdVar.h);
                    this.b = xvdVar2;
                    xvdVar = xvdVar2;
                }
                Iterator it4 = xvdVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                qje qjeVar = (qje) this.b;
                if (qjeVar == null) {
                    vke vkeVar = (vke) this;
                    qje qjeVar2 = new qje(vkeVar, vkeVar.f, vkeVar.h);
                    this.b = qjeVar2;
                    qjeVar = qjeVar2;
                }
                Iterator it5 = qjeVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                quf qufVar = (quf) this.b;
                if (qufVar == null) {
                    wvf wvfVar = (wvf) this;
                    quf qufVar2 = new quf(wvfVar, wvfVar.e);
                    this.b = qufVar2;
                    qufVar = qufVar2;
                }
                Iterator it6 = qufVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                ajd ajdVar = (ajd) this.b;
                if (ajdVar == null) {
                    akd akdVar = (akd) this;
                    ajd ajdVar2 = new ajd(akdVar, akdVar.e);
                    this.b = ajdVar2;
                    ajdVar = ajdVar2;
                }
                Iterator it7 = ajdVar.iterator();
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
                if (((tmd) this).size() == 0) {
                }
                break;
            case 3:
                if (((nwd) this).size() == 0) {
                }
                break;
            case 4:
                if (((vke) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                lmd lmdVar = (lmd) this.c;
                if (lmdVar != null) {
                    return lmdVar;
                }
                tmd tmdVar = (tmd) this;
                lmd lmdVar2 = new lmd(tmdVar, new qmd(0, tmdVar.h, tmdVar.f));
                this.c = lmdVar2;
                return lmdVar2;
            case 1:
                dsd dsdVar = (dsd) this.c;
                if (dsdVar != null) {
                    return dsdVar;
                }
                jsd jsdVar = (jsd) this;
                dsd dsdVar2 = new dsd(jsdVar, new gsd(0, jsdVar.e));
                this.c = dsdVar2;
                return dsdVar2;
            case 2:
                std stdVar = (std) this.c;
                if (stdVar != null) {
                    return stdVar;
                }
                cud cudVar = (cud) this;
                std stdVar2 = new std(cudVar, new wtd(0, cudVar.e));
                this.c = stdVar2;
                return stdVar2;
            case 3:
                ewd ewdVar = (ewd) this.c;
                if (ewdVar != null) {
                    return ewdVar;
                }
                nwd nwdVar = (nwd) this;
                ewd ewdVar2 = new ewd(nwdVar, new hwd(0, nwdVar.h, nwdVar.f));
                this.c = ewdVar2;
                return ewdVar2;
            case 4:
                jke jkeVar = (jke) this.c;
                if (jkeVar != null) {
                    return jkeVar;
                }
                vke vkeVar = (vke) this;
                jke jkeVar2 = new jke(vkeVar, new pke(0, vkeVar.h, vkeVar.f));
                this.c = jkeVar2;
                return jkeVar2;
            case 5:
                gvf gvfVar = (gvf) this.c;
                if (gvfVar != null) {
                    return gvfVar;
                }
                wvf wvfVar = (wvf) this;
                gvf gvfVar2 = new gvf(wvfVar, new pvf(0, wvfVar.e));
                this.c = gvfVar2;
                return gvfVar2;
            default:
                ojd ojdVar = (ojd) this.c;
                if (ojdVar != null) {
                    return ojdVar;
                }
                akd akdVar = (akd) this;
                ojd ojdVar2 = new ojd(akdVar, new qjd(0, akdVar.e));
                this.c = ojdVar2;
                return ojdVar2;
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
                int i = ((tmd) this).h;
                if (i < 0) {
                    jh6.j(op9.k(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((jmd) entrySet()).iterator();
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
                Iterator it2 = ((zrd) entrySet()).iterator();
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
                Iterator it3 = ((ntd) entrySet()).iterator();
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
                int i2 = ((nwd) this).h;
                if (i2 < 0) {
                    jh6.j(op9.k(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((xvd) entrySet()).iterator();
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
                int i3 = ((vke) this).h;
                if (i3 < 0) {
                    jh6.j(op9.k(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((qje) entrySet()).iterator();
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
                Iterator it6 = ((quf) entrySet()).iterator();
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
                Iterator it7 = ((ajd) entrySet()).iterator();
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
                qmd qmdVar = (qmd) this.d;
                if (qmdVar != null) {
                    return qmdVar;
                }
                tmd tmdVar = (tmd) this;
                qmd qmdVar2 = new qmd(1, tmdVar.h, tmdVar.f);
                this.d = qmdVar2;
                return qmdVar2;
            case 1:
                gsd gsdVar = (gsd) this.d;
                if (gsdVar != null) {
                    return gsdVar;
                }
                gsd gsdVar2 = new gsd(1, ((jsd) this).e);
                this.d = gsdVar2;
                return gsdVar2;
            case 2:
                wtd wtdVar = (wtd) this.d;
                if (wtdVar != null) {
                    return wtdVar;
                }
                wtd wtdVar2 = new wtd(1, ((cud) this).e);
                this.d = wtdVar2;
                return wtdVar2;
            case 3:
                hwd hwdVar = (hwd) this.d;
                if (hwdVar != null) {
                    return hwdVar;
                }
                nwd nwdVar = (nwd) this;
                hwd hwdVar2 = new hwd(1, nwdVar.h, nwdVar.f);
                this.d = hwdVar2;
                return hwdVar2;
            case 4:
                pke pkeVar = (pke) this.d;
                if (pkeVar != null) {
                    return pkeVar;
                }
                vke vkeVar = (vke) this;
                pke pkeVar2 = new pke(1, vkeVar.h, vkeVar.f);
                this.d = pkeVar2;
                return pkeVar2;
            case 5:
                pvf pvfVar = (pvf) this.d;
                if (pvfVar != null) {
                    return pvfVar;
                }
                pvf pvfVar2 = new pvf(1, ((wvf) this).e);
                this.d = pvfVar2;
                return pvfVar2;
            default:
                qjd qjdVar = (qjd) this.d;
                if (qjdVar != null) {
                    return qjdVar;
                }
                qjd qjdVar2 = new qjd(1, ((akd) this).e);
                this.d = qjdVar2;
                return qjdVar2;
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
