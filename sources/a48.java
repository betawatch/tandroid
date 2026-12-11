// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class a48 extends kz3 {
    public final /* synthetic */ m48 A1;
    public final /* synthetic */ int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a48(m48 m48Var, Context context, gq5 gq5Var, int i) {
        super(gq5Var, context, false, false);
        this.A1 = m48Var;
        this.z1 = i;
    }

    @Override // kz3
    public final boolean A0(Runnable runnable) {
        bkb bkbVar = ((fjb) this.A1).e2;
        Activity activity = bkbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, ru7.z1);
            bkbVar.z2 = (t23) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, ru7.z1);
        bkbVar.z2 = (t23) runnable;
        return false;
    }

    @Override // vy0
    public final void g0() {
        this.A1.L0(this.z1);
    }

    @Override // kz3
    public final boolean y0(Integer num) {
        g48 g48Var = this.A1.r0;
        if (num.intValue() == 3) {
            byte b = 0;
            int i = 0;
            for (int i2 = 0; i2 < g48Var.getChildCount(); i2++) {
                if (g48Var.getChildAt(i2) instanceof qb9) {
                    i++;
                }
            }
            int f = li7.s1(this.a).n4.H1.f();
            my0 my0Var = this.c;
            if (i >= f && !djc.h(this.a).p()) {
                String G = jh6.G(li7.s1(this.a).n4.I1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new m41(my0Var, this.H0).I(R.raw.star_premium_2, jh6.M0(2131748929, null), am.Q2(G, jwb.Xc, 0, new fy3(this, b), this.H0)).k(true);
                return false;
            }
            if (i >= li7.s1(this.a).n4.I1.f()) {
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new m41(my0Var, this.H0).I(R.raw.chats_infotip, jh6.M0(2131748705, "LimitReached"), jh6.G(li7.s1(this.a).n4.I1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // kz3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z0(Integer num) {
        qd1 qd1Var;
        m48 m48Var = this.A1;
        g48 g48Var = m48Var.r0;
        boolean z = false;
        if (m48Var.x1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= g48Var.getChildCount()) {
                    break;
                }
                if (g48Var.getChildAt(i) instanceof t5d) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((qd1Var = m48Var.K1) != null && qd1Var.c())) {
        }
    }
}
