// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class sqd extends BasePendingResult {
    public he9 o;
    public final boolean p;
    public final /* synthetic */ vg9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sqd(vg9 vg9Var, boolean z) {
        super(null);
        this.q = vg9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ kl9 d(Status status) {
        return new bqd(status, (byte) 1);
    }

    public abstract void n();

    public final lmd o() {
        he9 he9Var = this.o;
        if (he9Var != null) {
            return he9Var;
        }
        he9 he9Var2 = new he9(this, (byte) 26);
        this.o = he9Var2;
        return he9Var2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw ez6.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((ug9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (rld unused) {
            a(new bqd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
