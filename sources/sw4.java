// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sw4 {
    public final List a;
    public final boolean b;

    public sw4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (list.isEmpty()) {
            wd6.i("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if ((((u23) it.next()) instanceof uw4) && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i > 0 && i != this.a.size()) {
                wd6.i("Digital Credential Option cannot be used with other credential option.");
                throw null;
            }
            for (u23 u23Var : this.a) {
            }
        }
    }
}
