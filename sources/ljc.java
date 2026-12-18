// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ljc implements df4, wvc, xvc {
    public final /* synthetic */ ekc a;

    public /* synthetic */ ljc(ekc ekcVar) {
        this.a = ekcVar;
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        this.a.e();
    }

    @Override // xvc
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        ekc ekcVar = this.a;
        boolean z = false;
        if (!ekcVar.N.o3 && !ekcVar.y.o3) {
            Object obj = zqcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = ekcVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zqc zqcVar = (zqc) obj;
        ekc ekcVar = this.a;
        if (ekcVar.n) {
            rvc rvcVar = ekcVar.m0;
            if (rvcVar != null) {
                rvcVar.a(Long.valueOf(zqcVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (zqcVar.C == -2) {
            Runnable runnable = ekcVar.l0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        rvc rvcVar2 = ekcVar.k0;
        if (rvcVar2 != null) {
            rvcVar2.a(Integer.valueOf(zqcVar.d), Boolean.FALSE);
        }
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
