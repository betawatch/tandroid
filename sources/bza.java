// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bza extends an9 {
    public final Context c;
    public final /* synthetic */ m0b d;

    public bza(m0b m0bVar, Context context) {
        this.d = m0bVar;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        b0b[] b0bVarArr = this.d.g1;
        return b0bVarArr[5].a.size() != 0 || b0bVarArr[5].g;
    }

    @Override // gn9
    public final int b() {
        b0b[] b0bVarArr = this.d.g1;
        if (b0bVarArr[5].a.size() != 0 || b0bVarArr[5].g) {
            return b0bVarArr[5].a.size();
        }
        return 1;
    }

    @Override // gn9
    public final long c(int i) {
        return i;
    }

    @Override // gn9
    public final int d(int i) {
        b0b[] b0bVarArr = this.d.g1;
        return (b0bVarArr[5].a.size() != 0 || b0bVarArr[5].g) ? 12 : 11;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        if (co9Var.f == 12) {
            m0b m0bVar = this.d;
            ug7 ug7Var = (ug7) m0bVar.g1[5].a.get(i);
            TLRPC.Document F0 = ug7Var.F0();
            if (F0 != null) {
                View view = co9Var.a;
                if (view instanceof r03) {
                    r03 r03Var = (r03) view;
                    r03Var.d(ug7Var.k.date, ug7Var, F0);
                    if (m0bVar.p1) {
                        r03Var.c(m0bVar.Q0[(ug7.B0(ug7Var.k) > m0bVar.a1 ? 1 : (ug7.B0(ug7Var.k) == m0bVar.a1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ug7Var.f1()) >= 0, !m0bVar.S0);
                    } else {
                        r03Var.c(false, !m0bVar.S0);
                    }
                }
            }
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        m0b m0bVar = this.d;
        f6c f6cVar = m0bVar.s1;
        Context context = this.c;
        if (i == 11) {
            xi G = m0b.G(5, m0bVar.a1, f6cVar, context);
            G.setLayoutParams(new on9(-1, -1));
            return new lm9(G);
        }
        r03 r03Var = new r03(f6cVar, context, true);
        r03Var.setCanPreviewGif(true);
        return new lm9(r03Var);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof r03) {
            ImageReceiver photoImage = ((r03) view).getPhotoImage();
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
