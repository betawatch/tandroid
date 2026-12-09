// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f9c implements ab4, elc, flc {
    public final /* synthetic */ x9c a;

    public /* synthetic */ f9c(x9c x9cVar) {
        this.a = x9cVar;
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        sgc sgcVar = (sgc) obj;
        x9c x9cVar = this.a;
        if (x9cVar.n) {
            zkc zkcVar = x9cVar.j0;
            if (zkcVar != null) {
                zkcVar.a(Long.valueOf(sgcVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (sgcVar.C == -2) {
            Runnable runnable = x9cVar.i0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        zkc zkcVar2 = x9cVar.h0;
        if (zkcVar2 != null) {
            zkcVar2.a(Integer.valueOf(sgcVar.d), Boolean.FALSE);
        }
    }

    @Override // flc
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        x9c x9cVar = this.a;
        boolean z = false;
        if (!x9cVar.K.l3 && !x9cVar.y.l3) {
            Object obj = sgcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = x9cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        this.a.e();
    }

    @Override // ab4
    public final void D(float f, int i) {
    }
}
