// default package

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class r7f extends g8f {
    public final int a;
    public final ece b;

    public r7f(ece eceVar) {
        eceVar.getClass();
        this.b = eceVar;
        fvc u = eceVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((g8f) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((g8f) entry.getValue()).a();
            if (i < a2) {
                i = a2;
            }
        }
        int i2 = i + 1;
        this.a = i2;
        if (i2 > 8) {
            throw new np2("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // g8f
    public final int a() {
        return this.a;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int compareTo;
        g8f g8fVar = (g8f) obj;
        int zza = g8fVar.zza();
        int c = g8f.c((byte) -96);
        if (c != zza) {
            return c - g8fVar.zza();
        }
        ece eceVar = ((r7f) g8fVar).b;
        ece eceVar2 = this.b;
        if (eceVar2.d.size() != eceVar.d.size()) {
            return eceVar2.d.size() - eceVar.d.size();
        }
        fvc u = eceVar2.entrySet().u();
        fvc u2 = eceVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((g8f) entry.getKey()).compareTo((g8f) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((g8f) entry.getValue()).compareTo((g8f) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r7f.class == obj.getClass()) {
            return this.b.equals(((r7f) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(g8f.c((byte) -96)), this.b});
    }

    public final String toString() {
        ece eceVar = this.b;
        if (eceVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        fvc u = eceVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((g8f) entry.getKey()).toString().replace("\n", "\n  "), ((g8f) entry.getValue()).toString().replace("\n", "\n  "));
        }
        kwd kwdVar = new kwd((byte) 1);
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            mtf.a(sb, linkedHashMap.entrySet().iterator(), kwdVar);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            ft7.h(e);
            return null;
        }
    }

    @Override // g8f
    public final int zza() {
        return g8f.c((byte) -96);
    }
}
