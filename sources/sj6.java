// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class sj6 extends yh0 {
    public final Context x;
    public final cyb y;

    public sj6(cyb cybVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = cybVar;
        new ro4(context, null).setIsSingleCell(true);
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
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

    @Override // lg9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // lg9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((uj6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((yb5) view).setText(ki6.M0(2131748470, null));
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        cyb cybVar = this.y;
        Context context = this.x;
        return new qf9(i == 0 ? new uj6(context, cybVar) : new yb5(context, cybVar));
    }
}
