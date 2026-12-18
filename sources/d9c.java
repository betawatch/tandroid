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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d9c extends an9 {
    public final Context c;
    public final /* synthetic */ f9c d;

    public d9c(f9c f9cVar, Context context) {
        this.d = f9cVar;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return false;
    }

    @Override // gn9
    public final int b() {
        ArrayList arrayList = this.d.Z0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // gn9
    public final int d(int i) {
        return 0;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        BlendMode blendMode;
        bh8 bh8Var = (bh8) co9Var.a;
        f9c f9cVar = this.d;
        bh8Var.setPattern((TLRPC.TL_wallPaper) f9cVar.Z0.get(i));
        bh8Var.getImageReceiver().r1 = new PorterDuffColorFilter(f9cVar.o1, f9cVar.x1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (f9cVar.b == 1) {
                int B0 = j6c.B0(j6c.Ae);
                long j = f9cVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = B0;
                }
            } else if (f9cVar.G1 instanceof lhd) {
                i2 = f9cVar.h1;
            }
            if (i2 == 0 || f9cVar.q1 < 0.0f) {
                bh8Var.getImageReceiver().O(null);
                return;
            }
            ImageReceiver imageReceiver = f9cVar.C0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.O(blendMode);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.M1;
        c9c c9cVar = new c9c(this);
        bh8 bh8Var = new bh8(this.c);
        bh8Var.K = new RectF();
        int i3 = ztc.w0;
        bh8Var.N = i3;
        bh8Var.setRoundRadius(cm.M(6.0f));
        bh8Var.b0 = i2;
        bh8Var.a0 = c9cVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(bh8Var, null);
        bh8Var.L = radialProgress2;
        radialProgress2.o(cm.M(30.0f), cm.M(30.0f), cm.M(70.0f), cm.M(70.0f));
        bh8Var.U = new Paint(3);
        bh8Var.W = bw3.q(i3).k();
        bh8Var.setOutlineProvider(new tj((byte) 5));
        bh8Var.setClipToOutline(true);
        return new lm9(bh8Var);
    }
}
