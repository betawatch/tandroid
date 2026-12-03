// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
