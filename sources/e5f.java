// default package

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class e5f extends t5f {
    public final int a;
    public final p9e b;

    public e5f(p9e p9eVar) {
        p9eVar.getClass();
        this.b = p9eVar;
        xsc u = p9eVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((t5f) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((t5f) entry.getValue()).a();
            if (i < a2) {
                i = a2;
            }
        }
        int i2 = i + 1;
        this.a = i2;
        if (i2 > 8) {
            throw new lo2("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // t5f
    public final int a() {
        return this.a;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int compareTo;
        t5f t5fVar = (t5f) obj;
        int zza = t5fVar.zza();
        int c = t5f.c((byte) -96);
        if (c != zza) {
            return c - t5fVar.zza();
        }
        p9e p9eVar = ((e5f) t5fVar).b;
        p9e p9eVar2 = this.b;
        if (p9eVar2.d.size() != p9eVar.d.size()) {
            return p9eVar2.d.size() - p9eVar.d.size();
        }
        xsc u = p9eVar2.entrySet().u();
        xsc u2 = p9eVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((t5f) entry.getKey()).compareTo((t5f) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((t5f) entry.getValue()).compareTo((t5f) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e5f.class == obj.getClass()) {
            return this.b.equals(((e5f) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(t5f.c((byte) -96)), this.b});
    }

    public final String toString() {
        p9e p9eVar = this.b;
        if (p9eVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        xsc u = p9eVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((t5f) entry.getKey()).toString().replace("\n", "\n  "), ((t5f) entry.getValue()).toString().replace("\n", "\n  "));
        }
        xtd xtdVar = new xtd((byte) 1);
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            zqf.a(sb, linkedHashMap.entrySet().iterator(), xtdVar);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            tr7.i(e);
            return null;
        }
    }

    @Override // t5f
    public final int zza() {
        return t5f.c((byte) -96);
    }
}
