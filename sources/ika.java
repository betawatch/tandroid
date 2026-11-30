// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ika extends k99 {
    public final Context c;
    public final /* synthetic */ sla d;

    public ika(sla slaVar, Context context) {
        this.d = slaVar;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        hla[] hlaVarArr = this.d.w1;
        return hlaVarArr[5].a.size() != 0 || hlaVarArr[5].g;
    }

    @Override // r99
    public final int b() {
        hla[] hlaVarArr = this.d.w1;
        if (hlaVarArr[5].a.size() != 0 || hlaVarArr[5].g) {
            return hlaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // r99
    public final long c(int i) {
        return i;
    }

    @Override // r99
    public final int d(int i) {
        hla[] hlaVarArr = this.d.w1;
        return (hlaVarArr[5].a.size() != 0 || hlaVarArr[5].g) ? 12 : 11;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        if (na9Var.f == 12) {
            sla slaVar = this.d;
            y57 y57Var = (y57) slaVar.w1[5].a.get(i);
            TLRPC.Document F0 = y57Var.F0();
            if (F0 != null) {
                View view = na9Var.a;
                if (view instanceof ex2) {
                    ex2 ex2Var = (ex2) view;
                    ex2Var.d(y57Var.k.date, y57Var, F0);
                    if (slaVar.F1) {
                        ex2Var.c(slaVar.c1[(y57.B0(y57Var.k) > slaVar.m1 ? 1 : (y57.B0(y57Var.k) == slaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(y57Var.e1()) >= 0, !slaVar.e1);
                    } else {
                        ex2Var.c(false, !slaVar.e1);
                    }
                }
            }
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        sla slaVar = this.d;
        kqb kqbVar = slaVar.I1;
        Context context = this.c;
        if (i == 11) {
            bi G = sla.G(5, slaVar.m1, kqbVar, context);
            G.setLayoutParams(new z99(-1, -1));
            return new v89(G);
        }
        ex2 ex2Var = new ex2(kqbVar, context, true);
        ex2Var.setCanPreviewGif(true);
        return new v89(ex2Var);
    }

    @Override // r99
    public final void y(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof ex2) {
            ImageReceiver photoImage = ((ex2) view).getPhotoImage();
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
