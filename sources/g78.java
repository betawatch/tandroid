// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class g78 extends w04 {
    public final /* synthetic */ int C1;
    public final /* synthetic */ q78 D1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g78(q78 q78Var, Context context, jr5 jr5Var, int i) {
        super(jr5Var, context, false, false);
        this.D1 = q78Var;
        this.C1 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // w04
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0(Integer num) {
        wd1 wd1Var;
        q78 q78Var = this.D1;
        m78 m78Var = q78Var.v0;
        boolean z = false;
        if (q78Var.D1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= m78Var.getChildCount()) {
                    break;
                }
                if (m78Var.getChildAt(i) instanceof kyf) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((wd1Var = q78Var.Q1) != null && wd1Var.c())) {
        }
    }

    @Override // w04
    public final boolean B0(Runnable runnable) {
        rlb rlbVar = ((wkb) this.D1).k2;
        Activity activity = rlbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, ex7.z1);
            rlbVar.C2 = (l23) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, ex7.z1);
        rlbVar.C2 = (l23) runnable;
        return false;
    }

    @Override // dz0
    public final void h0() {
        this.D1.L0(this.C1);
    }

    @Override // w04
    public final boolean z0(Integer num) {
        m78 m78Var = this.D1.v0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < m78Var.getChildCount(); i2++) {
                if (m78Var.getChildAt(i2) instanceof zd9) {
                    i++;
                }
            }
            int f = mk7.w1(this.a).r4.P1.f();
            uy0 uy0Var = this.c;
            if (i >= f && !t9f.h(this.a).p()) {
                String G = fj6.G(mk7.w1(this.a).r4.Q1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    uy0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new v41(uy0Var, this.K0).I(R.raw.star_premium_2, fj6.M0(2131748841, null), nm.S2(G, yle.Rc, 0, new xy3((Object) this, (byte) 4), this.K0)).k(true);
                return false;
            }
            if (i >= mk7.w1(this.a).r4.Q1.f()) {
                try {
                    uy0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new v41(uy0Var, this.K0).I(R.raw.chats_infotip, fj6.M0(2131748614, "LimitReached"), fj6.G(mk7.w1(this.a).r4.Q1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }
}
