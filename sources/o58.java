// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class o58 extends v04 {
    public final /* synthetic */ int C1;
    public final /* synthetic */ y58 D1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o58(y58 y58Var, Context context, hr5 hr5Var, int i) {
        super(hr5Var, context, false, false);
        this.D1 = y58Var;
        this.C1 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // v04
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0(Integer num) {
        vd1 vd1Var;
        y58 y58Var = this.D1;
        u58 u58Var = y58Var.v0;
        boolean z = false;
        if (y58Var.D1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= u58Var.getChildCount()) {
                    break;
                }
                if (u58Var.getChildAt(i) instanceof nuf) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((vd1Var = y58Var.Q1) != null && vd1Var.c())) {
        }
    }

    @Override // v04
    public final boolean B0(Runnable runnable) {
        xjb xjbVar = ((bjb) this.D1).k2;
        Activity activity = xjbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, yv7.z1);
            xjbVar.C2 = (k23) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, yv7.z1);
        xjbVar.C2 = (k23) runnable;
        return false;
    }

    @Override // dz0
    public final void h0() {
        this.D1.L0(this.C1);
    }

    @Override // v04
    public final boolean z0(Integer num) {
        u58 u58Var = this.D1.v0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < u58Var.getChildCount(); i2++) {
                if (u58Var.getChildAt(i2) instanceof hc9) {
                    i++;
                }
            }
            int f = gj7.w1(this.a).r4.N1.f();
            uy0 uy0Var = this.c;
            if (i >= f && !b6f.h(this.a).p()) {
                String G = ki6.G(gj7.w1(this.a).r4.O1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    uy0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new u41(uy0Var, this.K0).I(R.raw.star_premium_2, ki6.M0(2131748841, null), nm.S2(G, aje.Rc, 0, new wy3((Object) this, (byte) 4), this.K0)).k(true);
                return false;
            }
            if (i >= gj7.w1(this.a).r4.O1.f()) {
                try {
                    uy0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new u41(uy0Var, this.K0).I(R.raw.chats_infotip, ki6.M0(2131748617, "LimitReached"), ki6.G(gj7.w1(this.a).r4.O1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }
}
