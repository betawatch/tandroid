// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kza extends on9 {
    public final Context c;
    public final /* synthetic */ t0b d;

    public kza(t0b t0bVar, Context context) {
        this.d = t0bVar;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        i0b[] i0bVarArr = this.d.i1;
        return i0bVarArr[5].a.size() != 0 || i0bVarArr[5].g;
    }

    @Override // un9
    public final int b() {
        i0b[] i0bVarArr = this.d.i1;
        if (i0bVarArr[5].a.size() != 0 || i0bVarArr[5].g) {
            return i0bVarArr[5].a.size();
        }
        return 1;
    }

    @Override // un9
    public final long c(int i) {
        return i;
    }

    @Override // un9
    public final int d(int i) {
        i0b[] i0bVarArr = this.d.i1;
        return (i0bVarArr[5].a.size() != 0 || i0bVarArr[5].g) ? 12 : 11;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        if (qo9Var.f == 12) {
            t0b t0bVar = this.d;
            hh7 hh7Var = (hh7) t0bVar.i1[5].a.get(i);
            TLRPC.Document I0 = hh7Var.I0();
            if (I0 != null) {
                View view = qo9Var.a;
                if (view instanceof k13) {
                    k13 k13Var = (k13) view;
                    k13Var.d(hh7Var.k.date, hh7Var, I0);
                    if (t0bVar.r1) {
                        k13Var.c(t0bVar.S0[(hh7.E0(hh7Var.k) > t0bVar.c1 ? 1 : (hh7.E0(hh7Var.k) == t0bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(hh7Var.i1()) >= 0, !t0bVar.U0);
                    } else {
                        k13Var.c(false, !t0bVar.U0);
                    }
                }
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        t0b t0bVar = this.d;
        bqd bqdVar = t0bVar.u1;
        Context context = this.c;
        if (i == 11) {
            wj G = t0b.G(5, t0bVar.c1, bqdVar, context);
            G.setLayoutParams(new co9(-1, -1));
            return new zm9(G);
        }
        k13 k13Var = new k13(bqdVar, context, true);
        k13Var.setCanPreviewGif(true);
        return new zm9(k13Var);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        View view = qo9Var.a;
        if (view instanceof k13) {
            ImageReceiver photoImage = ((k13) view).getPhotoImage();
            if (this.d.b0[0].y == 5) {
                photoImage.x0 = true;
                photoImage.v0(false);
            } else {
                photoImage.x0 = false;
                photoImage.w0();
            }
        }
    }
}
