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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class i3c extends ai9 {
    public final Context c;
    public final /* synthetic */ k3c d;

    public i3c(k3c k3cVar, Context context) {
        this.d = k3cVar;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    @Override // gi9
    public final int b() {
        ArrayList arrayList = this.d.W0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // gi9
    public final int d(int i) {
        return 0;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        BlendMode blendMode;
        zb8 zb8Var = (zb8) cj9Var.a;
        k3c k3cVar = this.d;
        zb8Var.setPattern((TLRPC.TL_wallPaper) k3cVar.W0.get(i));
        zb8Var.getImageReceiver().o1 = new PorterDuffColorFilter(k3cVar.l1, k3cVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (k3cVar.b == 1) {
                int C0 = p0c.C0(p0c.Ae);
                long j = k3cVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = C0;
                }
            } else if (k3cVar.D1 instanceof kad) {
                i2 = k3cVar.e1;
            }
            if (i2 == 0 || k3cVar.n1 < 0.0f) {
                zb8Var.getImageReceiver().O(null);
                return;
            }
            ImageReceiver imageReceiver = k3cVar.z0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.O(blendMode);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        h3c h3cVar = new h3c(this);
        zb8 zb8Var = new zb8(this.c);
        zb8Var.H = new RectF();
        int i3 = znc.t0;
        zb8Var.K = i3;
        zb8Var.setRoundRadius(bm.M(6.0f));
        zb8Var.V = i2;
        zb8Var.U = h3cVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(zb8Var, null);
        zb8Var.I = radialProgress2;
        radialProgress2.o(bm.M(30.0f), bm.M(30.0f), bm.M(70.0f), bm.M(70.0f));
        zb8Var.R = new Paint(3);
        zb8Var.T = ot3.q(i3).k();
        zb8Var.setOutlineProvider(new sj((byte) 7));
        zb8Var.setClipToOutline(true);
        return new lh9(zb8Var);
    }
}
