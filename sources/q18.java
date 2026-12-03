// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class q18 extends cz3 {
    public final /* synthetic */ b28 A1;
    public final /* synthetic */ int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q18(b28 b28Var, Context context, oo5 oo5Var, int i) {
        super(oo5Var, context, false, false);
        this.A1 = b28Var;
        this.z1 = i;
    }

    @Override // cz3
    public final boolean A0(Runnable runnable) {
        nhb nhbVar = ((rgb) this.A1).y2;
        Activity activity = nhbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, ds7.z1);
            nhbVar.z2 = (en3) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, ds7.z1);
        nhbVar.z2 = (en3) runnable;
        return false;
    }

    @Override // ky0
    public final void g0() {
        this.A1.S0(this.z1);
    }

    @Override // cz3
    public final boolean y0(Integer num) {
        w18 w18Var = this.A1.L0;
        if (num.intValue() == 3) {
            byte b = 0;
            int i = 0;
            for (int i2 = 0; i2 < w18Var.getChildCount(); i2++) {
                if (w18Var.getChildAt(i2) instanceof b99) {
                    i++;
                }
            }
            int f = yg7.s1(this.a).l4.H1.f();
            by0 by0Var = this.c;
            if (i >= f && !xgc.h(this.a).p()) {
                String G = of6.G(yg7.s1(this.a).l4.I1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    by0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new b41(by0Var, this.H0).I(R.raw.star_premium_2, of6.M0(2131748945, null), ol.O2(G, wtb.Xc, 0, new xx3(this, b), this.H0)).k(true);
                return false;
            }
            if (i >= yg7.s1(this.a).l4.I1.f()) {
                try {
                    by0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new b41(by0Var, this.H0).I(R.raw.chats_infotip, of6.M0(2131748721, "LimitReached"), of6.G(yg7.s1(this.a).l4.I1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // cz3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z0(Integer num) {
        fd1 fd1Var;
        b28 b28Var = this.A1;
        w18 w18Var = b28Var.L0;
        boolean z = false;
        if (b28Var.R1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= w18Var.getChildCount()) {
                    break;
                }
                if (w18Var.getChildAt(i) instanceof l3d) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((fd1Var = b28Var.e2) != null && fd1Var.c())) {
        }
    }
}
