// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class abc implements qb4, xmc, ymc {
    public final /* synthetic */ tbc a;

    public /* synthetic */ abc(tbc tbcVar) {
        this.a = tbcVar;
    }

    @Override // ymc
    public final Boolean i(iic iicVar, View view, Integer num, Float f, Float f2) {
        tbc tbcVar = this.a;
        boolean z = false;
        if (!tbcVar.K.l3 && !tbcVar.y.l3) {
            Object obj = iicVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = tbcVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        iic iicVar = (iic) obj;
        tbc tbcVar = this.a;
        if (tbcVar.n) {
            smc smcVar = tbcVar.j0;
            if (smcVar != null) {
                smcVar.a(Long.valueOf(iicVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (iicVar.C == -2) {
            Runnable runnable = tbcVar.i0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        smc smcVar2 = tbcVar.h0;
        if (smcVar2 != null) {
            smcVar2.a(Integer.valueOf(iicVar.d), Boolean.FALSE);
        }
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        this.a.e();
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}
