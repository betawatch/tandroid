// default package

import j$.util.Objects;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class n8a {
    public static final n8a b = new n8a(new HashSet());
    public static final String c;
    public final jq5 a;

    static {
        String str = ojf.a;
        c = "0";
    }

    public n8a(HashSet hashSet) {
        this.a = jq5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n8a) {
            return this.a.equals(((n8a) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
