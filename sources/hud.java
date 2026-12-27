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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hud extends no9 {
    public final Context c;
    public final /* synthetic */ jud d;

    public hud(jud judVar, Context context) {
        this.d = judVar;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    @Override // to9
    public final int b() {
        ArrayList arrayList = this.d.Z0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // to9
    public final int d(int i) {
        return 0;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        BlendMode blendMode;
        ii8 ii8Var = (ii8) pp9Var.a;
        jud judVar = this.d;
        ii8Var.setPattern((TLRPC.TL_wallPaper) judVar.Z0.get(i));
        ii8Var.getImageReceiver().r1 = new PorterDuffColorFilter(judVar.o1, judVar.x1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (judVar.b == 1) {
                int C0 = ord.C0(ord.Ae);
                long j = judVar.w.l;
                int i3 = (int) j;
                if (i3 != 0) {
                    i2 = i3;
                } else if (j == 0) {
                    i2 = C0;
                }
            } else if (judVar.G1 instanceof g3f) {
                i2 = judVar.h1;
            }
            if (i2 == 0 || judVar.q1 < 0.0f) {
                ii8Var.getImageReceiver().O(null);
                return;
            }
            ImageReceiver imageReceiver = judVar.C0.getImageReceiver();
            blendMode = BlendMode.SOFT_LIGHT;
            imageReceiver.O(blendMode);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.M1;
        gud gudVar = new gud(this);
        ii8 ii8Var = new ii8(this.c);
        ii8Var.K = new RectF();
        int i3 = mfe.w0;
        ii8Var.N = i3;
        ii8Var.setRoundRadius(an.M(6.0f));
        ii8Var.b0 = i2;
        ii8Var.a0 = gudVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(ii8Var, null);
        ii8Var.L = radialProgress2;
        radialProgress2.o(an.M(30.0f), an.M(30.0f), an.M(70.0f), an.M(70.0f));
        ii8Var.U = new Paint(3);
        ii8Var.W = cx3.q(i3).k();
        ii8Var.setOutlineProvider(new sk((byte) 5));
        ii8Var.setClipToOutline(true);
        return new yn9(ii8Var);
    }
}
