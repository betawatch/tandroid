// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class j58 extends b04 {
    public final /* synthetic */ u58 A1;
    public final /* synthetic */ int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j58(u58 u58Var, Context context, gr5 gr5Var, int i) {
        super(gr5Var, context, false, false);
        this.A1 = u58Var;
        this.z1 = i;
    }

    @Override // b04
    public final boolean A0(Runnable runnable) {
        zlb zlbVar = ((dlb) this.A1).f2;
        Activity activity = zlbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, uv7.z1);
            zlbVar.z2 = (f33) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, uv7.z1);
        zlbVar.z2 = (f33) runnable;
        return false;
    }

    @Override // vy0
    public final void g0() {
        this.A1.L0(this.z1);
    }

    @Override // b04
    public final boolean y0(Integer num) {
        p58 p58Var = this.A1.s0;
        if (num.intValue() == 3) {
            byte b = 0;
            int i = 0;
            for (int i2 = 0; i2 < p58Var.getChildCount(); i2++) {
                if (p58Var.getChildAt(i2) instanceof xc9) {
                    i++;
                }
            }
            int f = oj7.s1(this.a).n4.G1.f();
            my0 my0Var = this.c;
            if (i >= f && !ilc.h(this.a).p()) {
                String G = ki6.G(oj7.s1(this.a).n4.H1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new m41(my0Var, this.H0).I(R.raw.star_premium_2, ki6.M0(2131748920, null), bm.Q2(G, gyb.Rc, 0, new wy3(this, b), this.H0)).k(true);
                return false;
            }
            if (i >= oj7.s1(this.a).n4.H1.f()) {
                try {
                    my0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new m41(my0Var, this.H0).I(R.raw.chats_infotip, ki6.M0(2131748696, "LimitReached"), ki6.G(oj7.s1(this.a).n4.H1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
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
        u58 u58Var = this.A1;
        p58 p58Var = u58Var.s0;
        boolean z = false;
        if (u58Var.y1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= p58Var.getChildCount()) {
                    break;
                }
                if (p58Var.getChildAt(i) instanceof b8d) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((td1Var = u58Var.L1) != null && td1Var.c())) {
        }
    }
}
