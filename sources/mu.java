// default package

import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mu extends z2 {
    public final transient byte h;

    public mu() {
        super(cu2.c(12));
        fle.b(3, "expectedValuesPerKey");
        this.h = (byte) 3;
    }

    @Override // z2
    public final Collection m() {
        return new ArrayList(this.h);
    }
}
