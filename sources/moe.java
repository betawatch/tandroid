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
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class moe extends bh9 {
    public final Context c;
    public final /* synthetic */ ooe d;

    public moe(ooe ooeVar, Context context) {
        this.d = ooeVar;
        this.c = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    @Override // gh9
    public final int b() {
        ArrayList arrayList = this.d.Z0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // gh9
    public final int d(int i) {
        return 0;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        BlendMode blendMode;
        cc8 cc8Var = (cc8) ci9Var.a;
        ooe ooeVar = this.d;
        cc8Var.setPattern((q4d) ooeVar.Z0.get(i));
        cc8Var.getImageReceiver().r1 = new PorterDuffColorFilter(ooeVar.o1, ooeVar.x1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (ooeVar.b == 1) {
                int C0 = yle.C0(yle.Ae);
                long j = ooeVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = C0;
                }
            } else if (ooeVar.G1 instanceof mxf) {
                i2 = ooeVar.h1;
            }
            if (i2 == 0 || ooeVar.q1 < 0.0f) {
                cc8Var.getImageReceiver().O(null);
                return;
            }
            ImageReceiver imageReceiver = ooeVar.C0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.O(blendMode);
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.M1;
        h39 h39Var = new h39(this, (byte) 20);
        cc8 cc8Var = new cc8(this.c);
        cc8Var.K = new RectF();
        int i3 = t9f.w0;
        cc8Var.N = i3;
        cc8Var.setRoundRadius(nm.M(6.0f));
        cc8Var.b0 = i2;
        cc8Var.a0 = h39Var;
        RadialProgress2 radialProgress2 = new RadialProgress2(cc8Var, null);
        cc8Var.L = radialProgress2;
        radialProgress2.o(nm.M(30.0f), nm.M(30.0f), nm.M(70.0f), nm.M(70.0f));
        cc8Var.U = new Paint(3);
        cc8Var.W = bu3.q(i3).k();
        cc8Var.setOutlineProvider(new hk((byte) 6));
        cc8Var.setClipToOutline(true);
        return new mg9(cc8Var);
    }
}
