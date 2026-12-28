// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class sj6 extends oi0 {
    public final Context x;
    public final wie y;

    public sj6(wie wieVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = wieVar;
        new kp4(context, null).setIsSingleCell(true);
    }

    public final TLRPC.TL_messageMediaVenue H(int i) {
        int i2;
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty() || i - 1 < 0 || i2 >= arrayList.size()) {
            return null;
        }
        return (TLRPC.TL_messageMediaVenue) arrayList.get(i2);
    }

    @Override // of9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // of9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((uj6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((id5) view).setText(ki6.M0(2131748391, null));
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        wie wieVar = this.y;
        Context context = this.x;
        return new ue9(i == 0 ? new uj6(context, wieVar) : new id5(context, wieVar));
    }
}
