// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class ff6 extends og0 {
    public final Context x;
    public final trb y;

    public ff6(trb trbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = trbVar;
        new ul4(context, null).setIsSingleCell(true);
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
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

    @Override // xa9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // xa9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((hf6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((p75) view).setText(xd6.M0(2131748498, null));
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        trb trbVar = this.y;
        Context context = this.x;
        return new ba9(i == 0 ? new hf6(context, trbVar) : new p75(context, trbVar));
    }
}
