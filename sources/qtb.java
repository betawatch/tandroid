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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qtb extends t99 {
    public final Context c;
    public final /* synthetic */ stb d;

    public qtb(stb stbVar, Context context) {
        this.d = stbVar;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    @Override // aa9
    public final int b() {
        ArrayList arrayList = this.d.W0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // aa9
    public final int d(int i) {
        return 0;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        BlendMode blendMode;
        z38 z38Var = (z38) xa9Var.a;
        stb stbVar = this.d;
        z38Var.setPattern((TLRPC.TL_wallPaper) stbVar.W0.get(i));
        z38Var.getImageReceiver().p1 = new PorterDuffColorFilter(stbVar.l1, stbVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (stbVar.b == 1) {
                int C0 = brb.C0(brb.Ge);
                long j = stbVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = C0;
                }
            } else if (stbVar.D1 instanceof ezc) {
                i2 = stbVar.e1;
            }
            if (i2 == 0 || stbVar.n1 < 0.0f) {
                z38Var.getImageReceiver().P(null);
                return;
            }
            ImageReceiver imageReceiver = stbVar.z0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.P(blendMode);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        ptb ptbVar = new ptb(this);
        z38 z38Var = new z38(this.c);
        z38Var.H = new RectF();
        int i3 = aec.t0;
        z38Var.K = i3;
        z38Var.setRoundRadius(hm.L(6.0f));
        z38Var.V = i2;
        z38Var.U = ptbVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(z38Var, null);
        z38Var.I = radialProgress2;
        radialProgress2.p(hm.L(30.0f), hm.L(30.0f), hm.L(70.0f), hm.L(70.0f));
        z38Var.R = new Paint(3);
        z38Var.T = sr3.q(i3).k();
        z38Var.setOutlineProvider(new yj((byte) 7));
        z38Var.setClipToOutline(true);
        return new e99(z38Var);
    }
}
