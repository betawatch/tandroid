// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class dg6 extends zg0 {
    public final Context x;
    public final ysb y;

    public dg6(ysb ysbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = ysbVar;
        new sm4(context, null).setIsSingleCell(true);
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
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

    @Override // bc9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // bc9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((fg6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((n85) view).setText(ve6.M0(2131748498, null));
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        ysb ysbVar = this.y;
        Context context = this.x;
        return new db9(i == 0 ? new fg6(context, ysbVar) : new n85(context, ysbVar));
    }
}
