// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class id8 extends y34 {
    public final /* synthetic */ int C1;
    public final /* synthetic */ sd8 D1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id8(sd8 sd8Var, Context context, ww5 ww5Var, int i) {
        super(ww5Var, context, false, false);
        this.D1 = sd8Var;
        this.C1 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // y34
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0(Integer num) {
        ef1 ef1Var;
        sd8 sd8Var = this.D1;
        od8 od8Var = sd8Var.v0;
        boolean z = false;
        if (sd8Var.D1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= od8Var.getChildCount()) {
                    break;
                }
                if (od8Var.getChildAt(i) instanceof d4f) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((ef1Var = sd8Var.Q1) != null && ef1Var.c())) {
        }
    }

    @Override // y34
    public final boolean B0(Runnable runnable) {
        lvb lvbVar = ((qub) this.D1).k2;
        Activity activity = lvbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, e38.z1);
            lvbVar.C2 = (f53) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, e38.z1);
        lvbVar.C2 = (f53) runnable;
        return false;
    }

    @Override // d01
    public final void h0() {
        this.D1.L0(this.C1);
    }

    @Override // y34
    public final boolean z0(Integer num) {
        od8 od8Var = this.D1.v0;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < od8Var.getChildCount(); i2++) {
                if (od8Var.getChildAt(i2) instanceof hl9) {
                    i++;
                }
            }
            int f = kq7.w1(this.a).r4.O1.f();
            uz0 uz0Var = this.c;
            if (i >= f && !mfe.h(this.a).p()) {
                String G = qo6.G(kq7.w1(this.a).r4.P1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    uz0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new x51(uz0Var, this.K0).I(R.raw.star_premium_2, qo6.M0(2131748841, null), an.S2(G, ord.Rc, 0, new g24((Object) this, (byte) 2), this.K0)).k(true);
                return false;
            }
            if (i >= kq7.w1(this.a).r4.P1.f()) {
                try {
                    uz0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new x51(uz0Var, this.K0).I(R.raw.chats_infotip, qo6.M0(2131748617, "LimitReached"), qo6.G(kq7.w1(this.a).r4.P1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }
}
