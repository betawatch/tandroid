// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nia extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new nia());
    }

    public static acc i(lq6 lq6Var, ogc ogcVar) {
        acc K = acc.K(nia.class);
        K.H = lq6Var;
        K.I = ogcVar;
        return K;
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        oia oiaVar = (oia) view;
        Object obj = accVar.H;
        if (obj instanceof a77) {
            oiaVar.f((a77) obj, z);
        } else if (obj instanceof lq6) {
            lq6 lq6Var = (lq6) obj;
            oiaVar.setTag(lq6Var);
            oiaVar.f(lq6Var.e, z);
        }
        Object obj2 = accVar.I;
        if (obj2 instanceof ogc) {
            oiaVar.setNeedPlayMessageListener((ogc) obj2);
        }
        oiaVar.e(accVar.e, false);
    }

    @Override // zbc
    public final boolean c(acc accVar, acc accVar2) {
        return accVar.d == accVar2.d && accVar.H == accVar2.H;
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        oia oiaVar = new oia(0, trbVar, context);
        oiaVar.setCheckForButtonPress(true);
        return oiaVar;
    }

    @Override // zbc
    public final boolean e(acc accVar, acc accVar2) {
        return accVar.d == accVar2.d && accVar.H == accVar2.H;
    }
}
