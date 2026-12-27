// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ih4 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new ih4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ph4 ph4Var = (ph4) view;
        ph4Var.f0 = z;
        ph4Var.setHost(qceVar instanceof lh4 ? (lh4) qceVar : null);
        if (ph4Var.N0 != 0.0f) {
            ph4Var.N0 = 0.0f;
            ph4Var.invalidate();
        }
        ph4Var.setScrimHidden(false);
        ph4Var.x((hh7) zaeVar.H, (ArrayList) zaeVar.I);
        ph4Var.invalidate();
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        return zaeVar.H == zaeVar2.H && Objects.equals(zaeVar.I, zaeVar2.I) && zaeVar.j == zaeVar2.j;
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new ph4(i, bqdVar, context);
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.d == zaeVar2.d && zaeVar.C == zaeVar2.C;
    }
}
