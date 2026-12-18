// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class q3e extends BasePendingResult {
    public zzb o;
    public final boolean p;
    public final /* synthetic */ tp9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3e(tp9 tp9Var, boolean z) {
        super(null);
        this.q = tp9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ eu9 d(Status status) {
        return new z2e(status, (byte) 1);
    }

    public abstract void n();

    public final lzd o() {
        zzb zzbVar = this.o;
        if (zzbVar != null) {
            return zzbVar;
        }
        zzb zzbVar2 = new zzb((Object) this, (byte) 12);
        this.o = zzbVar2;
        return zzbVar2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw ny6.j(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((sp9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (tyd unused) {
            a(new z2e(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
