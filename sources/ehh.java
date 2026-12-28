// default package

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ehh extends thh {
    public final int a;
    public final tlg b;

    public ehh(tlg tlgVar) {
        tlgVar.getClass();
        this.b = tlgVar;
        b5f u = tlgVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((thh) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((thh) entry.getValue()).a();
            if (i < a2) {
                i = a2;
            }
        }
        int i2 = i + 1;
        this.a = i2;
        if (i2 > 8) {
            throw new qm2("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // thh
    public final int a() {
        return this.a;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int compareTo;
        thh thhVar = (thh) obj;
        int zza = thhVar.zza();
        int c = thh.c((byte) -96);
        if (c != zza) {
            return c - thhVar.zza();
        }
        tlg tlgVar = ((ehh) thhVar).b;
        tlg tlgVar2 = this.b;
        if (tlgVar2.d.size() != tlgVar.d.size()) {
            return tlgVar2.d.size() - tlgVar.d.size();
        }
        b5f u = tlgVar2.entrySet().u();
        b5f u2 = tlgVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((thh) entry.getKey()).compareTo((thh) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((thh) entry.getValue()).compareTo((thh) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ehh.class == obj.getClass()) {
            return this.b.equals(((ehh) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(thh.c((byte) -96)), this.b});
    }

    public final String toString() {
        tlg tlgVar = this.b;
        if (tlgVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        b5f u = tlgVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((thh) entry.getKey()).toString().replace("\n", "\n  "), ((thh) entry.getValue()).toString().replace("\n", "\n  "));
        }
        zcf zcfVar = new zcf((byte) 2);
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            s3i.a(sb, linkedHashMap.entrySet().iterator(), zcfVar);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            yl7.j(e);
            return null;
        }
    }

    @Override // thh
    public final int zza() {
        return thh.c((byte) -96);
    }
}
