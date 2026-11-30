// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k3c implements b94, efc, ffc {
    public final /* synthetic */ c4c a;

    public /* synthetic */ k3c(c4c c4cVar) {
        this.a = c4cVar;
    }

    @Override // ffc
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        c4c c4cVar = this.a;
        boolean z = false;
        if (!c4cVar.K.k3 && !c4cVar.y.k3) {
            Object obj = tacVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = c4cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // efc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        tac tacVar = (tac) obj;
        c4c c4cVar = this.a;
        if (c4cVar.n) {
            zec zecVar = c4cVar.j0;
            if (zecVar != null) {
                zecVar.a(Long.valueOf(tacVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (tacVar.C == -2) {
            Runnable runnable = c4cVar.i0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        zec zecVar2 = c4cVar.h0;
        if (zecVar2 != null) {
            zecVar2.a(Integer.valueOf(tacVar.d), Boolean.FALSE);
        }
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        this.a.e();
    }

    @Override // b94
    public final void v0(float f, int i) {
    }
}
