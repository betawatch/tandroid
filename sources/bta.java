// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bta extends ai9 {
    public final Context c;
    public final /* synthetic */ kua d;

    public bta(kua kuaVar, Context context) {
        this.d = kuaVar;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        zta[] ztaVarArr = this.d.f1;
        return ztaVarArr[5].a.size() != 0 || ztaVarArr[5].g;
    }

    @Override // gi9
    public final int b() {
        zta[] ztaVarArr = this.d.f1;
        if (ztaVarArr[5].a.size() != 0 || ztaVarArr[5].g) {
            return ztaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // gi9
    public final long c(int i) {
        return i;
    }

    @Override // gi9
    public final int d(int i) {
        zta[] ztaVarArr = this.d.f1;
        return (ztaVarArr[5].a.size() != 0 || ztaVarArr[5].g) ? 12 : 11;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        if (cj9Var.f == 12) {
            kua kuaVar = this.d;
            fc7 fc7Var = (fc7) kuaVar.f1[5].a.get(i);
            TLRPC.Document I0 = fc7Var.I0();
            if (I0 != null) {
                View view = cj9Var.a;
                if (view instanceof jz2) {
                    jz2 jz2Var = (jz2) view;
                    jz2Var.d(fc7Var.k.date, fc7Var, I0);
                    if (kuaVar.o1) {
                        jz2Var.c(kuaVar.P0[(fc7.E0(fc7Var.k) > kuaVar.Z0 ? 1 : (fc7.E0(fc7Var.k) == kuaVar.Z0 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(fc7Var.i1()) >= 0, !kuaVar.R0);
                    } else {
                        jz2Var.c(false, !kuaVar.R0);
                    }
                }
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        kua kuaVar = this.d;
        k0c k0cVar = kuaVar.r1;
        Context context = this.c;
        if (i == 11) {
            wi G = kua.G(5, kuaVar.Z0, k0cVar, context);
            G.setLayoutParams(new oi9(-1, -1));
            return new lh9(G);
        }
        jz2 jz2Var = new jz2(k0cVar, context, true);
        jz2Var.setCanPreviewGif(true);
        return new lh9(jz2Var);
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof jz2) {
            ImageReceiver photoImage = ((jz2) view).getPhotoImage();
            if (this.d.V[0].y == 5) {
                photoImage.u0 = true;
                photoImage.u0(false);
            } else {
                photoImage.u0 = false;
                photoImage.v0();
            }
        }
    }
}
