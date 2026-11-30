// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class g89 implements dw9 {
    public final LinkedHashSet a = new LinkedHashSet();

    public g89(oo ooVar) {
        ooVar.f("androidx.savedstate.Restarter", this);
    }

    @Override // dw9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }
}
