// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gra extends bh9 {
    public final Context c;
    public final /* synthetic */ nsa d;

    public gra(nsa nsaVar, Context context) {
        this.d = nsaVar;
        this.c = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        dsa[] dsaVarArr = this.d.i1;
        return dsaVarArr[5].a.size() != 0 || dsaVarArr[5].g;
    }

    @Override // gh9
    public final int b() {
        dsa[] dsaVarArr = this.d.i1;
        if (dsaVarArr[5].a.size() != 0 || dsaVarArr[5].g) {
            return dsaVarArr[5].a.size();
        }
        return 1;
    }

    @Override // gh9
    public final long c(int i) {
        return i;
    }

    @Override // gh9
    public final int d(int i) {
        dsa[] dsaVarArr = this.d.i1;
        return (dsaVarArr[5].a.size() != 0 || dsaVarArr[5].g) ? 12 : 11;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        if (ci9Var.f == 12) {
            nsa nsaVar = this.d;
            dc7 dc7Var = (dc7) nsaVar.i1[5].a.get(i);
            TLRPC.Document I0 = dc7Var.I0();
            if (I0 != null) {
                View view = ci9Var.a;
                if (view instanceof sy2) {
                    sy2 sy2Var = (sy2) view;
                    sy2Var.d(dc7Var.k.date, dc7Var, I0);
                    if (nsaVar.r1) {
                        sy2Var.c(nsaVar.S0[(dc7.E0(dc7Var.k) > nsaVar.c1 ? 1 : (dc7.E0(dc7Var.k) == nsaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(dc7Var.j1()) >= 0, !nsaVar.U0);
                    } else {
                        sy2Var.c(false, !nsaVar.U0);
                    }
                }
            }
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        nsa nsaVar = this.d;
        ule uleVar = nsaVar.u1;
        Context context = this.c;
        if (i == 11) {
            nj G = nsa.G(5, nsaVar.c1, uleVar, context);
            G.setLayoutParams(new oh9(-1, -1));
            return new mg9(G);
        }
        sy2 sy2Var = new sy2(uleVar, context, true);
        sy2Var.setCanPreviewGif(true);
        return new mg9(sy2Var);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof sy2) {
            ImageReceiver photoImage = ((sy2) view).getPhotoImage();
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
