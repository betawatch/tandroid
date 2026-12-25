// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fkc implements fg4, axc, bxc {
    public final /* synthetic */ ykc a;

    public /* synthetic */ fkc(ykc ykcVar) {
        this.a = ykcVar;
    }

    @Override // bxc
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        ykc ykcVar = this.a;
        boolean z = false;
        if (!ykcVar.N.n3 && !ykcVar.y.n3) {
            Object obj = yrcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = ykcVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yrc yrcVar = (yrc) obj;
        ykc ykcVar = this.a;
        if (ykcVar.n) {
            vwc vwcVar = ykcVar.m0;
            if (vwcVar != null) {
                vwcVar.a(Long.valueOf(yrcVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (yrcVar.C == -2) {
            Runnable runnable = ykcVar.l0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        vwc vwcVar2 = ykcVar.k0;
        if (vwcVar2 != null) {
            vwcVar2.a(Integer.valueOf(yrcVar.d), Boolean.FALSE);
        }
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        this.a.e();
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }
}
