// default package

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pd9 extends CountDownTimer {
    public final /* synthetic */ sd9 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd9(sd9 sd9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = sd9Var;
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        sd9 sd9Var = this.a;
        kf9 kf9Var = sd9Var.m1;
        ArrayList arrayList = sd9Var.S1;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ngc ngcVar = (ngc) obj;
            if (ngcVar.cooldown_until_date > 0) {
                arrayList2.add(ngcVar);
            }
            if (ngcVar.cooldown_until_date * 1000 < System.currentTimeMillis()) {
                ngcVar.cooldown_until_date = 0;
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < kf9Var.getChildCount(); i2++) {
            View childAt = kf9Var.getChildAt(i2);
            if (childAt instanceof hba) {
                hba hbaVar = (hba) childAt;
                if (arrayList2.contains(hbaVar.getBoost())) {
                    hua huaVar = hbaVar.e;
                    eh0 eh0Var = hbaVar.d;
                    int i3 = hbaVar.N.cooldown_until_date;
                    if (i3 > 0) {
                        hbaVar.setSubtitle(ki6.a0(null, null, 2131753549, hba.f((i3 * 1000) - System.currentTimeMillis())));
                        eh0Var.setAlpha(0.65f);
                        huaVar.setAlpha(0.65f);
                        hbaVar.i(false, 0.3f);
                    } else {
                        hbaVar.setSubtitle(ki6.a0(null, null, 2131753616, ki6.D0().n0().format(new Date(hbaVar.N.expires * 1000))));
                        if (eh0Var.getAlpha() < 1.0f) {
                            eh0Var.animate().alpha(1.0f).start();
                            huaVar.animate().alpha(1.0f).start();
                            hbaVar.i(true, 1.0f);
                        } else {
                            eh0Var.setAlpha(1.0f);
                            huaVar.setAlpha(1.0f);
                            hbaVar.i(false, 1.0f);
                        }
                    }
                }
            }
        }
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
    }
}
