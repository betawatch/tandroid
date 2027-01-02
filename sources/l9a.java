// default package

import android.os.Bundle;
import android.os.SystemClock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class l9a {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final y8a d;

    static {
        String str = ojf.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public l9a(int i, Bundle bundle, long j, y8a y8aVar) {
        boolean z = true;
        if (y8aVar != null && i >= 0 && i != 1) {
            z = false;
        }
        d7i.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (y8aVar == null && i < 0) {
            y8aVar = new y8a(i);
        }
        this.d = y8aVar;
    }

    public static l9a a(Bundle bundle) {
        y8a y8aVar;
        int i = bundle.getInt(e, -1);
        Bundle p = ojf.p(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(y8a.d, 1000);
            String string = bundle2.getString(y8a.e, "");
            Bundle p2 = ojf.p(bundle2.getBundle(y8a.f));
            if (p2 == null) {
                p2 = Bundle.EMPTY;
            }
            y8aVar = new y8a(string, i2, p2);
        } else {
            y8aVar = i != 0 ? new y8a(i) : null;
        }
        y8a y8aVar2 = y8aVar;
        if (p == null) {
            p = Bundle.EMPTY;
        }
        return new l9a(i, p, j, y8aVar2);
    }

    public l9a(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
