// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b99 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new b99());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        i87 i87Var = (i87) view;
        i87Var.a((TLObject) accVar.H, accVar.A, true);
        i87Var.setOnClickListener(accVar.E);
    }

    @Override // zbc
    public final boolean c(acc accVar, acc accVar2) {
        return accVar.C == accVar2.C;
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        i87 i87Var = new i87(context);
        i87Var.setBackground(xrb.L0(false));
        return i87Var;
    }

    @Override // zbc
    public final boolean e(acc accVar, acc accVar2) {
        return accVar.C == accVar2.C;
    }
}
