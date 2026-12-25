// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rza extends tn9 {
    public final Context c;
    public final /* synthetic */ a1b d;

    public rza(a1b a1bVar, Context context) {
        this.d = a1bVar;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        p0b[] p0bVarArr = this.d.i1;
        return p0bVarArr[5].a.size() != 0 || p0bVarArr[5].g;
    }

    @Override // zn9
    public final int b() {
        p0b[] p0bVarArr = this.d.i1;
        if (p0bVarArr[5].a.size() != 0 || p0bVarArr[5].g) {
            return p0bVarArr[5].a.size();
        }
        return 1;
    }

    @Override // zn9
    public final long c(int i) {
        return i;
    }

    @Override // zn9
    public final int d(int i) {
        p0b[] p0bVarArr = this.d.i1;
        return (p0bVarArr[5].a.size() != 0 || p0bVarArr[5].g) ? 12 : 11;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        if (vo9Var.f == 12) {
            a1b a1bVar = this.d;
            qh7 qh7Var = (qh7) a1bVar.i1[5].a.get(i);
            TLRPC.Document I0 = qh7Var.I0();
            if (I0 != null) {
                View view = vo9Var.a;
                if (view instanceof r13) {
                    r13 r13Var = (r13) view;
                    r13Var.d(qh7Var.k.date, qh7Var, I0);
                    if (a1bVar.r1) {
                        r13Var.c(a1bVar.S0[(qh7.E0(qh7Var.k) > a1bVar.c1 ? 1 : (qh7.E0(qh7Var.k) == a1bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(qh7Var.i1()) >= 0, !a1bVar.U0);
                    } else {
                        r13Var.c(false, !a1bVar.U0);
                    }
                }
            }
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        a1b a1bVar = this.d;
        z6c z6cVar = a1bVar.u1;
        Context context = this.c;
        if (i == 11) {
            xj G = a1b.G(5, a1bVar.c1, z6cVar, context);
            G.setLayoutParams(new ho9(-1, -1));
            return new en9(G);
        }
        r13 r13Var = new r13(z6cVar, context, true);
        r13Var.setCanPreviewGif(true);
        return new en9(r13Var);
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof r13) {
            ImageReceiver photoImage = ((r13) view).getPhotoImage();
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
