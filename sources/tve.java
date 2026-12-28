// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tve implements kc4, b8f, c8f {
    public final /* synthetic */ nwe a;

    public /* synthetic */ tve(nwe nweVar) {
        this.a = nweVar;
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        this.a.e();
    }

    @Override // c8f
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        nwe nweVar = this.a;
        boolean z = false;
        if (!nweVar.N.n3 && !nweVar.y.n3) {
            Object obj = d3fVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = nweVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        d3f d3fVar = (d3f) obj;
        nwe nweVar = this.a;
        if (nweVar.n) {
            w7f w7fVar = nweVar.m0;
            if (w7fVar != null) {
                w7fVar.a(Long.valueOf(d3fVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (d3fVar.C == -2) {
            Runnable runnable = nweVar.l0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        w7f w7fVar2 = nweVar.k0;
        if (w7fVar2 != null) {
            w7fVar2.a(Integer.valueOf(d3fVar.d), Boolean.FALSE);
        }
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }
}
