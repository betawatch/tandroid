// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sta extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new sta());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        Object obj = zaeVar.H;
        if (obj instanceof m89) {
            m89 m89Var = (m89) obj;
            ((uta) view).b(zaeVar.m, m89Var.d, m89Var.e, z);
        } else if (obj instanceof jp7) {
            ((uta) view).a(zaeVar.m, ((jp7) obj).b, true, z);
        }
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new uta(context);
    }
}
