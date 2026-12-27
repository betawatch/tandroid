// default package

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ipg extends xpg {
    public final int a;
    public final xtf b;

    public ipg(xtf xtfVar) {
        xtfVar.getClass();
        this.b = xtfVar;
        xce u = xtfVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((xpg) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((xpg) entry.getValue()).a();
            if (i < a2) {
                i = a2;
            }
        }
        int i2 = i + 1;
        this.a = i2;
        if (i2 > 8) {
            throw new ep2("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // xpg
    public final int a() {
        return this.a;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int compareTo;
        xpg xpgVar = (xpg) obj;
        int zza = xpgVar.zza();
        int c = xpg.c((byte) -96);
        if (c != zza) {
            return c - xpgVar.zza();
        }
        xtf xtfVar = ((ipg) xpgVar).b;
        xtf xtfVar2 = this.b;
        if (xtfVar2.d.size() != xtfVar.d.size()) {
            return xtfVar2.d.size() - xtfVar.d.size();
        }
        xce u = xtfVar2.entrySet().u();
        xce u2 = xtfVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((xpg) entry.getKey()).compareTo((xpg) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((xpg) entry.getValue()).compareTo((xpg) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ipg.class == obj.getClass()) {
            return this.b.equals(((ipg) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(xpg.c((byte) -96)), this.b});
    }

    public final String toString() {
        xtf xtfVar = this.b;
        if (xtfVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        xce u = xtfVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((xpg) entry.getKey()).toString().replace("\n", "\n  "), ((xpg) entry.getValue()).toString().replace("\n", "\n  "));
        }
        bef befVar = new bef((byte) 1);
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            mbh.a(sb, linkedHashMap.entrySet().iterator(), befVar);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            ns7.j(e);
            return null;
        }
    }

    @Override // xpg
    public final int zza() {
        return xpg.c((byte) -96);
    }
}
