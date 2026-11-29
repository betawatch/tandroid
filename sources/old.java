// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class old extends BasePendingResult {
    public e29 o;
    public final boolean p;
    public final /* synthetic */ nc9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public old(nc9 nc9Var, boolean z) {
        super(null);
        this.q = nc9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ ch9 d(Status status) {
        return new xkd(status, (byte) 1);
    }

    public abstract void n();

    public final hhd o() {
        e29 e29Var = this.o;
        if (e29Var != null) {
            return e29Var;
        }
        e29 e29Var2 = new e29(this, (byte) 27);
        this.o = e29Var2;
        return e29Var2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw ow6.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((mc9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (ogd unused) {
            a(new xkd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
