// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class nk6 extends oi0 {
    public final Context x;
    public final ule y;

    public nk6(ule uleVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = uleVar;
        new lp4(context, null).setIsSingleCell(true);
    }

    public final TLRPC.TL_messageMediaVenue H(int i) {
        int i2;
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty() || i - 1 < 0 || i2 >= arrayList.size()) {
            return null;
        }
        return (TLRPC.TL_messageMediaVenue) arrayList.get(i2);
    }

    @Override // gh9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // gh9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((pk6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((kd5) view).setText(fj6.M0(2131748358, null));
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        ule uleVar = this.y;
        Context context = this.x;
        return new mg9(i == 0 ? new pk6(context, uleVar) : new kd5(context, uleVar));
    }
}
