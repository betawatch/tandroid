// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ge9 implements z1a {
    public final LinkedHashSet a = new LinkedHashSet();

    public ge9(aq aqVar) {
        aqVar.f("androidx.savedstate.Restarter", this);
    }

    @Override // z1a
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }
}
