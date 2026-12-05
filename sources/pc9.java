// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pc9 implements l0a {
    public final LinkedHashSet a = new LinkedHashSet();

    public pc9(bp bpVar) {
        bpVar.f("androidx.savedstate.Restarter", this);
    }

    @Override // l0a
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }
}
