// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class a18 extends jy3 {
    public final /* synthetic */ l18 A1;
    public final /* synthetic */ int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a18(l18 l18Var, Context context, vn5 vn5Var, int i) {
        super(vn5Var, context, false, false);
        this.A1 = l18Var;
        this.z1 = i;
    }

    @Override // jy3
    public final boolean A0(Runnable runnable) {
        ugb ugbVar = ((yfb) this.A1).u2;
        Activity activity = ugbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, nr7.z1);
            ugbVar.z2 = (lm3) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, nr7.z1);
        ugbVar.z2 = (lm3) runnable;
        return false;
    }

    @Override // yx0
    public final void g0() {
        this.A1.Q0(this.z1);
    }

    @Override // jy3
    public final boolean y0(Integer num) {
        g18 g18Var = this.A1.H0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < g18Var.getChildCount(); i2++) {
                if (g18Var.getChildAt(i2) instanceof j89) {
                    i++;
                }
            }
            int f = fg7.s1(this.a).l4.G1.f();
            px0 px0Var = this.c;
            if (i >= f && !bgc.h(this.a).p()) {
                String G = ve6.G(fg7.s1(this.a).l4.H1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    px0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new p31(px0Var, this.H0).I(R.raw.star_premium_2, ve6.M0(2131748945, null), gl.O2(G, ctb.Xc, 0, new ie3(this, (byte) 29), this.H0)).k(true);
                return false;
            }
            if (i >= fg7.s1(this.a).l4.H1.f()) {
                try {
                    px0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new p31(px0Var, this.H0).I(R.raw.chats_infotip, ve6.M0(2131748724, "LimitReached"), ve6.G(fg7.s1(this.a).l4.H1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // jy3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z0(Integer num) {
        tc1 tc1Var;
        l18 l18Var = this.A1;
        g18 g18Var = l18Var.H0;
        boolean z = false;
        if (l18Var.N1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= g18Var.getChildCount()) {
                    break;
                }
                if (g18Var.getChildAt(i) instanceof m2d) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((tc1Var = l18Var.a2) != null && tc1Var.c())) {
        }
    }
}
