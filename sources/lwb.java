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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class lwb extends lc9 {
    public final Context c;
    public final /* synthetic */ nwb d;

    public lwb(nwb nwbVar, Context context) {
        this.d = nwbVar;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override // sc9
    public final int b() {
        ArrayList arrayList = this.d.W0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // sc9
    public final int d(int i) {
        return 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        BlendMode blendMode;
        r68 r68Var = (r68) pd9Var.a;
        nwb nwbVar = this.d;
        r68Var.setPattern((TLRPC.TL_wallPaper) nwbVar.W0.get(i));
        r68Var.getImageReceiver().p1 = new PorterDuffColorFilter(nwbVar.l1, nwbVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (nwbVar.b == 1) {
                int C0 = xtb.C0(xtb.Ge);
                long j = nwbVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = C0;
                }
            } else if (nwbVar.D1 instanceof o2d) {
                i2 = nwbVar.e1;
            }
            if (i2 == 0 || nwbVar.n1 < 0.0f) {
                r68Var.getImageReceiver().P(null);
                return;
            }
            ImageReceiver imageReceiver = nwbVar.z0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.P(blendMode);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        kwb kwbVar = new kwb(this);
        r68 r68Var = new r68(this.c);
        r68Var.H = new RectF();
        int i3 = ygc.t0;
        r68Var.K = i3;
        r68Var.setRoundRadius(ol.M(6.0f));
        r68Var.V = i2;
        r68Var.U = kwbVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(r68Var, null);
        r68Var.I = radialProgress2;
        radialProgress2.p(ol.M(30.0f), ol.M(30.0f), ol.M(70.0f), ol.M(70.0f));
        r68Var.R = new Paint(3);
        r68Var.T = ms3.q(i3).k();
        r68Var.setOutlineProvider(new fj((byte) 7));
        r68Var.setClipToOutline(true);
        return new wb9(r68Var);
    }
}
