// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class plc implements hg4, iyc, jyc {
    public final /* synthetic */ imc a;

    public /* synthetic */ plc(imc imcVar) {
        this.a = imcVar;
    }

    @Override // jyc
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        imc imcVar = this.a;
        boolean z = false;
        if (!imcVar.N.n3 && !imcVar.y.n3) {
            Object obj = htcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = imcVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        htc htcVar = (htc) obj;
        imc imcVar = this.a;
        if (imcVar.n) {
            dyc dycVar = imcVar.m0;
            if (dycVar != null) {
                dycVar.a(Long.valueOf(htcVar.C), Boolean.FALSE);
                return;
            }
            return;
        }
        if (htcVar.C == -2) {
            Runnable runnable = imcVar.l0;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        dyc dycVar2 = imcVar.k0;
        if (dycVar2 != null) {
            dycVar2.a(Integer.valueOf(htcVar.d), Boolean.FALSE);
        }
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        this.a.e();
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
