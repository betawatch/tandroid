// default package

import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mt extends z2 {
    public final transient byte h;

    public mt() {
        super(bt2.c(12));
        sje.b(3, "expectedValuesPerKey");
        this.h = (byte) 3;
    }

    @Override // z2
    public final Collection m() {
        return new ArrayList(this.h);
    }
}
