// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rac implements nb4, omc, pmc {
    public final /* synthetic */ kbc a;

    public /* synthetic */ rac(kbc kbcVar) {
        this.a = kbcVar;
    }

    @Override // pmc
    public final Boolean i(zhc zhcVar, View view, Integer num, Float f, Float f2) {
        kbc kbcVar = this.a;
        boolean z = false;
        if (!kbcVar.K.l3 && !kbcVar.y.l3) {
            Object obj = zhcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = kbcVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zhc zhcVar = (zhc) obj;
        kbc kbcVar = this.a;
        if (kbcVar.n) {
            jmc jmcVar = kbcVar.j0;
            if (jmcVar != null) {
                jmcVar.a(Long.valueOf(zhcVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (zhcVar.C == -2) {
            Runnable runnable = kbcVar.i0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        jmc jmcVar2 = kbcVar.h0;
        if (jmcVar2 != null) {
            jmcVar2.a(Integer.valueOf(zhcVar.d), Boolean.FALSE);
        }
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        this.a.e();
    }

    @Override // nb4
    public final void F(float f, int i) {
    }
}
