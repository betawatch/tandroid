// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qm9 implements xaa {
    public final LinkedHashSet a = new LinkedHashSet();

    public qm9(pq pqVar) {
        pqVar.f("androidx.savedstate.Restarter", this);
    }

    @Override // xaa
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }
}
