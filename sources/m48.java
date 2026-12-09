// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m48 extends mz3 {
    public final /* synthetic */ y48 A1;
    public final /* synthetic */ int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m48(y48 y48Var, Context context, hq5 hq5Var, int i) {
        super(hq5Var, context, false, false);
        this.A1 = y48Var;
        this.z1 = i;
    }

    @Override // mz3
    public final boolean A0(Runnable runnable) {
        gkb gkbVar = ((kjb) this.A1).e2;
        Activity activity = gkbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, dv7.z1);
            gkbVar.z2 = (v23) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, dv7.z1);
        gkbVar.z2 = (v23) runnable;
        return false;
    }

    @Override // vy0
    public final void g0() {
        this.A1.L0(this.z1);
    }

    @Override // mz3
    public final boolean y0(Integer num) {
        s48 s48Var = this.A1.r0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < s48Var.getChildCount(); i2++) {
                if (s48Var.getChildAt(i2) instanceof zb9) {
                    i++;
                }
            }
            int f = xi7.s1(this.a).n4.I1.f();
            my0 my0Var = this.c;
            if (i >= f && !njc.h(this.a).p()) {
                String G = kh6.G(xi7.s1(this.a).n4.J1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new m41(my0Var, this.H0).I(R.raw.star_premium_2, kh6.M0(2131748937, null), bm.Q2(G, nwb.Xc, 0, new ux3((Object) this, (byte) 2), this.H0)).k(true);
                return false;
            }
            if (i >= xi7.s1(this.a).n4.J1.f()) {
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new m41(my0Var, this.H0).I(R.raw.chats_infotip, kh6.M0(2131748713, "LimitReached"), kh6.G(xi7.s1(this.a).n4.J1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // mz3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z0(Integer num) {
        qd1 qd1Var;
        y48 y48Var = this.A1;
        s48 s48Var = y48Var.r0;
        boolean z = false;
        if (y48Var.x1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= s48Var.getChildCount()) {
                    break;
                }
                if (s48Var.getChildAt(i) instanceof d6d) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((qd1Var = y48Var.K1) != null && qd1Var.c())) {
        }
    }
}
