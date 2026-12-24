// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r0b extends to9 {
    public final Context c;
    public final /* synthetic */ a2b d;

    public r0b(a2b a2bVar, Context context) {
        this.d = a2bVar;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        p1b[] p1bVarArr = this.d.i1;
        return p1bVarArr[5].a.size() != 0 || p1bVarArr[5].g;
    }

    @Override // zo9
    public final int b() {
        p1b[] p1bVarArr = this.d.i1;
        if (p1bVarArr[5].a.size() != 0 || p1bVarArr[5].g) {
            return p1bVarArr[5].a.size();
        }
        return 1;
    }

    @Override // zo9
    public final long c(int i) {
        return i;
    }

    @Override // zo9
    public final int d(int i) {
        p1b[] p1bVarArr = this.d.i1;
        return (p1bVarArr[5].a.size() != 0 || p1bVarArr[5].g) ? 12 : 11;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        if (vp9Var.f == 12) {
            a2b a2bVar = this.d;
            fi7 fi7Var = (fi7) a2bVar.i1[5].a.get(i);
            TLRPC.Document I0 = fi7Var.I0();
            if (I0 != null) {
                View view = vp9Var.a;
                if (view instanceof t13) {
                    t13 t13Var = (t13) view;
                    t13Var.d(fi7Var.k.date, fi7Var, I0);
                    if (a2bVar.r1) {
                        t13Var.c(a2bVar.S0[(fi7.E0(fi7Var.k) > a2bVar.c1 ? 1 : (fi7.E0(fi7Var.k) == a2bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(fi7Var.i1()) >= 0, !a2bVar.U0);
                    } else {
                        t13Var.c(false, !a2bVar.U0);
                    }
                }
            }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        a2b a2bVar = this.d;
        h8c h8cVar = a2bVar.u1;
        Context context = this.c;
        if (i == 11) {
            xj G = a2b.G(5, a2bVar.c1, h8cVar, context);
            G.setLayoutParams(new hp9(-1, -1));
            return new eo9(G);
        }
        t13 t13Var = new t13(h8cVar, context, true);
        t13Var.setCanPreviewGif(true);
        return new eo9(t13Var);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof t13) {
            ImageReceiver photoImage = ((t13) view).getPhotoImage();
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
