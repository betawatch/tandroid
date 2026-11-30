// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ola extends qa9 {
    public final Context c;
    public final /* synthetic */ yma d;

    public ola(yma ymaVar, Context context) {
        this.d = ymaVar;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        nma[] nmaVarArr = this.d.w1;
        return nmaVarArr[5].a.size() != 0 || nmaVarArr[5].g;
    }

    @Override // xa9
    public final int b() {
        nma[] nmaVarArr = this.d.w1;
        if (nmaVarArr[5].a.size() != 0 || nmaVarArr[5].g) {
            return nmaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // xa9
    public final long c(int i) {
        return i;
    }

    @Override // xa9
    public final int d(int i) {
        nma[] nmaVarArr = this.d.w1;
        return (nmaVarArr[5].a.size() != 0 || nmaVarArr[5].g) ? 12 : 11;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        if (ub9Var.f == 12) {
            yma ymaVar = this.d;
            a77 a77Var = (a77) ymaVar.w1[5].a.get(i);
            TLRPC.Document F0 = a77Var.F0();
            if (F0 != null) {
                View view = ub9Var.a;
                if (view instanceof gx2) {
                    gx2 gx2Var = (gx2) view;
                    gx2Var.d(a77Var.k.date, a77Var, F0);
                    if (ymaVar.F1) {
                        gx2Var.c(ymaVar.c1[(a77.B0(a77Var.k) > ymaVar.m1 ? 1 : (a77.B0(a77Var.k) == ymaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(a77Var.e1()) >= 0, !ymaVar.e1);
                    } else {
                        gx2Var.c(false, !ymaVar.e1);
                    }
                }
            }
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        yma ymaVar = this.d;
        trb trbVar = ymaVar.I1;
        Context context = this.c;
        if (i == 11) {
            ci G = yma.G(5, ymaVar.m1, trbVar, context);
            G.setLayoutParams(new gb9(-1, -1));
            return new ba9(G);
        }
        gx2 gx2Var = new gx2(trbVar, context, true);
        gx2Var.setCanPreviewGif(true);
        return new ba9(gx2Var);
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof gx2) {
            ImageReceiver photoImage = ((gx2) view).getPhotoImage();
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
