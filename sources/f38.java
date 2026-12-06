// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class f38 extends iz3 {
    public final /* synthetic */ q38 A1;
    public final /* synthetic */ int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f38(q38 q38Var, Context context, dp5 dp5Var, int i) {
        super(dp5Var, context, false, false);
        this.A1 = q38Var;
        this.z1 = i;
    }

    @Override // iz3
    public final boolean A0(Runnable runnable) {
        kjb kjbVar = ((oib) this.A1).e2;
        Activity activity = kjbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, yt7.z1);
            kjbVar.z2 = (kn3) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, yt7.z1);
        kjbVar.z2 = (kn3) runnable;
        return false;
    }

    @Override // qy0
    public final void g0() {
        this.A1.L0(this.z1);
    }

    @Override // iz3
    public final boolean y0(Integer num) {
        l38 l38Var = this.A1.r0;
        if (num.intValue() == 3) {
            byte b = 0;
            int i = 0;
            for (int i2 = 0; i2 < l38Var.getChildCount(); i2++) {
                if (l38Var.getChildAt(i2) instanceof ta9) {
                    i++;
                }
            }
            int f = qh7.s1(this.a).n4.I1.f();
            hy0 hy0Var = this.c;
            if (i >= f && !uic.h(this.a).p()) {
                String G = fg6.G(qh7.s1(this.a).n4.J1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    hy0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new h41(hy0Var, this.H0).I(R.raw.star_premium_2, fg6.M0(2131748946, null), ul.P2(G, svb.Xc, 0, new dy3(this, b), this.H0)).k(true);
                return false;
            }
            if (i >= qh7.s1(this.a).n4.J1.f()) {
                try {
                    hy0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new h41(hy0Var, this.H0).I(R.raw.chats_infotip, fg6.M0(2131748722, "LimitReached"), fg6.G(qh7.s1(this.a).n4.J1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // iz3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z0(Integer num) {
        ld1 ld1Var;
        q38 q38Var = this.A1;
        l38 l38Var = q38Var.r0;
        boolean z = false;
        if (q38Var.x1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= l38Var.getChildCount()) {
                    break;
                }
                if (l38Var.getChildAt(i) instanceof i5d) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((ld1Var = q38Var.K1) != null && ld1Var.c())) {
        }
    }
}
