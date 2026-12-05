// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class ih6 extends nh0 {
    public final Context x;
    public final hvb y;

    public ih6(hvb hvbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = hvbVar;
        new vn4(context, null).setIsSingleCell(true);
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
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

    @Override // yd9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // yd9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((kh6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((q95) view).setText(ag6.M0(2131748495, null));
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        hvb hvbVar = this.y;
        Context context = this.x;
        return new dd9(i == 0 ? new kh6(context, hvbVar) : new q95(context, hvbVar));
    }
}
