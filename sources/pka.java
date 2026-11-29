// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pka extends t99 {
    public final Context c;
    public final /* synthetic */ zla d;

    public pka(zla zlaVar, Context context) {
        this.d = zlaVar;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        ola[] olaVarArr = this.d.w1;
        return olaVarArr[5].a.size() != 0 || olaVarArr[5].g;
    }

    @Override // aa9
    public final int b() {
        ola[] olaVarArr = this.d.w1;
        if (olaVarArr[5].a.size() != 0 || olaVarArr[5].g) {
            return olaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // aa9
    public final long c(int i) {
        return i;
    }

    @Override // aa9
    public final int d(int i) {
        ola[] olaVarArr = this.d.w1;
        return (olaVarArr[5].a.size() != 0 || olaVarArr[5].g) ? 12 : 11;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        if (xa9Var.f == 12) {
            zla zlaVar = this.d;
            s67 s67Var = (s67) zlaVar.w1[5].a.get(i);
            TLRPC.Document F0 = s67Var.F0();
            if (F0 != null) {
                View view = xa9Var.a;
                if (view instanceof by2) {
                    by2 by2Var = (by2) view;
                    by2Var.d(s67Var.k.date, s67Var, F0);
                    if (zlaVar.F1) {
                        by2Var.c(zlaVar.c1[(s67.B0(s67Var.k) > zlaVar.m1 ? 1 : (s67.B0(s67Var.k) == zlaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(s67Var.e1()) >= 0, !zlaVar.e1);
                    } else {
                        by2Var.c(false, !zlaVar.e1);
                    }
                }
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        zla zlaVar = this.d;
        wqb wqbVar = zlaVar.I1;
        Context context = this.c;
        if (i == 11) {
            cj G = zla.G(5, zlaVar.m1, wqbVar, context);
            G.setLayoutParams(new ja9(-1, -1));
            return new e99(G);
        }
        by2 by2Var = new by2(wqbVar, context, true);
        by2Var.setCanPreviewGif(true);
        return new e99(by2Var);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof by2) {
            ImageReceiver photoImage = ((by2) view).getPhotoImage();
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
