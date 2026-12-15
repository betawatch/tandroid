// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tz4 {
    public final List a;
    public final boolean b;

    public tz4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (list.isEmpty()) {
            ji6.j("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if ((((d53) it.next()) instanceof vz4) && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i > 0 && i != this.a.size()) {
                ji6.j("Digital Credential Option cannot be used with other credential option.");
                throw null;
            }
            for (d53 d53Var : this.a) {
            }
        }
    }
}
