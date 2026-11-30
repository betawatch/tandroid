// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class umd extends BasePendingResult {
    public d39 o;
    public final boolean p;
    public final /* synthetic */ kd9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public umd(kd9 kd9Var, boolean z) {
        super(null);
        this.q = kd9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ zh9 d(Status status) {
        return new dmd(status, (byte) 1);
    }

    public abstract void n();

    public final nid o() {
        d39 d39Var = this.o;
        if (d39Var != null) {
            return d39Var;
        }
        d39 d39Var2 = new d39(this, (byte) 27);
        this.o = d39Var2;
        return d39Var2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw uv6.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((jd9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (uhd unused) {
            a(new dmd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
