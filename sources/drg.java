// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class drg extends BasePendingResult {
    public ina o;
    public final boolean p;
    public final /* synthetic */ ie9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public drg(ie9 ie9Var, boolean z) {
        super(null);
        this.q = ie9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ qi9 d(Status status) {
        return new lqg(status, (byte) 1);
    }

    public abstract void n();

    public final xmg o() {
        ina inaVar = this.o;
        if (inaVar != null) {
            return inaVar;
        }
        ina inaVar2 = new ina((Object) this, (byte) 18);
        this.o = inaVar2;
        return inaVar2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw zo6.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((he9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (fmg unused) {
            a(new lqg(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
