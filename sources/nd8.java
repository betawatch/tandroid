// default package

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class nd8 extends d44 {
    public final /* synthetic */ int C1;
    public final /* synthetic */ xd8 D1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd8(xd8 xd8Var, Context context, fx5 fx5Var, int i) {
        super(fx5Var, context, false, false);
        this.D1 = xd8Var;
        this.C1 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041 A[RETURN] */
    @Override // d44
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0(Integer num) {
        kf1 kf1Var;
        xd8 xd8Var = this.D1;
        td8 td8Var = xd8Var.v0;
        boolean z = false;
        if (xd8Var.D1) {
            return num.intValue() == 2;
        }
        if (num.intValue() == 5) {
            int i = 0;
            while (true) {
                if (i >= td8Var.getChildCount()) {
                    break;
                }
                if (td8Var.getChildAt(i) instanceof wkd) {
                    z = true;
                    break;
                }
                i++;
            }
            return !z;
        }
        if (num.intValue() != 6 || ((kf1Var = xd8Var.Q1) != null && kf1Var.c())) {
        }
    }

    @Override // d44
    public final boolean B0(Runnable runnable) {
        svb svbVar = ((xub) this.D1).k2;
        Activity activity = svbVar.b;
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) {
                return true;
            }
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, j38.z1);
            svbVar.C2 = (n53) runnable;
            return false;
        }
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, j38.z1);
        svbVar.C2 = (n53) runnable;
        return false;
    }

    @Override // i01
    public final void g0() {
        this.D1.L0(this.C1);
    }

    @Override // d44
    public final boolean z0(Integer num) {
        td8 td8Var = this.D1.v0;
        byte b = 3;
        if (num.intValue() == 3) {
            int i = 0;
            for (int i2 = 0; i2 < td8Var.getChildCount(); i2++) {
                if (td8Var.getChildAt(i2) instanceof nl9) {
                    i++;
                }
            }
            int f = pq7.v1(this.a).r4.M1.f();
            zz0 zz0Var = this.c;
            if (i >= f && !hwc.h(this.a).p()) {
                String G = xo6.G(pq7.v1(this.a).r4.N1.f(), "StoryPremiumWidgets2", new Object[0]);
                try {
                    zz0Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                new d61(zz0Var, this.K0).I(R.raw.star_premium_2, xo6.M0(2131748838, null), cn.R2(G, l8c.Rc, 0, new j24(this, b), this.K0)).k(true);
                return false;
            }
            if (i >= pq7.v1(this.a).r4.N1.f()) {
                try {
                    zz0Var.performHapticFeedback(3);
                } catch (Exception unused2) {
                }
                new d61(zz0Var, this.K0).I(R.raw.chats_infotip, xo6.M0(2131748614, "LimitReached"), xo6.G(pq7.v1(this.a).r4.N1.f(), "StoryReactionsWidgetLimit2", new Object[0])).k(true);
                return false;
            }
        }
        return true;
    }
}
