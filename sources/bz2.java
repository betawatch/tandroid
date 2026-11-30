// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bz2 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new bz2());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        n6a n6aVar = (n6a) view;
        n6aVar.w = (TLRPC.TL_help_country) accVar.H;
        n6aVar.f();
        n6aVar.setDivider(z);
        n6aVar.c(accVar.e, false);
    }

    @Override // zbc
    public final boolean c(acc accVar, acc accVar2) {
        return accVar.I(accVar2);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        n6a n6aVar = new n6a(context, trbVar);
        n6aVar.setBackground(null);
        return n6aVar;
    }

    @Override // zbc
    public final boolean e(acc accVar, acc accVar2) {
        return accVar.J(accVar2);
    }
}
