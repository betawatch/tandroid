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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qvb extends sb9 {
    public final Context c;
    public final /* synthetic */ svb d;

    public qvb(svb svbVar, Context context) {
        this.d = svbVar;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    @Override // bc9
    public final int b() {
        ArrayList arrayList = this.d.W0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // bc9
    public final int d(int i) {
        return 0;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        BlendMode blendMode;
        z58 z58Var = (z58) yc9Var.a;
        svb svbVar = this.d;
        z58Var.setPattern((TLRPC.TL_wallPaper) svbVar.W0.get(i));
        z58Var.getImageReceiver().p1 = new PorterDuffColorFilter(svbVar.l1, svbVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (svbVar.b == 1) {
                int C0 = ctb.C0(ctb.Ge);
                long j = svbVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = C0;
                }
            } else if (svbVar.D1 instanceof o1d) {
                i2 = svbVar.e1;
            }
            if (i2 == 0 || svbVar.n1 < 0.0f) {
                z58Var.getImageReceiver().P(null);
                return;
            }
            ImageReceiver imageReceiver = svbVar.z0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.P(blendMode);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        pvb pvbVar = new pvb(this);
        z58 z58Var = new z58(this.c);
        z58Var.H = new RectF();
        int i3 = bgc.t0;
        z58Var.K = i3;
        z58Var.setRoundRadius(gl.M(6.0f));
        z58Var.V = i2;
        z58Var.U = pvbVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(z58Var, null);
        z58Var.I = radialProgress2;
        radialProgress2.p(gl.M(30.0f), gl.M(30.0f), gl.M(70.0f), gl.M(70.0f));
        z58Var.R = new Paint(3);
        z58Var.T = tr3.q(i3).k();
        z58Var.setOutlineProvider(new xi((byte) 7));
        z58Var.setClipToOutline(true);
        return new db9(z58Var);
    }
}
