// default package

import android.os.Bundle;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class e1a implements i1a {
    public final np a;
    public boolean b;
    public Bundle c;
    public final cpb d;

    public e1a(np npVar, aqc aqcVar) {
        npVar.getClass();
        this.a = npVar;
        this.d = new cpb(new kg4(aqcVar, (byte) 3));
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

    @Override // i1a
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((f1a) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((c1a) entry.getValue()).e.c();
            if (!fx5.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
