// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class cld extends BasePendingResult {
    public t29 o;
    public final boolean p;
    public final /* synthetic */ dc9 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cld(dc9 dc9Var, boolean z) {
        super(null);
        this.q = dc9Var;
        this.p = z;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ sg9 d(Status status) {
        return new lkd(status, (byte) 1);
    }

    public abstract void n();

    public final vgd o() {
        t29 t29Var = this.o;
        if (t29Var != null) {
            return t29Var;
        }
        t29 t29Var2 = new t29(this, (byte) 26);
        this.o = t29Var2;
        return t29Var2;
    }

    public final void p() {
        if (!this.p) {
            Iterator it = this.q.h.iterator();
            if (it.hasNext()) {
                throw uv6.l(it);
            }
            Iterator it2 = this.q.i.iterator();
            while (it2.hasNext()) {
                ((cc9) it2.next()).f();
            }
        }
        try {
            synchronized (this.q.a) {
                n();
            }
        } catch (cgd unused) {
            a(new lkd(new Status(2100, null, null, null), (byte) 1));
        }
    }
}
