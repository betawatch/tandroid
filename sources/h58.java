// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class h58 extends b04 {
    public final /* synthetic */ s58 A1;
    public final /* synthetic */ int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h58(s58 s58Var, Context context, er5 er5Var, int i) {
        super(er5Var, context, false, false);
        this.A1 = s58Var;
        this.z1 = i;
    }

    @Override // b04
    public final boolean A0(Runnable runnable) {
        xlb xlbVar = ((blb) this.A1).f2;
        Activity activity = xlbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, sv7.z1);
            xlbVar.z2 = (f33) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, sv7.z1);
        xlbVar.z2 = (f33) runnable;
        return false;
    }

    @Override // vy0
    public final void g0() {
        this.A1.L0(this.z1);
    }

    @Override // b04
    public final boolean y0(Integer num) {
        n58 n58Var = this.A1.s0;
        if (num.intValue() == 3) {
            byte b = 0;
            int i = 0;
            for (int i2 = 0; i2 < n58Var.getChildCount(); i2++) {
                if (n58Var.getChildAt(i2) instanceof vc9) {
                    i++;
                }
            }
            int f = mj7.s1(this.a).n4.G1.f();
            my0 my0Var = this.c;
            if (i >= f && !glc.h(this.a).p()) {
                String G = ii6.G(mj7.s1(this.a).n4.H1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new m41(my0Var, this.H0).I(R.raw.star_premium_2, ii6.M0(2131748920, null), bm.Q2(G, eyb.Rc, 0, new wy3(this, b), this.H0)).k(true);
                return false;
            }
            if (i >= mj7.s1(this.a).n4.H1.f()) {
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new m41(my0Var, this.H0).I(R.raw.chats_infotip, ii6.M0(2131748696, "LimitReached"), ii6.G(mj7.s1(this.a).n4.H1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // b04
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z0(Integer num) {
        td1 td1Var;
        s58 s58Var = this.A1;
        n58 n58Var = s58Var.s0;
        boolean z = false;
        if (s58Var.y1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= n58Var.getChildCount()) {
                    break;
                }
                if (n58Var.getChildAt(i) instanceof z7d) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((td1Var = s58Var.L1) != null && td1Var.c())) {
        }
    }
}
