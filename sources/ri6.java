// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class ri6 extends yh0 {
    public final Context x;
    public final ewb y;

    public ri6(ewb ewbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = ewbVar;
        new ao4(context, null).setIsSingleCell(true);
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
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

    @Override // df9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // df9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((ti6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((ab5) view).setText(jh6.M0(2131748479, null));
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        ewb ewbVar = this.y;
        Context context = this.x;
        return new ie9(i == 0 ? new ti6(context, ewbVar) : new ab5(context, ewbVar));
    }
}
