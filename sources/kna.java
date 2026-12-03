// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class kna extends lc9 {
    public final Context c;
    public final /* synthetic */ uoa d;

    public kna(uoa uoaVar, Context context) {
        this.d = uoaVar;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        joa[] joaVarArr = this.d.w1;
        return joaVarArr[5].a.size() != 0 || joaVarArr[5].g;
    }

    @Override // sc9
    public final int b() {
        joa[] joaVarArr = this.d.w1;
        if (joaVarArr[5].a.size() != 0 || joaVarArr[5].g) {
            return joaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // sc9
    public final long c(int i) {
        return i;
    }

    @Override // sc9
    public final int d(int i) {
        joa[] joaVarArr = this.d.w1;
        return (joaVarArr[5].a.size() != 0 || joaVarArr[5].g) ? 12 : 11;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        if (pd9Var.f == 12) {
            uoa uoaVar = this.d;
            u87 u87Var = (u87) uoaVar.w1[5].a.get(i);
            TLRPC.Document F0 = u87Var.F0();
            if (F0 != null) {
                View view = pd9Var.a;
                if (view instanceof ty2) {
                    ty2 ty2Var = (ty2) view;
                    ty2Var.d(u87Var.k.date, u87Var, F0);
                    if (uoaVar.F1) {
                        ty2Var.c(uoaVar.c1[(u87.B0(u87Var.k) > uoaVar.m1 ? 1 : (u87.B0(u87Var.k) == uoaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(u87Var.f1()) >= 0, !uoaVar.e1);
                    } else {
                        ty2Var.c(false, !uoaVar.e1);
                    }
                }
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        uoa uoaVar = this.d;
        stb stbVar = uoaVar.I1;
        Context context = this.c;
        if (i == 11) {
            ki H = uoa.H(5, uoaVar.m1, stbVar, context);
            H.setLayoutParams(new bd9(-1, -1));
            return new wb9(H);
        }
        ty2 ty2Var = new ty2(stbVar, context, true);
        ty2Var.setCanPreviewGif(true);
        return new wb9(ty2Var);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof ty2) {
            ImageReceiver photoImage = ((ty2) view).getPhotoImage();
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
