// default package

import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ku extends z2 {
    public final transient byte h;

    public ku() {
        super(wt2.c(12));
        u5g.b(3, "expectedValuesPerKey");
        this.h = (byte) 3;
    }

    @Override // z2
    public final Collection m() {
        return new ArrayList(this.h);
    }
}
