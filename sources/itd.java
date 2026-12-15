// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class itd extends BasePendingResult {
    public cjd o;
    public final boolean p;
    public final /* synthetic */ vi9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public itd(vi9 vi9Var, boolean z) {
        super(null);
        this.q = vi9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ en9 d(Status status) {
        return new rsd(status, (byte) 1);
    }

    public abstract void n();

    public final bpd o() {
        cjd cjdVar = this.o;
        if (cjdVar != null) {
            return cjdVar;
        }
        cjd cjdVar2 = new cjd((Object) this, (byte) 3);
        this.o = cjdVar2;
        return cjdVar2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw e37.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((ui9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (hod unused) {
            a(new rsd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
