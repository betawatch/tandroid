// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class cg6 extends zg0 {
    public final Context x;
    public final atb y;

    public cg6(atb atbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = atbVar;
        new rm4(context, null).setIsSingleCell(true);
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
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

    @Override // cc9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // cc9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((eg6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((m85) view).setText(ue6.M0(2131748498, null));
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        atb atbVar = this.y;
        Context context = this.x;
        return new eb9(i == 0 ? new eg6(context, atbVar) : new m85(context, atbVar));
    }
}
