// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class twd extends BasePendingResult {
    public rdd o;
    public final boolean p;
    public final /* synthetic */ sk9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public twd(sk9 sk9Var, boolean z) {
        super(null);
        this.q = sk9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ cp9 d(Status status) {
        return new cwd(status, (byte) 1);
    }

    public abstract void n();

    public final lsd o() {
        rdd rddVar = this.o;
        if (rddVar != null) {
            return rddVar;
        }
        rdd rddVar2 = new rdd((Object) this, (byte) 6);
        this.o = rddVar2;
        return rddVar2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw j47.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((rk9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (rrd unused) {
            a(new cwd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
