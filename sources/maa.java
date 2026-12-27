// default package

import android.os.Bundle;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class maa implements qaa {
    public final nq a;
    public boolean b;
    public Bundle c;
    public final pzb d;

    public maa(nq nqVar, ome omeVar) {
        nqVar.getClass();
        this.a = nqVar;
        this.d = new pzb(new ml4(omeVar, (byte) 3));
    }

    public final void a() {
        if (this.b) {
            return;
        }
        Bundle c = this.a.c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (c != null) {
            bundle.putAll(c);
        }
        this.c = bundle;
        this.b = true;
    }

    @Override // qaa
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((naa) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((kaa) entry.getValue()).e.c();
            if (!g46.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
