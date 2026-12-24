// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rdc implements nb4, aqc, bqc {
    public final /* synthetic */ kec a;

    public /* synthetic */ rdc(kec kecVar) {
        this.a = kecVar;
    }

    @Override // bqc
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        kec kecVar = this.a;
        boolean z = false;
        if (!kecVar.K.k3 && !kecVar.y.k3) {
            Object obj = ykcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = kecVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ykc ykcVar = (ykc) obj;
        kec kecVar = this.a;
        if (kecVar.n) {
            vpc vpcVar = kecVar.j0;
            if (vpcVar != null) {
                vpcVar.a(Long.valueOf(ykcVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (ykcVar.C == -2) {
            Runnable runnable = kecVar.i0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        vpc vpcVar2 = kecVar.h0;
        if (vpcVar2 != null) {
            vpcVar2.a(Integer.valueOf(ykcVar.d), Boolean.FALSE);
        }
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        this.a.e();
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
