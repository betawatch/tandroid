// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class mjg extends BasePendingResult {
    public q8b o;
    public final boolean p;
    public final /* synthetic */ sj9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mjg(sj9 sj9Var, boolean z) {
        super(null);
        this.q = sj9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ do9 d(Status status) {
        return new vig(status, (byte) 1);
    }

    public abstract void n();

    public final ifg o() {
        q8b q8bVar = this.o;
        if (q8bVar != null) {
            return q8bVar;
        }
        q8b q8bVar2 = new q8b((Object) this, (byte) 16);
        this.o = q8bVar2;
        return q8bVar2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw zt6.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((rj9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (peg unused) {
            a(new vig(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
