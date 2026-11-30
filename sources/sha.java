// default package

import android.os.Bundle;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sha implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sla b;

    public /* synthetic */ sha(sla slaVar, byte b) {
        this.a = b;
        this.b = slaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sla slaVar = this.b;
        switch (b) {
            case 0:
                slaVar.p2 = (int) slaVar.S0.c(sla.v2);
                slaVar.n();
                if (slaVar.b0 != null) {
                    slaVar.F1();
                }
                nka[] nkaVarArr = slaVar.n0;
                if (nkaVarArr != null) {
                    for (nka nkaVar : nkaVarArr) {
                        if (nkaVar != null) {
                            int paddingTop = nkaVar.h.getPaddingTop();
                            xia xiaVar = nkaVar.h;
                            int paddingLeft = xiaVar.getPaddingLeft();
                            int T = slaVar.T(nkaVar.F);
                            int paddingRight = nkaVar.h.getPaddingRight();
                            xia xiaVar2 = nkaVar.h;
                            int S = slaVar.S(slaVar.s0());
                            xiaVar2.i3 = S;
                            xiaVar.setPadding(paddingLeft, T, paddingRight, S);
                            gl.K(nkaVar.h, new vha(nkaVar, paddingTop - nkaVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    break;
                }
                break;
            case 1:
                ij.P(slaVar.getContext(), slaVar.y1, slaVar.I1, new tha(slaVar));
                break;
            case 2:
                Bundle j = uv6.j(2, TeXSymbolParser.TYPE_ATTR);
                j.putLong("dialog_id", -slaVar.g1.id);
                jn6 jn6Var = new jn6(j, null);
                jn6Var.c = slaVar.g1;
                slaVar.y1.presentFragment(jn6Var);
                break;
            case 3:
                e eVar = slaVar.y1;
                jeb D = jeb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = slaVar.m1;
                String currentLang = slaVar.a0.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                break;
            case 4:
                slaVar.a0.f();
                break;
            case 5:
                oia oiaVar = slaVar.a0;
                if (oiaVar.d()) {
                    oiaVar.h();
                    break;
                } else {
                    oiaVar.f();
                    break;
                }
            case 6:
                oia oiaVar2 = slaVar.a0;
                oiaVar2.b(oiaVar2.getCurrentLang());
                break;
            case 7:
                e eVar2 = slaVar.y1;
                eVar2.getMessagesController().b5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new cv1(bundle), true);
                break;
            case 8:
                e eVar3 = slaVar.y1;
                try {
                    ot6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = ot6.U1;
                    mediaDataController.z0(e, 0, null);
                    break;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 9:
                e eVar4 = slaVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                ij.r(eVar4, false, null, f, false, true, false, true, new kz9(slaVar, f, (byte) 5));
                break;
            case 10:
                pia piaVar = slaVar.b0;
                piaVar.getClass();
                piaVar.h(new pv8(piaVar, (byte) 1), null);
                break;
            case 11:
                slaVar.b0.setReordering(true);
                break;
            case 12:
                if (!slaVar.n0()) {
                    slaVar.C1();
                    break;
                }
                break;
            case 13:
                slaVar.l1(false);
                vna vnaVar = slaVar.I;
                if (vnaVar != null) {
                    vnaVar.o(true);
                } else {
                    slaVar.H.o(true);
                }
                slaVar.d1 = 0;
                break;
            default:
                slaVar.g0();
                break;
        }
    }
}
