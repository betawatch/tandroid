// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class lrd extends BasePendingResult {
    public n19 o;
    public final boolean p;
    public final /* synthetic */ yh9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lrd(yh9 yh9Var, boolean z) {
        super(null);
        this.q = yh9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ em9 d(Status status) {
        return new uqd(status, (byte) 1);
    }

    public abstract void n();

    public final end o() {
        n19 n19Var = this.o;
        if (n19Var != null) {
            return n19Var;
        }
        n19 n19Var2 = new n19(this, (byte) 29);
        this.o = n19Var2;
        return n19Var2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw j07.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((xh9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (kmd unused) {
            a(new uqd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
