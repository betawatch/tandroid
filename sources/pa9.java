// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class pa9 implements oy9 {
    public final LinkedHashSet a = new LinkedHashSet();

    public pa9(no noVar) {
        noVar.f("androidx.savedstate.Restarter", this);
    }

    @Override // oy9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }
}
