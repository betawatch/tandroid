// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r4c implements d94, lgc, mgc {
    public final /* synthetic */ j5c a;

    public /* synthetic */ r4c(j5c j5cVar) {
        this.a = j5cVar;
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        this.a.e();
    }

    @Override // mgc
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        j5c j5cVar = this.a;
        boolean z = false;
        if (!j5cVar.K.k3 && !j5cVar.y.k3) {
            Object obj = accVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = j5cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        acc accVar = (acc) obj;
        j5c j5cVar = this.a;
        if (j5cVar.n) {
            ggc ggcVar = j5cVar.j0;
            if (ggcVar != null) {
                ggcVar.a(Long.valueOf(accVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (accVar.C == -2) {
            Runnable runnable = j5cVar.i0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        ggc ggcVar2 = j5cVar.h0;
        if (ggcVar2 != null) {
            ggcVar2.a(Integer.valueOf(accVar.d), Boolean.FALSE);
        }
    }

    @Override // d94
    public final void X(float f, int i) {
    }
}
