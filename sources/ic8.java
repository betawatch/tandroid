// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ic8 extends x34 {
    public final /* synthetic */ int C1;
    public final /* synthetic */ sc8 D1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic8(sc8 sc8Var, Context context, uw5 uw5Var, int i) {
        super(uw5Var, context, false, false);
        this.D1 = sc8Var;
        this.C1 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // x34
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0(Integer num) {
        df1 df1Var;
        sc8 sc8Var = this.D1;
        oc8 oc8Var = sc8Var.v0;
        boolean z = false;
        if (sc8Var.D1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= oc8Var.getChildCount()) {
                    break;
                }
                if (oc8Var.getChildAt(i) instanceof o2f) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((df1Var = sc8Var.Q1) != null && df1Var.c())) {
        }
    }

    @Override // x34
    public final boolean B0(Runnable runnable) {
        nub nubVar = ((rtb) this.D1).k2;
        Activity activity = nubVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, q28.z1);
            nubVar.C2 = (e53) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, q28.z1);
        nubVar.C2 = (e53) runnable;
        return false;
    }

    @Override // d01
    public final void h0() {
        this.D1.L0(this.C1);
    }

    @Override // x34
    public final boolean z0(Integer num) {
        oc8 oc8Var = this.D1.v0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < oc8Var.getChildCount(); i2++) {
                if (oc8Var.getChildAt(i2) instanceof ik9) {
                    i++;
                }
            }
            int f = wp7.w1(this.a).r4.N1.f();
            uz0 uz0Var = this.c;
            if (i >= f && !aee.h(this.a).p()) {
                String G = oo6.G(wp7.w1(this.a).r4.O1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    uz0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new w51(uz0Var, this.K0).I(R.raw.star_premium_2, oo6.M0(2131748841, null), an.S2(G, fqd.Rc, 0, new f24((Object) this, (byte) 2), this.K0)).k(true);
                return false;
            }
            if (i >= wp7.w1(this.a).r4.O1.f()) {
                try {
                    uz0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new w51(uz0Var, this.K0).I(R.raw.chats_infotip, oo6.M0(2131748617, "LimitReached"), oo6.G(wp7.w1(this.a).r4.O1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }
}
