// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class r18 extends cz3 {
    public final /* synthetic */ c28 A1;
    public final /* synthetic */ int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r18(c28 c28Var, Context context, po5 po5Var, int i) {
        super(po5Var, context, false, false);
        this.A1 = c28Var;
        this.z1 = i;
    }

    @Override // cz3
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
            ohbVar.z2 = (en3) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, es7.z1);
        ohbVar.z2 = (en3) runnable;
        return false;
    }

    @Override // ky0
    public final void g0() {
        this.A1.S0(this.z1);
    }

    @Override // cz3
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
            int f = zg7.s1(this.a).l4.G1.f();
            by0 by0Var = this.c;
            if (i >= f && !ygc.h(this.a).p()) {
                String G = pf6.G(zg7.s1(this.a).l4.H1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    by0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new b41(by0Var, this.H0).I(R.raw.star_premium_2, pf6.M0(2131748945, null), ol.O2(G, xtb.Xc, 0, new xx3(this, b), this.H0)).k(true);
                return false;
            }
            if (i >= zg7.s1(this.a).l4.H1.f()) {
                try {
                    by0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new b41(by0Var, this.H0).I(R.raw.chats_infotip, pf6.M0(2131748721, "LimitReached"), pf6.G(zg7.s1(this.a).l4.H1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // cz3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z0(Integer num) {
        fd1 fd1Var;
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
        if (num.intValue() != 6 || ((fd1Var = c28Var.e2) != null && fd1Var.c())) {
        }
    }
}
