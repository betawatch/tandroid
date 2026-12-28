// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class npa extends jf9 {
    public final Context c;
    public final /* synthetic */ uqa d;

    public npa(uqa uqaVar, Context context) {
        this.d = uqaVar;
        this.c = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        kqa[] kqaVarArr = this.d.i1;
        return kqaVarArr[5].a.size() != 0 || kqaVarArr[5].g;
    }

    @Override // of9
    public final int b() {
        kqa[] kqaVarArr = this.d.i1;
        if (kqaVarArr[5].a.size() != 0 || kqaVarArr[5].g) {
            return kqaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // of9
    public final long c(int i) {
        return i;
    }

    @Override // of9
    public final int d(int i) {
        kqa[] kqaVarArr = this.d.i1;
        return (kqaVarArr[5].a.size() != 0 || kqaVarArr[5].g) ? 12 : 11;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        if (kg9Var.f == 12) {
            uqa uqaVar = this.d;
            xa7 xa7Var = (xa7) uqaVar.i1[5].a.get(i);
            TLRPC.Document I0 = xa7Var.I0();
            if (I0 != null) {
                View view = kg9Var.a;
                if (view instanceof qy2) {
                    qy2 qy2Var = (qy2) view;
                    qy2Var.d(xa7Var.k.date, xa7Var, I0);
                    if (uqaVar.r1) {
                        qy2Var.c(uqaVar.S0[(xa7.E0(xa7Var.k) > uqaVar.c1 ? 1 : (xa7.E0(xa7Var.k) == uqaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(xa7Var.j1()) >= 0, !uqaVar.U0);
                    } else {
                        qy2Var.c(false, !uqaVar.U0);
                    }
                }
            }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        uqa uqaVar = this.d;
        wie wieVar = uqaVar.u1;
        Context context = this.c;
        if (i == 11) {
            nj G = uqa.G(5, uqaVar.c1, wieVar, context);
            G.setLayoutParams(new wf9(-1, -1));
            return new ue9(G);
        }
        qy2 qy2Var = new qy2(wieVar, context, true);
        qy2Var.setCanPreviewGif(true);
        return new ue9(qy2Var);
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof qy2) {
            ImageReceiver photoImage = ((qy2) view).getPhotoImage();
            if (this.d.b0[0].y == 5) {
                photoImage.x0 = true;
                photoImage.u0(false);
            } else {
                photoImage.x0 = false;
                photoImage.v0();
            }
        }
    }
}
