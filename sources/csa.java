// default package

import android.os.Bundle;
import android.os.SystemClock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class csa {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final pra d;

    static {
        String str = swc.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public csa(int i, Bundle bundle, long j, pra praVar) {
        boolean z = true;
        if (praVar != null && i >= 0 && i != 1) {
            z = false;
        }
        tjf.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (praVar == null && i < 0) {
            praVar = new pra(i);
        }
        this.d = praVar;
    }

    public static csa a(Bundle bundle) {
        pra praVar;
        int i = bundle.getInt(e, -1);
        Bundle p = swc.p(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(pra.d, 1000);
            String string = bundle2.getString(pra.e, "");
            Bundle p2 = swc.p(bundle2.getBundle(pra.f));
            if (p2 == null) {
                p2 = Bundle.EMPTY;
            }
            praVar = new pra(string, i2, p2);
        } else {
            praVar = i != 0 ? new pra(i) : null;
        }
        pra praVar2 = praVar;
        if (p == null) {
            p = Bundle.EMPTY;
        }
        return new csa(i, p, j, praVar2);
    }

    public csa(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
