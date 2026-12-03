// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class cc4 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new cc4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        hc4 hc4Var = (hc4) view;
        hc4Var.R = z;
        hc4Var.setHost(qfcVar instanceof ec4 ? (ec4) qfcVar : null);
        if (hc4Var.k0 != 0.0f) {
            hc4Var.k0 = 0.0f;
            hc4Var.invalidate();
        }
        hc4Var.setScrimHidden(false);
        hc4Var.r((t87) cecVar.H, (ArrayList) cecVar.I);
        hc4Var.invalidate();
    }

    @Override // bec
    public final boolean c(cec cecVar, cec cecVar2) {
        return cecVar.H == cecVar2.H && Objects.equals(cecVar.I, cecVar2.I) && cecVar.j == cecVar2.j;
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new hc4(i, stbVar, context);
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d && cecVar.C == cecVar2.C;
    }
}
