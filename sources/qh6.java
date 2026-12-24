// default package

import android.net.Uri;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qh6 {
    public static final AtomicLong h = new AtomicLong();
    public final long a;
    public final da3 b;
    public final Uri c;
    public final Map d;
    public final long e;
    public final long f;
    public final long g;

    public qh6(ph6 ph6Var) {
        this.a = ph6Var.a;
        this.b = ph6Var.b;
        this.c = ph6Var.d;
        this.d = ph6Var.e;
        this.e = ph6Var.c;
        this.f = ph6Var.f;
        this.g = ph6Var.g;
    }

    public final ph6 a() {
        ph6 ph6Var = new ph6();
        ph6Var.a = this.a;
        ph6Var.b = this.b;
        ph6Var.d = this.c;
        ph6Var.e = this.d;
        ph6Var.c = this.e;
        ph6Var.f = this.f;
        ph6Var.g = this.g;
        return ph6Var;
    }
}
