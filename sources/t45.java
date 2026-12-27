// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class t45 {
    public final List a;
    public final boolean b;

    public t45(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (list.isEmpty()) {
            po6.j("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if ((((c73) it.next()) instanceof v45) && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i > 0 && i != this.a.size()) {
                po6.j("Digital Credential Option cannot be used with other credential option.");
                throw null;
            }
            for (c73 c73Var : this.a) {
            }
        }
    }
}
