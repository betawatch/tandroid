// default package

import android.os.Bundle;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class faa implements jaa {
    public final pp a;
    public boolean b;
    public Bundle c;
    public final bzb d;

    public faa(pp ppVar, n2d n2dVar) {
        ppVar.getClass();
        this.a = ppVar;
        this.d = new bzb(new qk4(n2dVar, (byte) 3));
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

    @Override // jaa
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((gaa) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((daa) entry.getValue()).e.c();
            if (!j36.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
