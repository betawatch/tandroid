// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class dq6 extends kj0 {
    public final Context x;
    public final z6c y;

    public dq6(z6c z6cVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = z6cVar;
        new nt4(context, null).setIsSingleCell(true);
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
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

    @Override // zn9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // zn9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((fq6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((rh5) view).setText(uo6.M0(2131748391, null));
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        z6c z6cVar = this.y;
        Context context = this.x;
        return new en9(i == 0 ? new fq6(context, z6cVar) : new rh5(context, z6cVar));
    }
}
