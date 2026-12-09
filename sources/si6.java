// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class si6 extends xh0 {
    public final Context x;
    public final iwb y;

    public si6(iwb iwbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = iwbVar;
        new bo4(context, null).setIsSingleCell(true);
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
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

    @Override // mf9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // mf9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((ui6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((bb5) view).setText(kh6.M0(2131748487, null));
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        iwb iwbVar = this.y;
        Context context = this.x;
        return new re9(i == 0 ? new ui6(context, iwbVar) : new bb5(context, iwbVar));
    }
}
