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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fbc extends to9 {
    public final Context c;
    public final /* synthetic */ hbc d;

    public fbc(hbc hbcVar, Context context) {
        this.d = hbcVar;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    @Override // zo9
    public final int b() {
        ArrayList arrayList = this.d.Z0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // zo9
    public final int d(int i) {
        return 0;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        BlendMode blendMode;
        ni8 ni8Var = (ni8) vp9Var.a;
        hbc hbcVar = this.d;
        ni8Var.setPattern((TLRPC.TL_wallPaper) hbcVar.Z0.get(i));
        ni8Var.getImageReceiver().r1 = new PorterDuffColorFilter(hbcVar.o1, hbcVar.x1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (hbcVar.b == 1) {
                int C0 = l8c.C0(l8c.Ae);
                long j = hbcVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = C0;
                }
            } else if (hbcVar.G1 instanceof zjd) {
                i2 = hbcVar.h1;
            }
            if (i2 == 0 || hbcVar.q1 < 0.0f) {
                ni8Var.getImageReceiver().O(null);
                return;
            }
            ImageReceiver imageReceiver = hbcVar.C0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.O(blendMode);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.M1;
        ebc ebcVar = new ebc(this);
        ni8 ni8Var = new ni8(this.c);
        ni8Var.K = new RectF();
        int i3 = hwc.w0;
        ni8Var.N = i3;
        ni8Var.setRoundRadius(cn.M(6.0f));
        ni8Var.b0 = i2;
        ni8Var.a0 = ebcVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(ni8Var, null);
        ni8Var.L = radialProgress2;
        radialProgress2.o(cn.M(30.0f), cn.M(30.0f), cn.M(70.0f), cn.M(70.0f));
        ni8Var.U = new Paint(3);
        ni8Var.W = ix3.q(i3).k();
        ni8Var.setOutlineProvider(new tk((byte) 5));
        ni8Var.setClipToOutline(true);
        return new eo9(ni8Var);
    }
}
