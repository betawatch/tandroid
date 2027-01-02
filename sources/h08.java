// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class h08 extends sx3 {
    public final /* synthetic */ int C1;
    public final /* synthetic */ q08 D1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h08(q08 q08Var, Context context, fm5 fm5Var, int i) {
        super(fm5Var, context, false, false);
        this.D1 = q08Var;
        this.C1 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // sx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0(Integer num) {
        bd1 bd1Var;
        q08 q08Var = this.D1;
        m08 m08Var = q08Var.v0;
        boolean z = false;
        if (q08Var.D1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= m08Var.getChildCount()) {
                    break;
                }
                if (m08Var.getChildAt(i) instanceof y5g) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((bd1Var = q08Var.Q1) != null && bd1Var.c())) {
        }
    }

    @Override // sx3
    public final boolean B0(Runnable runnable) {
        e9b e9bVar = ((j8b) this.D1).k2;
        Activity activity = e9bVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, jq7.z1);
            e9bVar.C2 = (wz2) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, jq7.z1);
        e9bVar.C2 = (wz2) runnable;
        return false;
    }

    @Override // ny0
    public final void h0() {
        this.D1.L0(this.C1);
    }

    @Override // sx3
    public final boolean z0(Integer num) {
        m08 m08Var = this.D1.v0;
        byte b = 1;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < m08Var.getChildCount(); i2++) {
                if (m08Var.getChildAt(i2) instanceof a59) {
                    i++;
                }
            }
            int f = rd7.w1(this.a).r4.P1.f();
            ey0 ey0Var = this.c;
            if (i >= f && !yhf.h(this.a).p()) {
                String G = md6.G(rd7.w1(this.a).r4.Q1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    ey0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new d41(ey0Var, this.K0).I(R.raw.star_premium_2, md6.M0(2131748841, null), pm.S2(G, eve.Rc, 0, new mw3(this, b), this.K0)).k(true);
                return false;
            }
            if (i >= rd7.w1(this.a).r4.Q1.f()) {
                try {
                    ey0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new d41(ey0Var, this.K0).I(R.raw.chats_infotip, md6.M0(2131748614, "LimitReached"), md6.G(rd7.w1(this.a).r4.Q1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }
}
