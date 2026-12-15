// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class pj6 extends yh0 {
    public final Context x;
    public final yxb y;

    public pj6(yxb yxbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = yxbVar;
        new qo4(context, null).setIsSingleCell(true);
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    public final TLRPC.TL_messageMediaVenue H(int i) {
        int i2;
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty() || i - 1 < 0 || i2 >= arrayList.size()) {
            return null;
        }
        return (TLRPC.TL_messageMediaVenue) arrayList.get(i2);
    }

    @Override // ig9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // ig9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((rj6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((ub5) view).setText(hi6.M0(2131748470, null));
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        yxb yxbVar = this.y;
        Context context = this.x;
        return new nf9(i == 0 ? new rj6(context, yxbVar) : new ub5(context, yxbVar));
    }
}
