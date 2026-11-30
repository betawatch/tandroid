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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dtb extends k99 {
    public final Context c;
    public final /* synthetic */ ftb d;

    public dtb(ftb ftbVar, Context context) {
        this.d = ftbVar;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override // r99
    public final int b() {
        ArrayList arrayList = this.d.W0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // r99
    public final int d(int i) {
        return 0;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        BlendMode blendMode;
        p38 p38Var = (p38) na9Var.a;
        ftb ftbVar = this.d;
        p38Var.setPattern((TLRPC.TL_wallPaper) ftbVar.W0.get(i));
        p38Var.getImageReceiver().p1 = new PorterDuffColorFilter(ftbVar.l1, ftbVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (ftbVar.b == 1) {
                int C0 = pqb.C0(pqb.Ge);
                long j = ftbVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = C0;
                }
            } else if (ftbVar.D1 instanceof uyc) {
                i2 = ftbVar.e1;
            }
            if (i2 == 0 || ftbVar.n1 < 0.0f) {
                p38Var.getImageReceiver().P(null);
                return;
            }
            ImageReceiver imageReceiver = ftbVar.z0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.P(blendMode);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        ctb ctbVar = new ctb(this);
        p38 p38Var = new p38(this.c);
        p38Var.H = new RectF();
        int i3 = pdc.t0;
        p38Var.K = i3;
        p38Var.setRoundRadius(gl.M(6.0f));
        p38Var.V = i2;
        p38Var.U = ctbVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(p38Var, null);
        p38Var.I = radialProgress2;
        radialProgress2.p(gl.M(30.0f), gl.M(30.0f), gl.M(70.0f), gl.M(70.0f));
        p38Var.R = new Paint(3);
        p38Var.T = vq3.q(i3).k();
        p38Var.setOutlineProvider(new xi((byte) 7));
        p38Var.setClipToOutline(true);
        return new v89(p38Var);
    }
}
