// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class py7 extends ix3 {
    public final /* synthetic */ int D1;
    public final /* synthetic */ az7 E1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py7(az7 az7Var, Context context, tl5 tl5Var, int i) {
        super(tl5Var, context, false, false);
        this.E1 = az7Var;
        this.D1 = i;
    }

    @Override // ix3
    public final boolean E0(Integer num) {
        vy7 vy7Var = this.E1.B0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < vy7Var.getChildCount(); i2++) {
                if (vy7Var.getChildAt(i2) instanceof a69) {
                    i++;
                }
            }
            int f = ce7.s1(this.a).l4.F1.f();
            ex0 ex0Var = this.c;
            if (i >= f && !pdc.h(this.a).p()) {
                String G = sc6.G(ce7.s1(this.a).l4.G1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    ex0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new e31(ex0Var, this.J0).I(R.raw.star_premium_2, sc6.M0(2131748945, null), gl.O2(G, pqb.Xc, 0, new ih3(this, (byte) 28), this.J0)).k(true);
                return false;
            }
            if (i >= ce7.s1(this.a).l4.G1.f()) {
                try {
                    ex0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new e31(ex0Var, this.J0).I(R.raw.chats_infotip, sc6.M0(2131748724, "LimitReached"), sc6.G(ce7.s1(this.a).l4.G1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // ix3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean F0(Integer num) {
        ic1 ic1Var;
        az7 az7Var = this.E1;
        vy7 vy7Var = az7Var.B0;
        boolean z = false;
        if (az7Var.H1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= vy7Var.getChildCount()) {
                    break;
                }
                if (vy7Var.getChildAt(i) instanceof tzc) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((ic1Var = az7Var.U1) != null && ic1Var.c())) {
        }
    }

    @Override // ix3
    public final boolean G0(Runnable runnable) {
        jeb jebVar = ((ndb) this.E1).o2;
        Activity activity = jebVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, ep7.z1);
            jebVar.z2 = (rl3) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, ep7.z1);
        jebVar.z2 = (rl3) runnable;
        return false;
    }

    @Override // nx0
    public final void k0() {
        this.E1.Q0(this.D1);
    }
}
