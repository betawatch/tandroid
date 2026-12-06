// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class epa extends be9 {
    public final Context c;
    public final /* synthetic */ oqa d;

    public epa(oqa oqaVar, Context context) {
        this.d = oqaVar;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        dqa[] dqaVarArr = this.d.w1;
        return dqaVarArr[5].a.size() != 0 || dqaVarArr[5].g;
    }

    @Override // ie9
    public final int b() {
        dqa[] dqaVarArr = this.d.w1;
        if (dqaVarArr[5].a.size() != 0 || dqaVarArr[5].g) {
            return dqaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // ie9
    public final long c(int i) {
        return i;
    }

    @Override // ie9
    public final int d(int i) {
        dqa[] dqaVarArr = this.d.w1;
        return (dqaVarArr[5].a.size() != 0 || dqaVarArr[5].g) ? 12 : 11;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        if (ef9Var.f == 12) {
            oqa oqaVar = this.d;
            k97 k97Var = (k97) oqaVar.w1[5].a.get(i);
            TLRPC.Document F0 = k97Var.F0();
            if (F0 != null) {
                View view = ef9Var.a;
                if (view instanceof xy2) {
                    xy2 xy2Var = (xy2) view;
                    xy2Var.d(k97Var.k.date, k97Var, F0);
                    if (oqaVar.F1) {
                        xy2Var.c(oqaVar.c1[(k97.B0(k97Var.k) > oqaVar.m1 ? 1 : (k97.B0(k97Var.k) == oqaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(k97Var.f1()) >= 0, !oqaVar.e1);
                    } else {
                        xy2Var.c(false, !oqaVar.e1);
                    }
                }
            }
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        oqa oqaVar = this.d;
        nvb nvbVar = oqaVar.I1;
        Context context = this.c;
        if (i == 11) {
            qi H = oqa.H(5, oqaVar.m1, nvbVar, context);
            H.setLayoutParams(new qe9(-1, -1));
            return new md9(H);
        }
        xy2 xy2Var = new xy2(nvbVar, context, true);
        xy2Var.setCanPreviewGif(true);
        return new md9(xy2Var);
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof xy2) {
            ImageReceiver photoImage = ((xy2) view).getPhotoImage();
            if (this.d.n0[0].F == 5) {
                photoImage.u0 = true;
                photoImage.w0(false);
            } else {
                photoImage.u0 = false;
                photoImage.x0();
            }
        }
    }
}
