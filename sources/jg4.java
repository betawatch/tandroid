// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jg4 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new jg4());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        kg4 kg4Var = (kg4) view;
        kg4Var.a((TLRPC.StickerSetCovered) zaeVar.H, z, zaeVar.u, false);
        kg4Var.f.a(zaeVar.u, false);
        kg4Var.setAddOnClickListener(zaeVar.E);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new kg4(context, bqdVar);
    }
}
