// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class ek6 extends yh0 {
    public final Context x;
    public final k0c y;

    public ek6(k0c k0cVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = k0cVar;
        new po4(context, null).setIsSingleCell(true);
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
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

    @Override // gi9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // gi9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((gk6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((ec5) view).setText(wi6.M0(2131748421, null));
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        k0c k0cVar = this.y;
        Context context = this.x;
        return new lh9(i == 0 ? new gk6(context, k0cVar) : new ec5(context, k0cVar));
    }
}
