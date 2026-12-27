// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f33 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new f33());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        aka akaVar = (aka) view;
        akaVar.w = (TLRPC.TL_help_country) zaeVar.H;
        akaVar.f();
        akaVar.setDivider(z);
        akaVar.c(zaeVar.e, false);
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        return zaeVar.K(zaeVar2);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        aka akaVar = new aka(context, bqdVar);
        akaVar.setBackground(null);
        return akaVar;
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.L(zaeVar2);
    }
}
