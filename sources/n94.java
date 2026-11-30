// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class n94 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new n94());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        o94 o94Var = (o94) view;
        o94Var.a((TLRPC.StickerSetCovered) accVar.H, z, accVar.u, false);
        o94Var.f.a(accVar.u, false);
        o94Var.setAddOnClickListener(accVar.E);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new o94(context, trbVar);
    }
}
