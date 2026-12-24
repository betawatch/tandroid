// default package

import android.os.Bundle;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tba implements xba {
    public final pq a;
    public boolean b;
    public Bundle c;
    public final d1c d;

    public tba(pq pqVar, x4d x4dVar) {
        pqVar.getClass();
        this.a = pqVar;
        this.d = new d1c(new ul4(x4dVar, (byte) 3));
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

    @Override // xba
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((uba) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((rba) entry.getValue()).e.c();
            if (!q46.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
