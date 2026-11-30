// default package

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.os.Build;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lub extends qa9 {
    public final Context c;
    public final /* synthetic */ nub d;

    public lub(nub nubVar, Context context) {
        this.d = nubVar;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    @Override // xa9
    public final int b() {
        ArrayList arrayList = this.d.W0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // xa9
    public final int d(int i) {
        return 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        BlendMode blendMode;
        w48 w48Var = (w48) ub9Var.a;
        nub nubVar = this.d;
        w48Var.setPattern((TLRPC.TL_wallPaper) nubVar.W0.get(i));
        w48Var.getImageReceiver().p1 = new PorterDuffColorFilter(nubVar.l1, nubVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (nubVar.b == 1) {
                int C0 = xrb.C0(xrb.Ge);
                long j = nubVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = C0;
                }
            } else if (nubVar.D1 instanceof l0d) {
                i2 = nubVar.e1;
            }
            if (i2 == 0 || nubVar.n1 < 0.0f) {
                w48Var.getImageReceiver().P(null);
                return;
            }
            ImageReceiver imageReceiver = nubVar.z0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.P(blendMode);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        kub kubVar = new kub(this);
        w48 w48Var = new w48(this.c);
        w48Var.H = new RectF();
        int i3 = wec.t0;
        w48Var.K = i3;
        w48Var.setRoundRadius(hl.M(6.0f));
        w48Var.V = i2;
        w48Var.U = kubVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(w48Var, null);
        w48Var.I = radialProgress2;
        radialProgress2.p(hl.M(30.0f), hl.M(30.0f), hl.M(70.0f), hl.M(70.0f));
        w48Var.R = new Paint(3);
        w48Var.T = yq3.q(i3).k();
        w48Var.setOutlineProvider(new yi((byte) 7));
        w48Var.setClipToOutline(true);
        return new ba9(w48Var);
    }
}
