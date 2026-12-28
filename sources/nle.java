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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nle extends jf9 {
    public final Context c;
    public final /* synthetic */ ple d;

    public nle(ple pleVar, Context context) {
        this.d = pleVar;
        this.c = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    @Override // of9
    public final int b() {
        ArrayList arrayList = this.d.Z0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // of9
    public final int d(int i) {
        return 0;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        BlendMode blendMode;
        ka8 ka8Var = (ka8) kg9Var.a;
        ple pleVar = this.d;
        ka8Var.setPattern((w1d) pleVar.Z0.get(i));
        ka8Var.getImageReceiver().r1 = new PorterDuffColorFilter(pleVar.o1, pleVar.x1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (pleVar.b == 1) {
                int C0 = aje.C0(aje.Ae);
                long j = pleVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = C0;
                }
            } else if (pleVar.G1 instanceof qtf) {
                i2 = pleVar.h1;
            }
            if (i2 == 0 || pleVar.q1 < 0.0f) {
                ka8Var.getImageReceiver().O(null);
                return;
            }
            ImageReceiver imageReceiver = pleVar.C0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.O(blendMode);
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.M1;
        q19 q19Var = new q19(this, (byte) 20);
        ka8 ka8Var = new ka8(this.c);
        ka8Var.K = new RectF();
        int i3 = b6f.w0;
        ka8Var.N = i3;
        ka8Var.setRoundRadius(nm.M(6.0f));
        ka8Var.b0 = i2;
        ka8Var.a0 = q19Var;
        RadialProgress2 radialProgress2 = new RadialProgress2(ka8Var, null);
        ka8Var.L = radialProgress2;
        radialProgress2.o(nm.M(30.0f), nm.M(30.0f), nm.M(70.0f), nm.M(70.0f));
        ka8Var.U = new Paint(3);
        ka8Var.W = au3.q(i3).k();
        ka8Var.setOutlineProvider(new hk((byte) 6));
        ka8Var.setClipToOutline(true);
        return new ue9(ka8Var);
    }
}
