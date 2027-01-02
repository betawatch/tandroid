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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mxe extends z79 {
    public final Context c;
    public final /* synthetic */ oxe d;

    public mxe(oxe oxeVar, Context context) {
        this.d = oxeVar;
        this.c = context;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return false;
    }

    @Override // d89
    public final int b() {
        ArrayList arrayList = this.d.Z0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // d89
    public final int d(int i) {
        return 0;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        BlendMode blendMode;
        x48 x48Var = (x48) z89Var.a;
        oxe oxeVar = this.d;
        x48Var.setPattern((qbd) oxeVar.Z0.get(i));
        x48Var.getImageReceiver().r1 = new PorterDuffColorFilter(oxeVar.o1, oxeVar.x1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (oxeVar.b == 1) {
                int C0 = eve.C0(eve.Ae);
                long j = oxeVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = C0;
                }
            } else if (oxeVar.G1 instanceof b5g) {
                i2 = oxeVar.h1;
            }
            if (i2 == 0 || oxeVar.q1 < 0.0f) {
                x48Var.getImageReceiver().O(null);
                return;
            }
            ImageReceiver imageReceiver = oxeVar.C0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.O(blendMode);
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.M1;
        cla claVar = new cla(this, (byte) 7);
        x48 x48Var = new x48(this.c);
        x48Var.K = new RectF();
        int i3 = yhf.w0;
        x48Var.N = i3;
        x48Var.setRoundRadius(pm.M(6.0f));
        x48Var.b0 = i2;
        x48Var.a0 = claVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(x48Var, null);
        x48Var.L = radialProgress2;
        radialProgress2.o(pm.M(30.0f), pm.M(30.0f), pm.M(70.0f), pm.M(70.0f));
        x48Var.U = new Paint(3);
        x48Var.W = cr3.q(i3).k();
        x48Var.setOutlineProvider(new jk((byte) 6));
        x48Var.setClipToOutline(true);
        return new k79(x48Var);
    }
}
