// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class qj6 extends yh0 {
    public final Context x;
    public final ayb y;

    public qj6(ayb aybVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = aybVar;
        new ro4(context, null).setIsSingleCell(true);
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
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

    @Override // jg9
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // jg9
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((sj6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((vb5) view).setText(ii6.M0(2131748470, null));
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        ayb aybVar = this.y;
        Context context = this.x;
        return new of9(i == 0 ? new sj6(context, aybVar) : new vb5(context, aybVar));
    }
}
