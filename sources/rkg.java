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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class rkg implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ rkg(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: rkg.b(java.util.Set):void");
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
                fmg fmgVar = (fmg) this.d;
                if (fmgVar == null) {
                    img imgVar = (img) this;
                    fmg fmgVar2 = new fmg(1, imgVar.h, imgVar.f);
                    this.d = fmgVar2;
                    fmgVar = fmgVar2;
                }
                return fmgVar.contains(obj);
            case 1:
                rrg rrgVar = (rrg) this.d;
                if (rrgVar == null) {
                    rrg rrgVar2 = new rrg(1, ((urg) this).e);
                    this.d = rrgVar2;
                    rrgVar = rrgVar2;
                }
                return rrgVar.contains(obj);
            case 2:
                itg itgVar = (itg) this.d;
                if (itgVar == null) {
                    itg itgVar2 = new itg(1, ((otg) this).e);
                    this.d = itgVar2;
                    itgVar = itgVar2;
                }
                return itgVar.contains(obj);
            case 3:
                svg svgVar = (svg) this.d;
                if (svgVar == null) {
                    yvg yvgVar = (yvg) this;
                    svg svgVar2 = new svg(1, yvgVar.h, yvgVar.f);
                    this.d = svgVar2;
                    svgVar = svgVar2;
                }
                return svgVar.contains(obj);
            case 4:
                xjh xjhVar = (xjh) this.d;
                if (xjhVar == null) {
                    dkh dkhVar = (dkh) this;
                    xjh xjhVar2 = new xjh(1, dkhVar.h, dkhVar.f);
                    this.d = xjhVar2;
                    xjhVar = xjhVar2;
                }
                return xjhVar.contains(obj);
            case 5:
                rui ruiVar = (rui) this.d;
                if (ruiVar == null) {
                    rui ruiVar2 = new rui(1, ((yui) this).e);
                    this.d = ruiVar2;
                    ruiVar = ruiVar2;
                }
                return ruiVar.contains(obj);
            default:
                hjg hjgVar = (hjg) this.d;
                if (hjgVar == null) {
                    hjg hjgVar2 = new hjg(1, ((qjg) this).e);
                    this.d = hjgVar2;
                    hjgVar = hjgVar2;
                }
                return hjgVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                ylg ylgVar = (ylg) this.b;
                if (ylgVar != null) {
                    return ylgVar;
                }
                img imgVar = (img) this;
                ylg ylgVar2 = new ylg(imgVar, imgVar.f, imgVar.h);
                this.b = ylgVar2;
                return ylgVar2;
            case 1:
                krg krgVar = (krg) this.b;
                if (krgVar != null) {
                    return krgVar;
                }
                urg urgVar = (urg) this;
                krg krgVar2 = new krg(urgVar, urgVar.e);
                this.b = krgVar2;
                return krgVar2;
            case 2:
                zsg zsgVar = (zsg) this.b;
                if (zsgVar != null) {
                    return zsgVar;
                }
                otg otgVar = (otg) this;
                zsg zsgVar2 = new zsg(otgVar, otgVar.e);
                this.b = zsgVar2;
                return zsgVar2;
            case 3:
                jvg jvgVar = (jvg) this.b;
                if (jvgVar != null) {
                    return jvgVar;
                }
                yvg yvgVar = (yvg) this;
                jvg jvgVar2 = new jvg(yvgVar, yvgVar.f, yvgVar.h);
                this.b = jvgVar2;
                return jvgVar2;
            case 4:
                zih zihVar = (zih) this.b;
                if (zihVar != null) {
                    return zihVar;
                }
                dkh dkhVar = (dkh) this;
                zih zihVar2 = new zih(dkhVar, dkhVar.f, dkhVar.h);
                this.b = zihVar2;
                return zihVar2;
            case 5:
                tti ttiVar = (tti) this.b;
                if (ttiVar != null) {
                    return ttiVar;
                }
                yui yuiVar = (yui) this;
                tti ttiVar2 = new tti(yuiVar, yuiVar.e);
                this.b = ttiVar2;
                return ttiVar2;
            default:
                rig rigVar = (rig) this.b;
                if (rigVar != null) {
                    return rigVar;
                }
                qjg qjgVar = (qjg) this;
                rig rigVar2 = new rig(qjgVar, qjgVar.e);
                this.b = rigVar2;
                return rigVar2;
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
                ylg ylgVar = (ylg) this.b;
                if (ylgVar == null) {
                    img imgVar = (img) this;
                    ylg ylgVar2 = new ylg(imgVar, imgVar.f, imgVar.h);
                    this.b = ylgVar2;
                    ylgVar = ylgVar2;
                }
                Iterator it = ylgVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                krg krgVar = (krg) this.b;
                if (krgVar == null) {
                    urg urgVar = (urg) this;
                    krg krgVar2 = new krg(urgVar, urgVar.e);
                    this.b = krgVar2;
                    krgVar = krgVar2;
                }
                Iterator it2 = krgVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                zsg zsgVar = (zsg) this.b;
                if (zsgVar == null) {
                    otg otgVar = (otg) this;
                    zsg zsgVar2 = new zsg(otgVar, otgVar.e);
                    this.b = zsgVar2;
                    zsgVar = zsgVar2;
                }
                Iterator it3 = zsgVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                jvg jvgVar = (jvg) this.b;
                if (jvgVar == null) {
                    yvg yvgVar = (yvg) this;
                    jvg jvgVar2 = new jvg(yvgVar, yvgVar.f, yvgVar.h);
                    this.b = jvgVar2;
                    jvgVar = jvgVar2;
                }
                Iterator it4 = jvgVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                zih zihVar = (zih) this.b;
                if (zihVar == null) {
                    dkh dkhVar = (dkh) this;
                    zih zihVar2 = new zih(dkhVar, dkhVar.f, dkhVar.h);
                    this.b = zihVar2;
                    zihVar = zihVar2;
                }
                Iterator it5 = zihVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                tti ttiVar = (tti) this.b;
                if (ttiVar == null) {
                    yui yuiVar = (yui) this;
                    tti ttiVar2 = new tti(yuiVar, yuiVar.e);
                    this.b = ttiVar2;
                    ttiVar = ttiVar2;
                }
                Iterator it6 = ttiVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                rig rigVar = (rig) this.b;
                if (rigVar == null) {
                    qjg qjgVar = (qjg) this;
                    rig rigVar2 = new rig(qjgVar, qjgVar.e);
                    this.b = rigVar2;
                    rigVar = rigVar2;
                }
                Iterator it7 = rigVar.iterator();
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
                if (((img) this).size() == 0) {
                }
                break;
            case 3:
                if (((yvg) this).size() == 0) {
                }
                break;
            case 4:
                if (((dkh) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                bmg bmgVar = (bmg) this.c;
                if (bmgVar != null) {
                    return bmgVar;
                }
                img imgVar = (img) this;
                bmg bmgVar2 = new bmg(imgVar, new fmg(0, imgVar.h, imgVar.f));
                this.c = bmgVar2;
                return bmgVar2;
            case 1:
                org orgVar = (org) this.c;
                if (orgVar != null) {
                    return orgVar;
                }
                urg urgVar = (urg) this;
                org orgVar2 = new org(urgVar, new rrg(0, urgVar.e));
                this.c = orgVar2;
                return orgVar2;
            case 2:
                etg etgVar = (etg) this.c;
                if (etgVar != null) {
                    return etgVar;
                }
                otg otgVar = (otg) this;
                etg etgVar2 = new etg(otgVar, new itg(0, otgVar.e));
                this.c = etgVar2;
                return etgVar2;
            case 3:
                pvg pvgVar = (pvg) this.c;
                if (pvgVar != null) {
                    return pvgVar;
                }
                yvg yvgVar = (yvg) this;
                pvg pvgVar2 = new pvg(yvgVar, new svg(0, yvgVar.h, yvgVar.f));
                this.c = pvgVar2;
                return pvgVar2;
            case 4:
                rjh rjhVar = (rjh) this.c;
                if (rjhVar != null) {
                    return rjhVar;
                }
                dkh dkhVar = (dkh) this;
                rjh rjhVar2 = new rjh(dkhVar, new xjh(0, dkhVar.h, dkhVar.f));
                this.c = rjhVar2;
                return rjhVar2;
            case 5:
                iui iuiVar = (iui) this.c;
                if (iuiVar != null) {
                    return iuiVar;
                }
                yui yuiVar = (yui) this;
                iui iuiVar2 = new iui(yuiVar, new rui(0, yuiVar.e));
                this.c = iuiVar2;
                return iuiVar2;
            default:
                fjg fjgVar = (fjg) this.c;
                if (fjgVar != null) {
                    return fjgVar;
                }
                qjg qjgVar = (qjg) this;
                fjg fjgVar2 = new fjg(qjgVar, new hjg(0, qjgVar.e));
                this.c = fjgVar2;
                return fjgVar2;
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
                int i = ((img) this).h;
                if (i < 0) {
                    ld6.l(dja.j(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((ylg) entrySet()).iterator();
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
                Iterator it2 = ((krg) entrySet()).iterator();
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
                Iterator it3 = ((zsg) entrySet()).iterator();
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
                int i2 = ((yvg) this).h;
                if (i2 < 0) {
                    ld6.l(dja.j(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((jvg) entrySet()).iterator();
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
                int i3 = ((dkh) this).h;
                if (i3 < 0) {
                    ld6.l(dja.j(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((zih) entrySet()).iterator();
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
                Iterator it6 = ((tti) entrySet()).iterator();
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
                Iterator it7 = ((rig) entrySet()).iterator();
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
                fmg fmgVar = (fmg) this.d;
                if (fmgVar != null) {
                    return fmgVar;
                }
                img imgVar = (img) this;
                fmg fmgVar2 = new fmg(1, imgVar.h, imgVar.f);
                this.d = fmgVar2;
                return fmgVar2;
            case 1:
                rrg rrgVar = (rrg) this.d;
                if (rrgVar != null) {
                    return rrgVar;
                }
                rrg rrgVar2 = new rrg(1, ((urg) this).e);
                this.d = rrgVar2;
                return rrgVar2;
            case 2:
                itg itgVar = (itg) this.d;
                if (itgVar != null) {
                    return itgVar;
                }
                itg itgVar2 = new itg(1, ((otg) this).e);
                this.d = itgVar2;
                return itgVar2;
            case 3:
                svg svgVar = (svg) this.d;
                if (svgVar != null) {
                    return svgVar;
                }
                yvg yvgVar = (yvg) this;
                svg svgVar2 = new svg(1, yvgVar.h, yvgVar.f);
                this.d = svgVar2;
                return svgVar2;
            case 4:
                xjh xjhVar = (xjh) this.d;
                if (xjhVar != null) {
                    return xjhVar;
                }
                dkh dkhVar = (dkh) this;
                xjh xjhVar2 = new xjh(1, dkhVar.h, dkhVar.f);
                this.d = xjhVar2;
                return xjhVar2;
            case 5:
                rui ruiVar = (rui) this.d;
                if (ruiVar != null) {
                    return ruiVar;
                }
                rui ruiVar2 = new rui(1, ((yui) this).e);
                this.d = ruiVar2;
                return ruiVar2;
            default:
                hjg hjgVar = (hjg) this.d;
                if (hjgVar != null) {
                    return hjgVar;
                }
                hjg hjgVar2 = new hjg(1, ((qjg) this).e);
                this.d = hjgVar2;
                return hjgVar2;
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
