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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class svb extends tb9 {
    public final Context c;
    public final /* synthetic */ uvb d;

    public svb(uvb uvbVar, Context context) {
        this.d = uvbVar;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    @Override // cc9
    public final int b() {
        ArrayList arrayList = this.d.W0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // cc9
    public final int d(int i) {
        return 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        BlendMode blendMode;
        b68 b68Var = (b68) zc9Var.a;
        uvb uvbVar = this.d;
        b68Var.setPattern((TLRPC.TL_wallPaper) uvbVar.W0.get(i));
        b68Var.getImageReceiver().p1 = new PorterDuffColorFilter(uvbVar.l1, uvbVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (uvbVar.b == 1) {
                int C0 = etb.C0(etb.Ge);
                long j = uvbVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = C0;
                }
            } else if (uvbVar.D1 instanceof p1d) {
                i2 = uvbVar.e1;
            }
            if (i2 == 0 || uvbVar.n1 < 0.0f) {
                b68Var.getImageReceiver().P(null);
                return;
            }
            ImageReceiver imageReceiver = uvbVar.z0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.P(blendMode);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        rvb rvbVar = new rvb(this);
        b68 b68Var = new b68(this.c);
        b68Var.H = new RectF();
        int i3 = dgc.t0;
        b68Var.K = i3;
        b68Var.setRoundRadius(gl.M(6.0f));
        b68Var.V = i2;
        b68Var.U = rvbVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(b68Var, null);
        b68Var.I = radialProgress2;
        radialProgress2.p(gl.M(30.0f), gl.M(30.0f), gl.M(70.0f), gl.M(70.0f));
        b68Var.R = new Paint(3);
        b68Var.T = sr3.q(i3).k();
        b68Var.setOutlineProvider(new xi((byte) 7));
        b68Var.setClipToOutline(true);
        return new eb9(b68Var);
    }
}
