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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class idg implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ idg(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: idg.b(java.util.Set):void");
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
                ueg uegVar = (ueg) this.d;
                if (uegVar == null) {
                    xeg xegVar = (xeg) this;
                    ueg uegVar2 = new ueg(1, xegVar.h, xegVar.f);
                    this.d = uegVar2;
                    uegVar = uegVar2;
                }
                return uegVar.contains(obj);
            case 1:
                ikg ikgVar = (ikg) this.d;
                if (ikgVar == null) {
                    ikg ikgVar2 = new ikg(1, ((lkg) this).e);
                    this.d = ikgVar2;
                    ikgVar = ikgVar2;
                }
                return ikgVar.contains(obj);
            case 2:
                amg amgVar = (amg) this.d;
                if (amgVar == null) {
                    amg amgVar2 = new amg(1, ((gmg) this).e);
                    this.d = amgVar2;
                    amgVar = amgVar2;
                }
                return amgVar.contains(obj);
            case 3:
                kog kogVar = (kog) this.d;
                if (kogVar == null) {
                    qog qogVar = (qog) this;
                    kog kogVar2 = new kog(1, qogVar.h, qogVar.f);
                    this.d = kogVar2;
                    kogVar = kogVar2;
                }
                return kogVar.contains(obj);
            case 4:
                qch qchVar = (qch) this.d;
                if (qchVar == null) {
                    wch wchVar = (wch) this;
                    qch qchVar2 = new qch(1, wchVar.h, wchVar.f);
                    this.d = qchVar2;
                    qchVar = qchVar2;
                }
                return qchVar.contains(obj);
            case 5:
                nni nniVar = (nni) this.d;
                if (nniVar == null) {
                    nni nniVar2 = new nni(1, ((uni) this).e);
                    this.d = nniVar2;
                    nniVar = nniVar2;
                }
                return nniVar.contains(obj);
            default:
                ybg ybgVar = (ybg) this.d;
                if (ybgVar == null) {
                    ybg ybgVar2 = new ybg(1, ((hcg) this).e);
                    this.d = ybgVar2;
                    ybgVar = ybgVar2;
                }
                return ybgVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                oeg oegVar = (oeg) this.b;
                if (oegVar != null) {
                    return oegVar;
                }
                xeg xegVar = (xeg) this;
                oeg oegVar2 = new oeg(xegVar, xegVar.f, xegVar.h);
                this.b = oegVar2;
                return oegVar2;
            case 1:
                bkg bkgVar = (bkg) this.b;
                if (bkgVar != null) {
                    return bkgVar;
                }
                lkg lkgVar = (lkg) this;
                bkg bkgVar2 = new bkg(lkgVar, lkgVar.e);
                this.b = bkgVar2;
                return bkgVar2;
            case 2:
                rlg rlgVar = (rlg) this.b;
                if (rlgVar != null) {
                    return rlgVar;
                }
                gmg gmgVar = (gmg) this;
                rlg rlgVar2 = new rlg(gmgVar, gmgVar.e);
                this.b = rlgVar2;
                return rlgVar2;
            case 3:
                bog bogVar = (bog) this.b;
                if (bogVar != null) {
                    return bogVar;
                }
                qog qogVar = (qog) this;
                bog bogVar2 = new bog(qogVar, qogVar.f, qogVar.h);
                this.b = bogVar2;
                return bogVar2;
            case 4:
                sbh sbhVar = (sbh) this.b;
                if (sbhVar != null) {
                    return sbhVar;
                }
                wch wchVar = (wch) this;
                sbh sbhVar2 = new sbh(wchVar, wchVar.f, wchVar.h);
                this.b = sbhVar2;
                return sbhVar2;
            case 5:
                pmi pmiVar = (pmi) this.b;
                if (pmiVar != null) {
                    return pmiVar;
                }
                uni uniVar = (uni) this;
                pmi pmiVar2 = new pmi(uniVar, uniVar.e);
                this.b = pmiVar2;
                return pmiVar2;
            default:
                hbg hbgVar = (hbg) this.b;
                if (hbgVar != null) {
                    return hbgVar;
                }
                hcg hcgVar = (hcg) this;
                hbg hbgVar2 = new hbg(hcgVar, hcgVar.e);
                this.b = hbgVar2;
                return hbgVar2;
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
                oeg oegVar = (oeg) this.b;
                if (oegVar == null) {
                    xeg xegVar = (xeg) this;
                    oeg oegVar2 = new oeg(xegVar, xegVar.f, xegVar.h);
                    this.b = oegVar2;
                    oegVar = oegVar2;
                }
                Iterator it = oegVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                bkg bkgVar = (bkg) this.b;
                if (bkgVar == null) {
                    lkg lkgVar = (lkg) this;
                    bkg bkgVar2 = new bkg(lkgVar, lkgVar.e);
                    this.b = bkgVar2;
                    bkgVar = bkgVar2;
                }
                Iterator it2 = bkgVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                rlg rlgVar = (rlg) this.b;
                if (rlgVar == null) {
                    gmg gmgVar = (gmg) this;
                    rlg rlgVar2 = new rlg(gmgVar, gmgVar.e);
                    this.b = rlgVar2;
                    rlgVar = rlgVar2;
                }
                Iterator it3 = rlgVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                bog bogVar = (bog) this.b;
                if (bogVar == null) {
                    qog qogVar = (qog) this;
                    bog bogVar2 = new bog(qogVar, qogVar.f, qogVar.h);
                    this.b = bogVar2;
                    bogVar = bogVar2;
                }
                Iterator it4 = bogVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                sbh sbhVar = (sbh) this.b;
                if (sbhVar == null) {
                    wch wchVar = (wch) this;
                    sbh sbhVar2 = new sbh(wchVar, wchVar.f, wchVar.h);
                    this.b = sbhVar2;
                    sbhVar = sbhVar2;
                }
                Iterator it5 = sbhVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                pmi pmiVar = (pmi) this.b;
                if (pmiVar == null) {
                    uni uniVar = (uni) this;
                    pmi pmiVar2 = new pmi(uniVar, uniVar.e);
                    this.b = pmiVar2;
                    pmiVar = pmiVar2;
                }
                Iterator it6 = pmiVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                hbg hbgVar = (hbg) this.b;
                if (hbgVar == null) {
                    hcg hcgVar = (hcg) this;
                    hbg hbgVar2 = new hbg(hcgVar, hcgVar.e);
                    this.b = hbgVar2;
                    hbgVar = hbgVar2;
                }
                Iterator it7 = hbgVar.iterator();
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
                if (((xeg) this).size() == 0) {
                }
                break;
            case 3:
                if (((qog) this).size() == 0) {
                }
                break;
            case 4:
                if (((wch) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                qeg qegVar = (qeg) this.c;
                if (qegVar != null) {
                    return qegVar;
                }
                xeg xegVar = (xeg) this;
                qeg qegVar2 = new qeg(xegVar, new ueg(0, xegVar.h, xegVar.f));
                this.c = qegVar2;
                return qegVar2;
            case 1:
                fkg fkgVar = (fkg) this.c;
                if (fkgVar != null) {
                    return fkgVar;
                }
                lkg lkgVar = (lkg) this;
                fkg fkgVar2 = new fkg(lkgVar, new ikg(0, lkgVar.e));
                this.c = fkgVar2;
                return fkgVar2;
            case 2:
                wlg wlgVar = (wlg) this.c;
                if (wlgVar != null) {
                    return wlgVar;
                }
                gmg gmgVar = (gmg) this;
                wlg wlgVar2 = new wlg(gmgVar, new amg(0, gmgVar.e));
                this.c = wlgVar2;
                return wlgVar2;
            case 3:
                hog hogVar = (hog) this.c;
                if (hogVar != null) {
                    return hogVar;
                }
                qog qogVar = (qog) this;
                hog hogVar2 = new hog(qogVar, new kog(0, qogVar.h, qogVar.f));
                this.c = hogVar2;
                return hogVar2;
            case 4:
                kch kchVar = (kch) this.c;
                if (kchVar != null) {
                    return kchVar;
                }
                wch wchVar = (wch) this;
                kch kchVar2 = new kch(wchVar, new qch(0, wchVar.h, wchVar.f));
                this.c = kchVar2;
                return kchVar2;
            case 5:
                eni eniVar = (eni) this.c;
                if (eniVar != null) {
                    return eniVar;
                }
                uni uniVar = (uni) this;
                eni eniVar2 = new eni(uniVar, new nni(0, uniVar.e));
                this.c = eniVar2;
                return eniVar2;
            default:
                wbg wbgVar = (wbg) this.c;
                if (wbgVar != null) {
                    return wbgVar;
                }
                hcg hcgVar = (hcg) this;
                wbg wbgVar2 = new wbg(hcgVar, new ybg(0, hcgVar.e));
                this.c = wbgVar2;
                return wbgVar2;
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
                int i = ((xeg) this).h;
                if (i < 0) {
                    ej6.j(mob.j(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((oeg) entrySet()).iterator();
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
                Iterator it2 = ((bkg) entrySet()).iterator();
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
                Iterator it3 = ((rlg) entrySet()).iterator();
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
                int i2 = ((qog) this).h;
                if (i2 < 0) {
                    ej6.j(mob.j(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((bog) entrySet()).iterator();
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
                int i3 = ((wch) this).h;
                if (i3 < 0) {
                    ej6.j(mob.j(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((sbh) entrySet()).iterator();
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
                Iterator it6 = ((pmi) entrySet()).iterator();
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
                Iterator it7 = ((hbg) entrySet()).iterator();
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
                ueg uegVar = (ueg) this.d;
                if (uegVar != null) {
                    return uegVar;
                }
                xeg xegVar = (xeg) this;
                ueg uegVar2 = new ueg(1, xegVar.h, xegVar.f);
                this.d = uegVar2;
                return uegVar2;
            case 1:
                ikg ikgVar = (ikg) this.d;
                if (ikgVar != null) {
                    return ikgVar;
                }
                ikg ikgVar2 = new ikg(1, ((lkg) this).e);
                this.d = ikgVar2;
                return ikgVar2;
            case 2:
                amg amgVar = (amg) this.d;
                if (amgVar != null) {
                    return amgVar;
                }
                amg amgVar2 = new amg(1, ((gmg) this).e);
                this.d = amgVar2;
                return amgVar2;
            case 3:
                kog kogVar = (kog) this.d;
                if (kogVar != null) {
                    return kogVar;
                }
                qog qogVar = (qog) this;
                kog kogVar2 = new kog(1, qogVar.h, qogVar.f);
                this.d = kogVar2;
                return kogVar2;
            case 4:
                qch qchVar = (qch) this.d;
                if (qchVar != null) {
                    return qchVar;
                }
                wch wchVar = (wch) this;
                qch qchVar2 = new qch(1, wchVar.h, wchVar.f);
                this.d = qchVar2;
                return qchVar2;
            case 5:
                nni nniVar = (nni) this.d;
                if (nniVar != null) {
                    return nniVar;
                }
                nni nniVar2 = new nni(1, ((uni) this).e);
                this.d = nniVar2;
                return nniVar2;
            default:
                ybg ybgVar = (ybg) this.d;
                if (ybgVar != null) {
                    return ybgVar;
                }
                ybg ybgVar2 = new ybg(1, ((hcg) this).e);
                this.d = ybgVar2;
                return ybgVar2;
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
