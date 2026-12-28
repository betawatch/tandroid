// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class sfg extends BasePendingResult {
    public x6b o;
    public final boolean p;
    public final /* synthetic */ ai9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sfg(ai9 ai9Var, boolean z) {
        super(null);
        this.q = ai9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ km9 d(Status status) {
        return new bfg(status, (byte) 1);
    }

    public abstract void n();

    public final obg o() {
        x6b x6bVar = this.o;
        if (x6bVar != null) {
            return x6bVar;
        }
        x6b x6bVar2 = new x6b((Object) this, (byte) 16);
        this.o = x6bVar2;
        return x6bVar2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw ss6.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((zh9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (vag unused) {
            a(new bfg(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
