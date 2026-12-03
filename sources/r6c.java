// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class r6c implements ta4, oic, pic {
    public final /* synthetic */ j7c a;

    public /* synthetic */ r6c(j7c j7cVar) {
        this.a = j7cVar;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        this.a.e();
    }

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        j7c j7cVar = this.a;
        boolean z = false;
        if (!j7cVar.K.k3 && !j7cVar.y.k3) {
            Object obj = cecVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = j7cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        cec cecVar = (cec) obj;
        j7c j7cVar = this.a;
        if (j7cVar.n) {
            jic jicVar = j7cVar.j0;
            if (jicVar != null) {
                jicVar.a(Long.valueOf(cecVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (cecVar.C == -2) {
            Runnable runnable = j7cVar.i0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        jic jicVar2 = j7cVar.h0;
        if (jicVar2 != null) {
            jicVar2.a(Integer.valueOf(cecVar.d), Boolean.FALSE);
        }
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
