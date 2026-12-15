// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class ktd extends BasePendingResult {
    public ejd o;
    public final boolean p;
    public final /* synthetic */ xi9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ktd(xi9 xi9Var, boolean z) {
        super(null);
        this.q = xi9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ gn9 d(Status status) {
        return new tsd(status, (byte) 1);
    }

    public abstract void n();

    public final dpd o() {
        ejd ejdVar = this.o;
        if (ejdVar != null) {
            return ejdVar;
        }
        ejd ejdVar2 = new ejd((Object) this, (byte) 3);
        this.o = ejdVar2;
        return ejdVar2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw g37.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((wi9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (jod unused) {
            a(new tsd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
