// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class a78 extends b04 {
    public final /* synthetic */ l78 A1;
    public final /* synthetic */ int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a78(l78 l78Var, Context context, rr5 rr5Var, int i) {
        super(rr5Var, context, false, false);
        this.A1 = l78Var;
        this.z1 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // b04
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0(Integer num) {
        qd1 qd1Var;
        l78 l78Var = this.A1;
        h78 h78Var = l78Var.s0;
        boolean z = false;
        if (l78Var.A1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= h78Var.getChildCount()) {
                    break;
                }
                if (h78Var.getChildAt(i) instanceof ibd) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((qd1Var = l78Var.N1) != null && qd1Var.c())) {
        }
    }

    @Override // b04
    public final boolean B0(Runnable runnable) {
        xnb xnbVar = ((bnb) this.A1).h2;
        Activity activity = xnbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, xw7.z1);
            xnbVar.z2 = (d33) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, xw7.z1);
        xnbVar.z2 = (d33) runnable;
        return false;
    }

    @Override // ry0
    public final void g0() {
        this.A1.L0(this.z1);
    }

    @Override // b04
    public final boolean z0(Integer num) {
        h78 h78Var = this.A1.s0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < h78Var.getChildCount(); i2++) {
                if (h78Var.getChildAt(i2) instanceof te9) {
                    i++;
                }
            }
            int f = pk7.u1(this.a).n4.M1.f();
            iy0 iy0Var = this.c;
            if (i >= f && !znc.h(this.a).p()) {
                String G = wi6.G(pk7.u1(this.a).n4.N1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    iy0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new j41(iy0Var, this.H0).I(R.raw.star_premium_2, wi6.M0(2131748871, null), bm.R2(G, p0c.Rc, 0, new uf3(this, (byte) 28), this.H0)).k(true);
                return false;
            }
            if (i >= pk7.u1(this.a).n4.N1.f()) {
                try {
                    iy0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new j41(iy0Var, this.H0).I(R.raw.chats_infotip, wi6.M0(2131748647, "LimitReached"), wi6.G(pk7.u1(this.a).n4.N1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }
}
