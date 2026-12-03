// default package

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class he1 implements ko {
    public final CastDevice a;
    public final btf b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public /* synthetic */ he1(p17 p17Var) {
        this.a = (CastDevice) p17Var.b;
        this.b = (btf) p17Var.c;
        this.c = (Bundle) p17Var.d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
    
        if (r3 == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof he1)) {
            return false;
        }
        he1 he1Var = (he1) obj;
        if (p1f.a(this.a, he1Var.a)) {
            Bundle bundle = he1Var.c;
            Bundle bundle2 = this.c;
            if (bundle2 != null && bundle != null) {
                if (bundle2.size() == bundle.size()) {
                    Set<String> keySet = bundle2.keySet();
                    if (keySet.containsAll(bundle.keySet())) {
                        for (String str : keySet) {
                            if (!p1f.a(bundle2.get(str), bundle.get(str))) {
                                break;
                            }
                        }
                        if (p1f.a(this.d, he1Var.d)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
