// default package

import android.os.Bundle;
import android.os.SystemClock;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pja {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final bja d;

    static {
        String str = smc.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public pja(int i, Bundle bundle, long j, bja bjaVar) {
        boolean z = true;
        if (bjaVar != null && i >= 0 && i != 1) {
            z = false;
        }
        o7f.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (bjaVar == null && i < 0) {
            bjaVar = new bja(i);
        }
        this.d = bjaVar;
    }

    public static pja a(Bundle bundle) {
        bja bjaVar;
        int i = bundle.getInt(e, -1);
        Bundle o = smc.o(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(bja.d, 1000);
            String string = bundle2.getString(bja.e, "");
            Bundle o2 = smc.o(bundle2.getBundle(bja.f));
            if (o2 == null) {
                o2 = Bundle.EMPTY;
            }
            bjaVar = new bja(string, i2, o2);
        } else {
            bjaVar = i != 0 ? new bja(i) : null;
        }
        bja bjaVar2 = bjaVar;
        if (o == null) {
            o = Bundle.EMPTY;
        }
        return new pja(i, o, j, bjaVar2);
    }

    public pja(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
