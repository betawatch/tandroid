// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cbc implements qb4, anc, bnc {
    public final /* synthetic */ vbc a;

    public /* synthetic */ cbc(vbc vbcVar) {
        this.a = vbcVar;
    }

    @Override // bnc
    public final Boolean i(kic kicVar, View view, Integer num, Float f, Float f2) {
        vbc vbcVar = this.a;
        boolean z = false;
        if (!vbcVar.K.l3 && !vbcVar.y.l3) {
            Object obj = kicVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = vbcVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // anc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        kic kicVar = (kic) obj;
        vbc vbcVar = this.a;
        if (vbcVar.n) {
            vmc vmcVar = vbcVar.j0;
            if (vmcVar != null) {
                vmcVar.a(Long.valueOf(kicVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (kicVar.C == -2) {
            Runnable runnable = vbcVar.i0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        vmc vmcVar2 = vbcVar.h0;
        if (vmcVar2 != null) {
            vmcVar2.a(Integer.valueOf(kicVar.d), Boolean.FALSE);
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
