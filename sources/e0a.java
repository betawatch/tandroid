// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e0a extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new e0a());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        f0a f0aVar = (f0a) view;
        f0aVar.set((j6c) zaeVar.H);
        f0aVar.setTranslationLoading(zaeVar.e);
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        return zaeVar.d == zaeVar2.d && zaeVar.H == zaeVar2.H && zaeVar.e == zaeVar2.e;
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        f0a f0aVar = new f0a(i, bqdVar, context);
        f0aVar.setPadding(an.M(20.0f), 0, an.M(20.0f), an.M(16.0f));
        return f0aVar;
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.d == zaeVar2.d;
    }
}
