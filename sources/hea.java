// default package

import android.os.Bundle;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yga b;

    public /* synthetic */ hea(yga ygaVar, byte b) {
        this.a = b;
        this.b = ygaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ifa ifaVar;
        byte b = this.a;
        int i = 0;
        byte b2 = 1;
        yga ygaVar = this.b;
        switch (b) {
            case 0:
                ygaVar.e2 = (int) ygaVar.G0.c(yga.l2);
                ygaVar.o();
                if (ygaVar.O != null) {
                    ygaVar.K1();
                }
                ega[] egaVarArr = ygaVar.b0;
                if (egaVarArr != null) {
                    int length = egaVarArr.length;
                    while (i < length) {
                        ega egaVar = egaVarArr[i];
                        if (egaVar != null) {
                            int paddingTop = egaVar.h.getPaddingTop();
                            ifa ifaVar2 = egaVar.h;
                            int paddingLeft = ifaVar2.getPaddingLeft();
                            int V = ygaVar.V(egaVar.y);
                            int paddingRight = egaVar.h.getPaddingRight();
                            ifa ifaVar3 = egaVar.h;
                            int U = ygaVar.U(ygaVar.z0());
                            ifaVar3.l3 = U;
                            ifaVar2.setPadding(paddingLeft, V, paddingRight, U);
                            pm.K(egaVar.h, new jea(egaVar, paddingTop - egaVar.h.getPaddingTop(), b2));
                        }
                        i++;
                    }
                    return;
                }
                return;
            case 1:
                ygaVar.setVisibleHeight(ygaVar.D1);
                return;
            case 2:
                sk.P(ygaVar.getContext(), ygaVar.k1, ygaVar.u1, new iea(ygaVar));
                return;
            case 3:
                Bundle h = s98.h(2, TeXSymbolParser.TYPE_ATTR);
                h.putLong("dialog_id", -ygaVar.W0.id);
                do6 do6Var = new do6(h, null);
                do6Var.c = ygaVar.W0;
                ygaVar.k1.presentFragment(do6Var);
                return;
            case 4:
                e eVar = ygaVar.k1;
                e9b D = e9b.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j = ygaVar.c1;
                String currentLang = ygaVar.N.getCurrentLang();
                D.z0 = j;
                D.A0 = currentLang;
                D.R(null);
                D.z0 = j;
                D.A0 = currentLang;
                return;
            case 5:
                ygaVar.N.f();
                return;
            case 6:
                bfa bfaVar = ygaVar.N;
                if (bfaVar.d()) {
                    bfaVar.h();
                    return;
                } else {
                    bfaVar.f();
                    return;
                }
            case 7:
                bfa bfaVar2 = ygaVar.N;
                bfaVar2.b(bfaVar2.getCurrentLang());
                return;
            case 8:
                e eVar2 = ygaVar.k1;
                eVar2.getMessagesController().g5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new ku1(bundle), true);
                return;
            case 9:
                e eVar3 = ygaVar.k1;
                try {
                    ut6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = ut6.X1;
                    mediaDataController.A0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
            case 10:
                e eVar4 = ygaVar.k1;
                w8d f = eVar4.getUserConfig().f();
                sk.r(eVar4, false, null, f, false, true, false, true, new qo9((Object) ygaVar, (Object) f, (byte) 9));
                return;
            case 11:
                cfa cfaVar = ygaVar.O;
                cfaVar.getClass();
                cfaVar.i(new fv8(cfaVar, (byte) 1), null);
                return;
            case 12:
                ygaVar.O.setReordering(true);
                return;
            case 13:
                break;
            case 14:
                ygaVar.s1(false);
                sja sjaVar = ygaVar.f;
                if (sjaVar != null) {
                    sjaVar.y(true);
                } else {
                    ygaVar.e.t(true);
                }
                ygaVar.T0 = 0;
                return;
            default:
                ygaVar.k0();
                return;
        }
        while (true) {
            ega[] egaVarArr2 = ygaVar.b0;
            if (i >= egaVarArr2.length) {
                ygaVar.H1();
                return;
            }
            ega egaVar2 = egaVarArr2[i];
            if (egaVar2 != null && (ifaVar = egaVar2.h) != null && ifaVar.g0()) {
                return;
            } else {
                i++;
            }
        }
    }
}
