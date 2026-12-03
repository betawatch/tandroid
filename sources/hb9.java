// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class hb9 implements ez9 {
    public final LinkedHashSet a = new LinkedHashSet();

    public hb9(bp bpVar) {
        bpVar.f("androidx.savedstate.Restarter", this);
    }

    @Override // ez9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }
}
