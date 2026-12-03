// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q6c implements sa4, nic, oic {
    public final /* synthetic */ i7c a;

    public /* synthetic */ q6c(i7c i7cVar) {
        this.a = i7cVar;
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        this.a.e();
    }

    @Override // oic
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        i7c i7cVar = this.a;
        boolean z = false;
        if (!i7cVar.K.k3 && !i7cVar.y.k3) {
            Object obj = becVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = i7cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        bec becVar = (bec) obj;
        i7c i7cVar = this.a;
        if (i7cVar.n) {
            iic iicVar = i7cVar.j0;
            if (iicVar != null) {
                iicVar.a(Long.valueOf(becVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (becVar.C == -2) {
            Runnable runnable = i7cVar.i0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        iic iicVar2 = i7cVar.h0;
        if (iicVar2 != null) {
            iicVar2.a(Integer.valueOf(becVar.d), Boolean.FALSE);
        }
    }

    @Override // sa4
    public final void G(float f, int i) {
    }
}
