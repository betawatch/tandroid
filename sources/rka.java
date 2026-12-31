// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rka extends qb9 {
    public final Context c;
    public final /* synthetic */ tla d;

    public rka(tla tlaVar, Context context) {
        this.d = tlaVar;
        this.c = context;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        kla[] klaVarArr = this.d.i1;
        return klaVarArr[5].a.size() != 0 || klaVarArr[5].g;
    }

    @Override // vb9
    public final int b() {
        kla[] klaVarArr = this.d.i1;
        if (klaVarArr[5].a.size() != 0 || klaVarArr[5].g) {
            return klaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // vb9
    public final long c(int i) {
        return i;
    }

    @Override // vb9
    public final int d(int i) {
        kla[] klaVarArr = this.d.i1;
        return (klaVarArr[5].a.size() != 0 || klaVarArr[5].g) ? 12 : 11;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        if (rc9Var.f == 12) {
            tla tlaVar = this.d;
            z77 z77Var = (z77) tlaVar.i1[5].a.get(i);
            TLRPC.Document I0 = z77Var.I0();
            if (I0 != null) {
                View view = rc9Var.a;
                if (view instanceof dx2) {
                    dx2 dx2Var = (dx2) view;
                    dx2Var.d(z77Var.k.date, z77Var, I0);
                    if (tlaVar.r1) {
                        dx2Var.c(tlaVar.S0[(z77.E0(z77Var.k) > tlaVar.c1 ? 1 : (z77.E0(z77Var.k) == tlaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(z77Var.j1()) >= 0, !tlaVar.U0);
                    } else {
                        dx2Var.c(false, !tlaVar.U0);
                    }
                }
            }
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        tla tlaVar = this.d;
        wue wueVar = tlaVar.u1;
        Context context = this.c;
        if (i == 11) {
            pj G = tla.G(5, tlaVar.c1, wueVar, context);
            G.setLayoutParams(new dc9(-1, -1));
            return new bb9(G);
        }
        dx2 dx2Var = new dx2(wueVar, context, true);
        dx2Var.setCanPreviewGif(true);
        return new bb9(dx2Var);
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        View view = rc9Var.a;
        if (view instanceof dx2) {
            ImageReceiver photoImage = ((dx2) view).getPhotoImage();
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
