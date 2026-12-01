// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class uma extends sb9 {
    public final Context c;
    public final /* synthetic */ eoa d;

    public uma(eoa eoaVar, Context context) {
        this.d = eoaVar;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        tna[] tnaVarArr = this.d.w1;
        return tnaVarArr[5].a.size() != 0 || tnaVarArr[5].g;
    }

    @Override // bc9
    public final int b() {
        tna[] tnaVarArr = this.d.w1;
        if (tnaVarArr[5].a.size() != 0 || tnaVarArr[5].g) {
            return tnaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // bc9
    public final long c(int i) {
        return i;
    }

    @Override // bc9
    public final int d(int i) {
        tna[] tnaVarArr = this.d.w1;
        return (tnaVarArr[5].a.size() != 0 || tnaVarArr[5].g) ? 12 : 11;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        if (yc9Var.f == 12) {
            eoa eoaVar = this.d;
            a87 a87Var = (a87) eoaVar.w1[5].a.get(i);
            TLRPC.Document F0 = a87Var.F0();
            if (F0 != null) {
                View view = yc9Var.a;
                if (view instanceof zx2) {
                    zx2 zx2Var = (zx2) view;
                    zx2Var.d(a87Var.k.date, a87Var, F0);
                    if (eoaVar.F1) {
                        zx2Var.c(eoaVar.c1[(a87.B0(a87Var.k) > eoaVar.m1 ? 1 : (a87.B0(a87Var.k) == eoaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(a87Var.e1()) >= 0, !eoaVar.e1);
                    } else {
                        zx2Var.c(false, !eoaVar.e1);
                    }
                }
            }
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        eoa eoaVar = this.d;
        ysb ysbVar = eoaVar.I1;
        Context context = this.c;
        if (i == 11) {
            bi G = eoa.G(5, eoaVar.m1, ysbVar, context);
            G.setLayoutParams(new kc9(-1, -1));
            return new db9(G);
        }
        zx2 zx2Var = new zx2(ysbVar, context, true);
        zx2Var.setCanPreviewGif(true);
        return new db9(zx2Var);
    }

    @Override // bc9
    public final void y(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof zx2) {
            ImageReceiver photoImage = ((zx2) view).getPhotoImage();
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
