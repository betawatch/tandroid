// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bf9 implements u2a {
    public final LinkedHashSet a = new LinkedHashSet();

    public bf9(op opVar) {
        opVar.f("androidx.savedstate.Restarter", this);
    }

    @Override // u2a
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }
}
