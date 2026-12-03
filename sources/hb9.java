// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class hb9 implements ez9 {
    public final LinkedHashSet a = new LinkedHashSet();

    public hb9(ap apVar) {
        apVar.f("androidx.savedstate.Restarter", this);
    }

    @Override // ez9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }
}
