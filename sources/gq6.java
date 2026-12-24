// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class gq6 extends kj0 {
    public final Context x;
    public final h8c y;

    public gq6(h8c h8cVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = h8cVar;
        new pt4(context, null).setIsSingleCell(true);
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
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

    @Override // zo9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // zo9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((iq6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((vh5) view).setText(xo6.M0(2131748388, null));
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        h8c h8cVar = this.y;
        Context context = this.x;
        return new eo9(i == 0 ? new iq6(context, h8cVar) : new vh5(context, h8cVar));
    }
}
