// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bm9 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new bm9());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        qi7 qi7Var = (qi7) view;
        qi7Var.a((TLObject) zaeVar.H, zaeVar.A, true);
        qi7Var.setOnClickListener(zaeVar.E);
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        return zaeVar.C == zaeVar2.C;
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        qi7 qi7Var = new qi7(context);
        qi7Var.setBackground(fqd.L0(false));
        return qi7Var;
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.C == zaeVar2.C;
    }
}
