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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class mxd implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ mxd(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: mxd.b(java.util.Set):void");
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
                yyd yydVar = (yyd) this.d;
                if (yydVar == null) {
                    bzd bzdVar = (bzd) this;
                    yyd yydVar2 = new yyd(1, bzdVar.h, bzdVar.f);
                    this.d = yydVar2;
                    yydVar = yydVar2;
                }
                return yydVar.contains(obj);
            case 1:
                l4e l4eVar = (l4e) this.d;
                if (l4eVar == null) {
                    l4e l4eVar2 = new l4e(1, ((o4e) this).e);
                    this.d = l4eVar2;
                    l4eVar = l4eVar2;
                }
                return l4eVar.contains(obj);
            case 2:
                c6e c6eVar = (c6e) this.d;
                if (c6eVar == null) {
                    c6e c6eVar2 = new c6e(1, ((i6e) this).e);
                    this.d = c6eVar2;
                    c6eVar = c6eVar2;
                }
                return c6eVar.contains(obj);
            case 3:
                m8e m8eVar = (m8e) this.d;
                if (m8eVar == null) {
                    s8e s8eVar = (s8e) this;
                    m8e m8eVar2 = new m8e(1, s8eVar.h, s8eVar.f);
                    this.d = m8eVar2;
                    m8eVar = m8eVar2;
                }
                return m8eVar.contains(obj);
            case 4:
                uwe uweVar = (uwe) this.d;
                if (uweVar == null) {
                    axe axeVar = (axe) this;
                    uwe uweVar2 = new uwe(1, axeVar.h, axeVar.f);
                    this.d = uweVar2;
                    uweVar = uweVar2;
                }
                return uweVar.contains(obj);
            case 5:
                t7g t7gVar = (t7g) this.d;
                if (t7gVar == null) {
                    t7g t7gVar2 = new t7g(1, ((a8g) this).e);
                    this.d = t7gVar2;
                    t7gVar = t7gVar2;
                }
                return t7gVar.contains(obj);
            default:
                cwd cwdVar = (cwd) this.d;
                if (cwdVar == null) {
                    cwd cwdVar2 = new cwd(1, ((lwd) this).e);
                    this.d = cwdVar2;
                    cwdVar = cwdVar2;
                }
                return cwdVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                syd sydVar = (syd) this.b;
                if (sydVar != null) {
                    return sydVar;
                }
                bzd bzdVar = (bzd) this;
                syd sydVar2 = new syd(bzdVar, bzdVar.f, bzdVar.h);
                this.b = sydVar2;
                return sydVar2;
            case 1:
                e4e e4eVar = (e4e) this.b;
                if (e4eVar != null) {
                    return e4eVar;
                }
                o4e o4eVar = (o4e) this;
                e4e e4eVar2 = new e4e(o4eVar, o4eVar.e);
                this.b = e4eVar2;
                return e4eVar2;
            case 2:
                t5e t5eVar = (t5e) this.b;
                if (t5eVar != null) {
                    return t5eVar;
                }
                i6e i6eVar = (i6e) this;
                t5e t5eVar2 = new t5e(i6eVar, i6eVar.e);
                this.b = t5eVar2;
                return t5eVar2;
            case 3:
                d8e d8eVar = (d8e) this.b;
                if (d8eVar != null) {
                    return d8eVar;
                }
                s8e s8eVar = (s8e) this;
                d8e d8eVar2 = new d8e(s8eVar, s8eVar.f, s8eVar.h);
                this.b = d8eVar2;
                return d8eVar2;
            case 4:
                wve wveVar = (wve) this.b;
                if (wveVar != null) {
                    return wveVar;
                }
                axe axeVar = (axe) this;
                wve wveVar2 = new wve(axeVar, axeVar.f, axeVar.h);
                this.b = wveVar2;
                return wveVar2;
            case 5:
                v6g v6gVar = (v6g) this.b;
                if (v6gVar != null) {
                    return v6gVar;
                }
                a8g a8gVar = (a8g) this;
                v6g v6gVar2 = new v6g(a8gVar, a8gVar.e);
                this.b = v6gVar2;
                return v6gVar2;
            default:
                mvd mvdVar = (mvd) this.b;
                if (mvdVar != null) {
                    return mvdVar;
                }
                lwd lwdVar = (lwd) this;
                mvd mvdVar2 = new mvd(lwdVar, lwdVar.e);
                this.b = mvdVar2;
                return mvdVar2;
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
                syd sydVar = (syd) this.b;
                if (sydVar == null) {
                    bzd bzdVar = (bzd) this;
                    syd sydVar2 = new syd(bzdVar, bzdVar.f, bzdVar.h);
                    this.b = sydVar2;
                    sydVar = sydVar2;
                }
                Iterator it = sydVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                e4e e4eVar = (e4e) this.b;
                if (e4eVar == null) {
                    o4e o4eVar = (o4e) this;
                    e4e e4eVar2 = new e4e(o4eVar, o4eVar.e);
                    this.b = e4eVar2;
                    e4eVar = e4eVar2;
                }
                Iterator it2 = e4eVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                t5e t5eVar = (t5e) this.b;
                if (t5eVar == null) {
                    i6e i6eVar = (i6e) this;
                    t5e t5eVar2 = new t5e(i6eVar, i6eVar.e);
                    this.b = t5eVar2;
                    t5eVar = t5eVar2;
                }
                Iterator it3 = t5eVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                d8e d8eVar = (d8e) this.b;
                if (d8eVar == null) {
                    s8e s8eVar = (s8e) this;
                    d8e d8eVar2 = new d8e(s8eVar, s8eVar.f, s8eVar.h);
                    this.b = d8eVar2;
                    d8eVar = d8eVar2;
                }
                Iterator it4 = d8eVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                wve wveVar = (wve) this.b;
                if (wveVar == null) {
                    axe axeVar = (axe) this;
                    wve wveVar2 = new wve(axeVar, axeVar.f, axeVar.h);
                    this.b = wveVar2;
                    wveVar = wveVar2;
                }
                Iterator it5 = wveVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                v6g v6gVar = (v6g) this.b;
                if (v6gVar == null) {
                    a8g a8gVar = (a8g) this;
                    v6g v6gVar2 = new v6g(a8gVar, a8gVar.e);
                    this.b = v6gVar2;
                    v6gVar = v6gVar2;
                }
                Iterator it6 = v6gVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                mvd mvdVar = (mvd) this.b;
                if (mvdVar == null) {
                    lwd lwdVar = (lwd) this;
                    mvd mvdVar2 = new mvd(lwdVar, lwdVar.e);
                    this.b = mvdVar2;
                    mvdVar = mvdVar2;
                }
                Iterator it7 = mvdVar.iterator();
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
                if (((bzd) this).size() == 0) {
                }
                break;
            case 3:
                if (((s8e) this).size() == 0) {
                }
                break;
            case 4:
                if (((axe) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                uyd uydVar = (uyd) this.c;
                if (uydVar != null) {
                    return uydVar;
                }
                bzd bzdVar = (bzd) this;
                uyd uydVar2 = new uyd(bzdVar, new yyd(0, bzdVar.h, bzdVar.f));
                this.c = uydVar2;
                return uydVar2;
            case 1:
                i4e i4eVar = (i4e) this.c;
                if (i4eVar != null) {
                    return i4eVar;
                }
                o4e o4eVar = (o4e) this;
                i4e i4eVar2 = new i4e(o4eVar, new l4e(0, o4eVar.e));
                this.c = i4eVar2;
                return i4eVar2;
            case 2:
                y5e y5eVar = (y5e) this.c;
                if (y5eVar != null) {
                    return y5eVar;
                }
                i6e i6eVar = (i6e) this;
                y5e y5eVar2 = new y5e(i6eVar, new c6e(0, i6eVar.e));
                this.c = y5eVar2;
                return y5eVar2;
            case 3:
                j8e j8eVar = (j8e) this.c;
                if (j8eVar != null) {
                    return j8eVar;
                }
                s8e s8eVar = (s8e) this;
                j8e j8eVar2 = new j8e(s8eVar, new m8e(0, s8eVar.h, s8eVar.f));
                this.c = j8eVar2;
                return j8eVar2;
            case 4:
                owe oweVar = (owe) this.c;
                if (oweVar != null) {
                    return oweVar;
                }
                axe axeVar = (axe) this;
                owe oweVar2 = new owe(axeVar, new uwe(0, axeVar.h, axeVar.f));
                this.c = oweVar2;
                return oweVar2;
            case 5:
                k7g k7gVar = (k7g) this.c;
                if (k7gVar != null) {
                    return k7gVar;
                }
                a8g a8gVar = (a8g) this;
                k7g k7gVar2 = new k7g(a8gVar, new t7g(0, a8gVar.e));
                this.c = k7gVar2;
                return k7gVar2;
            default:
                awd awdVar = (awd) this.c;
                if (awdVar != null) {
                    return awdVar;
                }
                lwd lwdVar = (lwd) this;
                awd awdVar2 = new awd(lwdVar, new cwd(0, lwdVar.e));
                this.c = awdVar2;
                return awdVar2;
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
                int i = ((bzd) this).h;
                if (i < 0) {
                    nn6.k(le9.l(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((syd) entrySet()).iterator();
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
                Iterator it2 = ((e4e) entrySet()).iterator();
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
                Iterator it3 = ((t5e) entrySet()).iterator();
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
                int i2 = ((s8e) this).h;
                if (i2 < 0) {
                    nn6.k(le9.l(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((d8e) entrySet()).iterator();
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
                int i3 = ((axe) this).h;
                if (i3 < 0) {
                    nn6.k(le9.l(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((wve) entrySet()).iterator();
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
                Iterator it6 = ((v6g) entrySet()).iterator();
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
                Iterator it7 = ((mvd) entrySet()).iterator();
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
                yyd yydVar = (yyd) this.d;
                if (yydVar != null) {
                    return yydVar;
                }
                bzd bzdVar = (bzd) this;
                yyd yydVar2 = new yyd(1, bzdVar.h, bzdVar.f);
                this.d = yydVar2;
                return yydVar2;
            case 1:
                l4e l4eVar = (l4e) this.d;
                if (l4eVar != null) {
                    return l4eVar;
                }
                l4e l4eVar2 = new l4e(1, ((o4e) this).e);
                this.d = l4eVar2;
                return l4eVar2;
            case 2:
                c6e c6eVar = (c6e) this.d;
                if (c6eVar != null) {
                    return c6eVar;
                }
                c6e c6eVar2 = new c6e(1, ((i6e) this).e);
                this.d = c6eVar2;
                return c6eVar2;
            case 3:
                m8e m8eVar = (m8e) this.d;
                if (m8eVar != null) {
                    return m8eVar;
                }
                s8e s8eVar = (s8e) this;
                m8e m8eVar2 = new m8e(1, s8eVar.h, s8eVar.f);
                this.d = m8eVar2;
                return m8eVar2;
            case 4:
                uwe uweVar = (uwe) this.d;
                if (uweVar != null) {
                    return uweVar;
                }
                axe axeVar = (axe) this;
                uwe uweVar2 = new uwe(1, axeVar.h, axeVar.f);
                this.d = uweVar2;
                return uweVar2;
            case 5:
                t7g t7gVar = (t7g) this.d;
                if (t7gVar != null) {
                    return t7gVar;
                }
                t7g t7gVar2 = new t7g(1, ((a8g) this).e);
                this.d = t7gVar2;
                return t7gVar2;
            default:
                cwd cwdVar = (cwd) this.d;
                if (cwdVar != null) {
                    return cwdVar;
                }
                cwd cwdVar2 = new cwd(1, ((lwd) this).e);
                this.d = cwdVar2;
                return cwdVar2;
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
