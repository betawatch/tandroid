// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class jy4 {
    public final List a;
    public final boolean b;

    public jy4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (list.isEmpty()) {
            of6.i("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if ((((h43) it.next()) instanceof ly4) && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i > 0 && i != this.a.size()) {
                of6.i("Digital Credential Option cannot be used with other credential option.");
                throw null;
            }
            for (h43 h43Var : this.a) {
            }
        }
    }
}
