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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kwb extends kc9 {
    public final Context c;
    public final /* synthetic */ mwb d;

    public kwb(mwb mwbVar, Context context) {
        this.d = mwbVar;
        this.c = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return false;
    }

    @Override // rc9
    public final int b() {
        ArrayList arrayList = this.d.W0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // rc9
    public final int d(int i) {
        return 0;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        BlendMode blendMode;
        q68 q68Var = (q68) od9Var.a;
        mwb mwbVar = this.d;
        q68Var.setPattern((TLRPC.TL_wallPaper) mwbVar.W0.get(i));
        q68Var.getImageReceiver().p1 = new PorterDuffColorFilter(mwbVar.l1, mwbVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (mwbVar.b == 1) {
                int C0 = wtb.C0(wtb.Ge);
                long j = mwbVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = C0;
                }
            } else if (mwbVar.D1 instanceof n2d) {
                i2 = mwbVar.e1;
            }
            if (i2 == 0 || mwbVar.n1 < 0.0f) {
                q68Var.getImageReceiver().P(null);
                return;
            }
            ImageReceiver imageReceiver = mwbVar.z0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.P(blendMode);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        jwb jwbVar = new jwb(this);
        q68 q68Var = new q68(this.c);
        q68Var.H = new RectF();
        int i3 = xgc.t0;
        q68Var.K = i3;
        q68Var.setRoundRadius(ol.M(6.0f));
        q68Var.V = i2;
        q68Var.U = jwbVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(q68Var, null);
        q68Var.I = radialProgress2;
        radialProgress2.p(ol.M(30.0f), ol.M(30.0f), ol.M(70.0f), ol.M(70.0f));
        q68Var.R = new Paint(3);
        q68Var.T = ms3.q(i3).k();
        q68Var.setOutlineProvider(new fj((byte) 7));
        q68Var.setClipToOutline(true);
        return new vb9(q68Var);
    }
}
