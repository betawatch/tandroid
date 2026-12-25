// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class nc8 extends b44 {
    public final /* synthetic */ int C1;
    public final /* synthetic */ xc8 D1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc8(xc8 xc8Var, Context context, bx5 bx5Var, int i) {
        super(bx5Var, context, false, false);
        this.D1 = xc8Var;
        this.C1 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // b44
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0(Integer num) {
        if1 if1Var;
        xc8 xc8Var = this.D1;
        tc8 tc8Var = xc8Var.v0;
        boolean z = false;
        if (xc8Var.D1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= tc8Var.getChildCount()) {
                    break;
                }
                if (tc8Var.getChildAt(i) instanceof njd) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((if1Var = xc8Var.Q1) != null && if1Var.c())) {
        }
    }

    @Override // b44
    public final boolean B0(Runnable runnable) {
        uub uubVar = ((ytb) this.D1).k2;
        Activity activity = uubVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, v28.z1);
            uubVar.C2 = (l53) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, v28.z1);
        uubVar.C2 = (l53) runnable;
        return false;
    }

    @Override // h01
    public final void g0() {
        this.D1.L0(this.C1);
    }

    @Override // b44
    public final boolean z0(Integer num) {
        tc8 tc8Var = this.D1.v0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < tc8Var.getChildCount(); i2++) {
                if (tc8Var.getChildAt(i2) instanceof nk9) {
                    i++;
                }
            }
            int f = cq7.w1(this.a).r4.M1.f();
            yz0 yz0Var = this.c;
            if (i >= f && !yuc.h(this.a).p()) {
                String G = uo6.G(cq7.w1(this.a).r4.N1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    yz0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new b61(yz0Var, this.K0).I(R.raw.star_premium_2, uo6.M0(2131748841, null), cn.R2(G, d7c.Rc, 0, new b24((Object) this, (byte) 4), this.K0)).k(true);
                return false;
            }
            if (i >= cq7.w1(this.a).r4.N1.f()) {
                try {
                    yz0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new b61(yz0Var, this.K0).I(R.raw.chats_infotip, uo6.M0(2131748617, "LimitReached"), uo6.G(cq7.w1(this.a).r4.N1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }
}
