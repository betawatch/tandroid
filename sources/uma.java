// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class uma extends tb9 {
    public final Context c;
    public final /* synthetic */ foa d;

    public uma(foa foaVar, Context context) {
        this.d = foaVar;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        una[] unaVarArr = this.d.w1;
        return unaVarArr[5].a.size() != 0 || unaVarArr[5].g;
    }

    @Override // cc9
    public final int b() {
        una[] unaVarArr = this.d.w1;
        if (unaVarArr[5].a.size() != 0 || unaVarArr[5].g) {
            return unaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // cc9
    public final long c(int i) {
        return i;
    }

    @Override // cc9
    public final int d(int i) {
        una[] unaVarArr = this.d.w1;
        return (unaVarArr[5].a.size() != 0 || unaVarArr[5].g) ? 12 : 11;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        if (zc9Var.f == 12) {
            foa foaVar = this.d;
            z77 z77Var = (z77) foaVar.w1[5].a.get(i);
            TLRPC.Document F0 = z77Var.F0();
            if (F0 != null) {
                View view = zc9Var.a;
                if (view instanceof zx2) {
                    zx2 zx2Var = (zx2) view;
                    zx2Var.d(z77Var.k.date, z77Var, F0);
                    if (foaVar.F1) {
                        zx2Var.c(foaVar.c1[(z77.B0(z77Var.k) > foaVar.m1 ? 1 : (z77.B0(z77Var.k) == foaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(z77Var.e1()) >= 0, !foaVar.e1);
                    } else {
                        zx2Var.c(false, !foaVar.e1);
                    }
                }
            }
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        foa foaVar = this.d;
        atb atbVar = foaVar.I1;
        Context context = this.c;
        if (i == 11) {
            bi G = foa.G(5, foaVar.m1, atbVar, context);
            G.setLayoutParams(new lc9(-1, -1));
            return new eb9(G);
        }
        zx2 zx2Var = new zx2(atbVar, context, true);
        zx2Var.setCanPreviewGif(true);
        return new eb9(zx2Var);
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
        View view = zc9Var.a;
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
