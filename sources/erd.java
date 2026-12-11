// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class erd extends BasePendingResult {
    public ykd o;
    public final boolean p;
    public final /* synthetic */ ph9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public erd(ph9 ph9Var, boolean z) {
        super(null);
        this.q = ph9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ wl9 d(Status status) {
        return new nqd(status, (byte) 1);
    }

    public abstract void n();

    public final xmd o() {
        ykd ykdVar = this.o;
        if (ykdVar != null) {
            return ykdVar;
        }
        ykd ykdVar2 = new ykd((Object) this, (byte) 1);
        this.o = ykdVar2;
        return ykdVar2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw xz6.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((oh9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (dmd unused) {
            a(new nqd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
