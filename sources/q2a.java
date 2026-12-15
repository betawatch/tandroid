// default package

import android.os.Bundle;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class q2a implements u2a {
    public final op a;
    public boolean b;
    public Bundle c;
    public final arb d;

    public q2a(op opVar, fsc fscVar) {
        opVar.getClass();
        this.a = opVar;
        this.d = new arb(new bh4(fscVar, (byte) 3));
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

    @Override // u2a
    public final Bundle c() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((r2a) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle c = ((o2a) entry.getValue()).e.c();
            if (!gy5.a(c, Bundle.EMPTY)) {
                bundle.putBundle(str, c);
            }
        }
        this.b = false;
        return bundle;
    }
}
