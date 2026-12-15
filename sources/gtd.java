// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class gtd extends BasePendingResult {
    public ajd o;
    public final boolean p;
    public final /* synthetic */ ui9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gtd(ui9 ui9Var, boolean z) {
        super(null);
        this.q = ui9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ dn9 d(Status status) {
        return new psd(status, (byte) 1);
    }

    public abstract void n();

    public final zod o() {
        ajd ajdVar = this.o;
        if (ajdVar != null) {
            return ajdVar;
        }
        ajd ajdVar2 = new ajd((Object) this, (byte) 3);
        this.o = ajdVar2;
        return ajdVar2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw d37.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((ti9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (fod unused) {
            a(new psd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
