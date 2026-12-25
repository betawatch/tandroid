// default package

import android.os.Bundle;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class taa implements xaa {
    public final pq a;
    public boolean b;
    public Bundle c;
    public final wzb d;

    public taa(pq pqVar, m3d m3dVar) {
        pqVar.getClass();
        this.a = pqVar;
        this.d = new wzb(new sl4(m3dVar, (byte) 3));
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

    @Override // xaa
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((uaa) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((raa) entry.getValue()).e.c();
            if (!n46.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
