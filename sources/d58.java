// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class d58 extends yz3 {
    public final /* synthetic */ o58 A1;
    public final /* synthetic */ int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d58(o58 o58Var, Context context, br5 br5Var, int i) {
        super(br5Var, context, false, false);
        this.A1 = o58Var;
        this.z1 = i;
    }

    @Override // yz3
    public final boolean A0(Runnable runnable) {
        nlb nlbVar = ((rkb) this.A1).f2;
        Activity activity = nlbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, ov7.z1);
            nlbVar.z2 = (f33) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, ov7.z1);
        nlbVar.z2 = (f33) runnable;
        return false;
    }

    @Override // vy0
    public final void g0() {
        this.A1.L0(this.z1);
    }

    @Override // yz3
    public final boolean y0(Integer num) {
        j58 j58Var = this.A1.s0;
        if (num.intValue() == 3) {
            byte b = 0;
            int i = 0;
            for (int i2 = 0; i2 < j58Var.getChildCount(); i2++) {
                if (j58Var.getChildAt(i2) instanceof rc9) {
                    i++;
                }
            }
            int f = ij7.s1(this.a).n4.G1.f();
            my0 my0Var = this.c;
            if (i >= f && !wkc.h(this.a).p()) {
                String G = fi6.G(ij7.s1(this.a).n4.H1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new m41(my0Var, this.H0).I(R.raw.star_premium_2, fi6.M0(2131748920, null), bm.Q2(G, vxb.Rc, 0, new ty3(this, b), this.H0)).k(true);
                return false;
            }
            if (i >= ij7.s1(this.a).n4.H1.f()) {
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new m41(my0Var, this.H0).I(R.raw.chats_infotip, fi6.M0(2131748696, "LimitReached"), fi6.G(ij7.s1(this.a).n4.H1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // yz3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z0(Integer num) {
        td1 td1Var;
        o58 o58Var = this.A1;
        j58 j58Var = o58Var.s0;
        boolean z = false;
        if (o58Var.y1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= j58Var.getChildCount()) {
                    break;
                }
                if (j58Var.getChildAt(i) instanceof n7d) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((td1Var = o58Var.L1) != null && td1Var.c())) {
        }
    }
}
