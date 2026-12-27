// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class mpf extends BasePendingResult {
    public tee o;
    public final boolean p;
    public final /* synthetic */ fr9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mpf(fr9 fr9Var, boolean z) {
        super(null);
        this.q = fr9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ qv9 d(Status status) {
        return new vof(status, (byte) 1);
    }

    public abstract void n();

    public final glf o() {
        tee teeVar = this.o;
        if (teeVar != null) {
            return teeVar;
        }
        tee teeVar2 = new tee((Object) this, (byte) 8);
        this.o = teeVar2;
        return teeVar2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw qz6.k(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((er9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (okf unused) {
            a(new vof(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
