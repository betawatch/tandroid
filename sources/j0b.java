// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class j0b extends no9 {
    public final Context c;
    public final /* synthetic */ s1b d;

    public j0b(s1b s1bVar, Context context) {
        this.d = s1bVar;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        h1b[] h1bVarArr = this.d.i1;
        return h1bVarArr[5].a.size() != 0 || h1bVarArr[5].g;
    }

    @Override // to9
    public final int b() {
        h1b[] h1bVarArr = this.d.i1;
        if (h1bVarArr[5].a.size() != 0 || h1bVarArr[5].g) {
            return h1bVarArr[5].a.size();
        }
        return 1;
    }

    @Override // to9
    public final long c(int i) {
        return i;
    }

    @Override // to9
    public final int d(int i) {
        h1b[] h1bVarArr = this.d.i1;
        return (h1bVarArr[5].a.size() != 0 || h1bVarArr[5].g) ? 12 : 11;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        if (pp9Var.f == 12) {
            s1b s1bVar = this.d;
            vh7 vh7Var = (vh7) s1bVar.i1[5].a.get(i);
            TLRPC.Document I0 = vh7Var.I0();
            if (I0 != null) {
                View view = pp9Var.a;
                if (view instanceof l13) {
                    l13 l13Var = (l13) view;
                    l13Var.d(vh7Var.k.date, vh7Var, I0);
                    if (s1bVar.r1) {
                        l13Var.c(s1bVar.S0[(vh7.E0(vh7Var.k) > s1bVar.c1 ? 1 : (vh7.E0(vh7Var.k) == s1bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(vh7Var.i1()) >= 0, !s1bVar.U0);
                    } else {
                        l13Var.c(false, !s1bVar.U0);
                    }
                }
            }
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        s1b s1bVar = this.d;
        krd krdVar = s1bVar.u1;
        Context context = this.c;
        if (i == 11) {
            wj G = s1b.G(5, s1bVar.c1, krdVar, context);
            G.setLayoutParams(new bp9(-1, -1));
            return new yn9(G);
        }
        l13 l13Var = new l13(krdVar, context, true);
        l13Var.setCanPreviewGif(true);
        return new yn9(l13Var);
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof l13) {
            ImageReceiver photoImage = ((l13) view).getPhotoImage();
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
