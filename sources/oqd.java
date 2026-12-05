// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class oqd extends BasePendingResult {
    public hkd o;
    public final boolean p;
    public final /* synthetic */ kg9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oqd(kg9 kg9Var, boolean z) {
        super(null);
        this.q = kg9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ zk9 d(Status status) {
        return new xpd(status, (byte) 1);
    }

    public abstract void n();

    public final gmd o() {
        hkd hkdVar = this.o;
        if (hkdVar != null) {
            return hkdVar;
        }
        hkd hkdVar2 = new hkd((Object) this, (byte) 1);
        this.o = hkdVar2;
        return hkdVar2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw wx6.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((jg9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (mld unused) {
            a(new xpd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
