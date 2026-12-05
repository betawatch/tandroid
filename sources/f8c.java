// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f8c implements sa4, dkc, ekc {
    public final /* synthetic */ x8c a;

    public /* synthetic */ f8c(x8c x8cVar) {
        this.a = x8cVar;
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        this.a.e();
    }

    @Override // ekc
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        x8c x8cVar = this.a;
        boolean z = false;
        if (!x8cVar.K.k3 && !x8cVar.y.k3) {
            Object obj = rfcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = x8cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        rfc rfcVar = (rfc) obj;
        x8c x8cVar = this.a;
        if (x8cVar.n) {
            yjc yjcVar = x8cVar.j0;
            if (yjcVar != null) {
                yjcVar.a(Long.valueOf(rfcVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (rfcVar.C == -2) {
            Runnable runnable = x8cVar.i0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        yjc yjcVar2 = x8cVar.h0;
        if (yjcVar2 != null) {
            yjcVar2.a(Integer.valueOf(rfcVar.d), Boolean.FALSE);
        }
    }

    @Override // sa4
    public final void J(float f, int i) {
    }
}
