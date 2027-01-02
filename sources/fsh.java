// default package

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fsh extends ush {
    public final int a;
    public final uwg b;

    public fsh(uwg uwgVar) {
        uwgVar.getClass();
        this.b = uwgVar;
        ugf u = uwgVar.entrySet().u();
        int i = 0;
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            int a = ((ush) entry.getKey()).a();
            i = i < a ? a : i;
            int a2 = ((ush) entry.getValue()).a();
            if (i < a2) {
                i = a2;
            }
        }
        int i2 = i + 1;
        this.a = i2;
        if (i2 > 8) {
            throw new ik2("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // ush
    public final int a() {
        return this.a;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int compareTo;
        ush ushVar = (ush) obj;
        int zza = ushVar.zza();
        int c = ush.c((byte) -96);
        if (c != zza) {
            return c - ushVar.zza();
        }
        uwg uwgVar = ((fsh) ushVar).b;
        uwg uwgVar2 = this.b;
        if (uwgVar2.d.size() != uwgVar.d.size()) {
            return uwgVar2.d.size() - uwgVar.d.size();
        }
        ugf u = uwgVar2.entrySet().u();
        ugf u2 = uwgVar.entrySet().u();
        do {
            if (!u.hasNext() && !u2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) u.next();
            Map.Entry entry2 = (Map.Entry) u2.next();
            int compareTo2 = ((ush) entry.getKey()).compareTo((ush) entry2.getKey());
            if (compareTo2 != 0) {
                return compareTo2;
            }
            compareTo = ((ush) entry.getValue()).compareTo((ush) entry2.getValue());
        } while (compareTo == 0);
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fsh.class == obj.getClass()) {
            return this.b.equals(((fsh) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(ush.c((byte) -96)), this.b});
    }

    public final String toString() {
        uwg uwgVar = this.b;
        if (uwgVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ugf u = uwgVar.entrySet().u();
        while (u.hasNext()) {
            Map.Entry entry = (Map.Entry) u.next();
            linkedHashMap.put(((ush) entry.getKey()).toString().replace("\n", "\n  "), ((ush) entry.getValue()).toString().replace("\n", "\n  "));
        }
        wof wofVar = new wof((byte) 2);
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            wii.a(sb, linkedHashMap.entrySet().iterator(), wofVar);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            ig7.j(e);
            return null;
        }
    }

    @Override // ush
    public final int zza() {
        return ush.c((byte) -96);
    }
}
