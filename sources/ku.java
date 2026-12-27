// default package

import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ku extends z2 {
    public final transient byte h;

    public ku() {
        super(vt2.c(12));
        l4g.b(3, "expectedValuesPerKey");
        this.h = (byte) 3;
    }

    @Override // z2
    public final Collection m() {
        return new ArrayList(this.h);
    }
}
