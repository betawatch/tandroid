// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class az7 extends fy3 {
    public final /* synthetic */ int D1;
    public final /* synthetic */ mz7 E1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az7(mz7 mz7Var, Context context, om5 om5Var, int i) {
        super(om5Var, context, false, false);
        this.E1 = mz7Var;
        this.D1 = i;
    }

    @Override // fy3
    public final boolean E0(Integer num) {
        hz7 hz7Var = this.E1.H0;
        if (num.intValue() == 3) {
            byte b = 0;
            int i = 0;
            for (int i2 = 0; i2 < hz7Var.getChildCount(); i2++) {
                if (hz7Var.getChildAt(i2) instanceof i69) {
                    i++;
                }
            }
            int f = ye7.t1(this.a).m4.F1.f();
            dy0 dy0Var = this.c;
            if (i >= f && !aec.h(this.a).p()) {
                String G = nd6.G(ye7.t1(this.a).m4.G1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    dy0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new d41(dy0Var, this.J0).I(R.raw.star_premium_2, nd6.M0(2131748921, null), hm.N2(G, brb.Xc, 0, new zw3(this, b), this.J0)).k(true);
                return false;
            }
            if (i >= ye7.t1(this.a).m4.G1.f()) {
                try {
                    dy0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new d41(dy0Var, this.J0).I(R.raw.chats_infotip, nd6.M0(2131748700, "LimitReached"), nd6.G(ye7.t1(this.a).m4.G1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // fy3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean F0(Integer num) {
        id1 id1Var;
        mz7 mz7Var = this.E1;
        hz7 hz7Var = mz7Var.H0;
        boolean z = false;
        if (mz7Var.N1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= hz7Var.getChildCount()) {
                    break;
                }
                if (hz7Var.getChildAt(i) instanceof d0d) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((id1Var = mz7Var.a2) != null && id1Var.c())) {
        }
    }

    @Override // fy3
    public final boolean G0(Runnable runnable) {
        seb sebVar = ((wdb) this.E1).u2;
        Activity activity = sebVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, op7.z1);
            sebVar.z2 = (om3) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, op7.z1);
        sebVar.z2 = (om3) runnable;
        return false;
    }

    @Override // my0
    public final void l0() {
        this.E1.Q0(this.D1);
    }
}
