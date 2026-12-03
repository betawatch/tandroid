// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class r18 extends dz3 {
    public final /* synthetic */ c28 A1;
    public final /* synthetic */ int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r18(c28 c28Var, Context context, qo5 qo5Var, int i) {
        super(qo5Var, context, false, false);
        this.A1 = c28Var;
        this.z1 = i;
    }

    @Override // dz3
    public final boolean A0(Runnable runnable) {
        ohb ohbVar = ((sgb) this.A1).y2;
        Activity activity = ohbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, es7.z1);
            ohbVar.z2 = (fn3) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, es7.z1);
        ohbVar.z2 = (fn3) runnable;
        return false;
    }

    @Override // ly0
    public final void g0() {
        this.A1.S0(this.z1);
    }

    @Override // dz3
    public final boolean y0(Integer num) {
        x18 x18Var = this.A1.L0;
        if (num.intValue() == 3) {
            byte b = 0;
            int i = 0;
            for (int i2 = 0; i2 < x18Var.getChildCount(); i2++) {
                if (x18Var.getChildAt(i2) instanceof c99) {
                    i++;
                }
            }
            int f = ah7.s1(this.a).n4.H1.f();
            cy0 cy0Var = this.c;
            if (i >= f && !ygc.h(this.a).p()) {
                String G = qf6.G(ah7.s1(this.a).n4.I1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    cy0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new c41(cy0Var, this.H0).I(R.raw.star_premium_2, qf6.M0(2131748945, null), pl.P2(G, wtb.Xc, 0, new yx3(this, b), this.H0)).k(true);
                return false;
            }
            if (i >= ah7.s1(this.a).n4.I1.f()) {
                try {
                    cy0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new c41(cy0Var, this.H0).I(R.raw.chats_infotip, qf6.M0(2131748721, "LimitReached"), qf6.G(ah7.s1(this.a).n4.I1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // dz3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z0(Integer num) {
        gd1 gd1Var;
        c28 c28Var = this.A1;
        x18 x18Var = c28Var.L0;
        boolean z = false;
        if (c28Var.R1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= x18Var.getChildCount()) {
                    break;
                }
                if (x18Var.getChildAt(i) instanceof m3d) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((gd1Var = c28Var.e2) != null && gd1Var.c())) {
        }
    }
}
