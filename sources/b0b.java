// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class b0b {
    public final String a;
    public final bq5 b;
    public final bq5 c;
    public final bq5 d;

    public b0b(String str, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.a = str;
        this.b = bq5.b(hashMap);
        this.c = bq5.b(hashMap2);
        this.d = bq5.b(hashMap3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0b)) {
            return false;
        }
        b0b b0bVar = (b0b) obj;
        return Objects.equals(this.a, b0bVar.a) && this.b.equals(b0bVar.b) && this.c.equals(b0bVar.c) && this.d.equals(b0bVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
