// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ewf extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new ewf());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        fwf fwfVar = (fwf) view;
        lvc lvcVar = (lvc) v6fVar.H;
        fwfVar.getClass();
        ivc ivcVar = lvcVar.manifest;
        if (ivcVar != null) {
            z4d z4dVar = ivcVar.icon;
            if (z4dVar != null) {
                fwfVar.b.q(au5.p(wyf.c(z4dVar)), "28_28", null, lvcVar.manifest);
            }
            fwfVar.c.setText(lvcVar.manifest.name);
            fwfVar.d.setText(nm.L0(lvcVar.manifest.url, false));
        }
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new fwf(context, uleVar);
    }
}
