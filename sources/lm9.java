// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lm9 implements qaa {
    public final LinkedHashSet a = new LinkedHashSet();

    public lm9(nq nqVar) {
        nqVar.f("androidx.savedstate.Restarter", this);
    }

    @Override // qaa
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }
}
