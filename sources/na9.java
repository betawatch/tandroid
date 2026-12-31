// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class na9 implements wx9 {
    public final LinkedHashSet a = new LinkedHashSet();

    public na9(cq cqVar) {
        cqVar.f("androidx.savedstate.Restarter", this);
    }

    @Override // wx9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }
}
