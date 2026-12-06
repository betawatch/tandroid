// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class l8c implements wa4, kkc, lkc {
    public final /* synthetic */ d9c a;

    public /* synthetic */ l8c(d9c d9cVar) {
        this.a = d9cVar;
    }

    @Override // lkc
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        d9c d9cVar = this.a;
        boolean z = false;
        if (!d9cVar.K.l3 && !d9cVar.y.l3) {
            Object obj = yfcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = d9cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yfc yfcVar = (yfc) obj;
        d9c d9cVar = this.a;
        if (d9cVar.n) {
            fkc fkcVar = d9cVar.j0;
            if (fkcVar != null) {
                fkcVar.a(Long.valueOf(yfcVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (yfcVar.C == -2) {
            Runnable runnable = d9cVar.i0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        fkc fkcVar2 = d9cVar.h0;
        if (fkcVar2 != null) {
            fkcVar2.a(Integer.valueOf(yfcVar.d), Boolean.FALSE);
        }
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        this.a.e();
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
