// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class ae6 extends og0 {
    public final Context x;
    public final kqb y;

    public ae6(kqb kqbVar, Context context, boolean z, boolean z2) {
        super(z, z2);
        this.x = context;
        this.y = kqbVar;
        new pl4(context, null).setIsSingleCell(true);
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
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

    @Override // r99
    public final int b() {
        ArrayList arrayList = this.f;
        return arrayList.isEmpty() ? this.w ? 3 : 0 : arrayList.size() + 1;
    }

    @Override // r99
    public final int d(int i) {
        return (i != 0 || this.f.isEmpty()) ? 0 : 1;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 == 0) {
            TLRPC.TL_messageMediaVenue H = H(i);
            ((ce6) view).a(H, H != null ? 2 : i, i != b() - 1, false);
        } else if (i2 == 1) {
            ((m65) view).setText(sc6.M0(2131748498, null));
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        kqb kqbVar = this.y;
        Context context = this.x;
        return new v89(i == 0 ? new ce6(context, kqbVar) : new m65(context, kqbVar));
    }
}
