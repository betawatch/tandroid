// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class nh6 extends rh0 {
    public final Context x;
    public final nvb y;

    public nh6(nvb nvbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = nvbVar;
        new wn4(context, null).setIsSingleCell(true);
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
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

    @Override // ie9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // ie9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((ph6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((w95) view).setText(fg6.M0(2131748496, null));
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        nvb nvbVar = this.y;
        Context context = this.x;
        return new md9(i == 0 ? new ph6(context, nvbVar) : new w95(context, nvbVar));
    }
}
