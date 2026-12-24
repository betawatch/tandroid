// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class f6e extends BasePendingResult {
    public jxd o;
    public final boolean p;
    public final /* synthetic */ lr9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6e(lr9 lr9Var, boolean z) {
        super(null);
        this.q = lr9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ vv9 d(Status status) {
        return new o5e(status, (byte) 1);
    }

    public abstract void n();

    public final z1e o() {
        jxd jxdVar = this.o;
        if (jxdVar != null) {
            return jxdVar;
        }
        jxd jxdVar2 = new jxd((Object) this, (byte) 2);
        this.o = jxdVar2;
        return jxdVar2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw yz6.j(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((kr9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (h1e unused) {
            a(new o5e(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
