// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class g58 extends a04 {
    public final /* synthetic */ r58 A1;
    public final /* synthetic */ int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g58(r58 r58Var, Context context, dr5 dr5Var, int i) {
        super(dr5Var, context, false, false);
        this.A1 = r58Var;
        this.z1 = i;
    }

    @Override // a04
    public final boolean A0(Runnable runnable) {
        ulb ulbVar = ((ykb) this.A1).f2;
        Activity activity = ulbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, rv7.z1);
            ulbVar.z2 = (f33) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, rv7.z1);
        ulbVar.z2 = (f33) runnable;
        return false;
    }

    @Override // vy0
    public final void g0() {
        this.A1.L0(this.z1);
    }

    @Override // a04
    public final boolean y0(Integer num) {
        m58 m58Var = this.A1.s0;
        if (num.intValue() == 3) {
            byte b = 0;
            int i = 0;
            for (int i2 = 0; i2 < m58Var.getChildCount(); i2++) {
                if (m58Var.getChildAt(i2) instanceof uc9) {
                    i++;
                }
            }
            int f = lj7.s1(this.a).n4.G1.f();
            my0 my0Var = this.c;
            if (i >= f && !dlc.h(this.a).p()) {
                String G = hi6.G(lj7.s1(this.a).n4.H1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new m41(my0Var, this.H0).I(R.raw.star_premium_2, hi6.M0(2131748920, null), bm.Q2(G, cyb.Rc, 0, new vy3(this, b), this.H0)).k(true);
                return false;
            }
            if (i >= lj7.s1(this.a).n4.H1.f()) {
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new m41(my0Var, this.H0).I(R.raw.chats_infotip, hi6.M0(2131748696, "LimitReached"), hi6.G(lj7.s1(this.a).n4.H1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // a04
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z0(Integer num) {
        td1 td1Var;
        r58 r58Var = this.A1;
        m58 m58Var = r58Var.s0;
        boolean z = false;
        if (r58Var.y1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= m58Var.getChildCount()) {
                    break;
                }
                if (m58Var.getChildAt(i) instanceof x7d) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((td1Var = r58Var.L1) != null && td1Var.c())) {
        }
    }
}
