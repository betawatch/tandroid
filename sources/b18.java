// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class b18 extends iy3 {
    public final /* synthetic */ m18 A1;
    public final /* synthetic */ int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b18(m18 m18Var, Context context, un5 un5Var, int i) {
        super(un5Var, context, false, false);
        this.A1 = m18Var;
        this.z1 = i;
    }

    @Override // iy3
    public final boolean A0(Runnable runnable) {
        vgb vgbVar = ((zfb) this.A1).u2;
        Activity activity = vgbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, or7.z1);
            vgbVar.z2 = (lm3) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, or7.z1);
        vgbVar.z2 = (lm3) runnable;
        return false;
    }

    @Override // yx0
    public final void g0() {
        this.A1.Q0(this.z1);
    }

    @Override // iy3
    public final boolean y0(Integer num) {
        h18 h18Var = this.A1.H0;
        byte b = 1;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < h18Var.getChildCount(); i2++) {
                if (h18Var.getChildAt(i2) instanceof k89) {
                    i++;
                }
            }
            int f = fg7.s1(this.a).l4.G1.f();
            px0 px0Var = this.c;
            if (i >= f && !dgc.h(this.a).p()) {
                String G = ue6.G(fg7.s1(this.a).l4.H1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    px0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new p31(px0Var, this.H0).I(R.raw.star_premium_2, ue6.M0(2131748945, null), gl.O2(G, etb.Xc, 0, new zw3(this, b), this.H0)).k(true);
                return false;
            }
            if (i >= fg7.s1(this.a).l4.H1.f()) {
                try {
                    px0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new p31(px0Var, this.H0).I(R.raw.chats_infotip, ue6.M0(2131748721, "LimitReached"), ue6.G(fg7.s1(this.a).l4.H1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // iy3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z0(Integer num) {
        tc1 tc1Var;
        m18 m18Var = this.A1;
        h18 h18Var = m18Var.H0;
        boolean z = false;
        if (m18Var.N1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= h18Var.getChildCount()) {
                    break;
                }
                if (h18Var.getChildAt(i) instanceof n2d) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((tc1Var = m18Var.a2) != null && tc1Var.c())) {
        }
    }
}
