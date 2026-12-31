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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ixe extends qb9 {
    public final Context c;
    public final /* synthetic */ kxe d;

    public ixe(kxe kxeVar, Context context) {
        this.d = kxeVar;
        this.c = context;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    @Override // vb9
    public final int b() {
        ArrayList arrayList = this.d.Z0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // vb9
    public final int d(int i) {
        return 0;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        BlendMode blendMode;
        m78 m78Var = (m78) rc9Var.a;
        kxe kxeVar = this.d;
        m78Var.setPattern((mbd) kxeVar.Z0.get(i));
        m78Var.getImageReceiver().r1 = new PorterDuffColorFilter(kxeVar.o1, kxeVar.x1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (kxeVar.b == 1) {
                int C0 = ave.C0(ave.Ae);
                long j = kxeVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = C0;
                }
            } else if (kxeVar.G1 instanceof g5g) {
                i2 = kxeVar.h1;
            }
            if (i2 == 0 || kxeVar.q1 < 0.0f) {
                m78Var.getImageReceiver().O(null);
                return;
            }
            ImageReceiver imageReceiver = kxeVar.C0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.O(blendMode);
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.M1;
        je8 je8Var = new je8(this, (byte) 26);
        m78 m78Var = new m78(this.c);
        m78Var.K = new RectF();
        int i3 = zhf.w0;
        m78Var.N = i3;
        m78Var.setRoundRadius(pm.M(6.0f));
        m78Var.b0 = i2;
        m78Var.a0 = je8Var;
        RadialProgress2 radialProgress2 = new RadialProgress2(m78Var, null);
        m78Var.L = radialProgress2;
        radialProgress2.o(pm.M(30.0f), pm.M(30.0f), pm.M(70.0f), pm.M(70.0f));
        m78Var.U = new Paint(3);
        m78Var.W = ls3.q(i3).k();
        m78Var.setOutlineProvider(new jk((byte) 6));
        m78Var.setClipToOutline(true);
        return new bb9(m78Var);
    }
}
