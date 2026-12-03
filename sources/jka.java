// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class jka extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new jka());
    }

    public static cec i(cs6 cs6Var, ric ricVar) {
        cec L = cec.L(jka.class);
        L.H = cs6Var;
        L.I = ricVar;
        return L;
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        kka kkaVar = (kka) view;
        Object obj = cecVar.H;
        if (obj instanceof t87) {
            kkaVar.f((t87) obj, z);
        } else if (obj instanceof cs6) {
            cs6 cs6Var = (cs6) obj;
            kkaVar.setTag(cs6Var);
            kkaVar.f(cs6Var.e, z);
        }
        Object obj2 = cecVar.I;
        if (obj2 instanceof ric) {
            kkaVar.setNeedPlayMessageListener((ric) obj2);
        }
        kkaVar.e(cecVar.e, false);
    }

    @Override // bec
    public final boolean c(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d && cecVar.H == cecVar2.H;
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        kka kkaVar = new kka(0, stbVar, context);
        kkaVar.setCheckForButtonPress(true);
        return kkaVar;
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d && cecVar.H == cecVar2.H;
    }
}
