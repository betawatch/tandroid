// default package

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ie9 extends CountDownTimer {
    public final /* synthetic */ ne9 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie9(ne9 ne9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = ne9Var;
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        ne9 ne9Var = this.a;
        gg9 gg9Var = ne9Var.j1;
        ArrayList arrayList = ne9Var.P1;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj;
            if (tL_myBoost.cooldown_until_date > 0) {
                arrayList2.add(tL_myBoost);
            }
            if (tL_myBoost.cooldown_until_date * 1000 < System.currentTimeMillis()) {
                tL_myBoost.cooldown_until_date = 0;
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < gg9Var.getChildCount(); i2++) {
            View childAt = gg9Var.getChildAt(i2);
            if (childAt instanceof fca) {
                fca fcaVar = (fca) childAt;
                if (arrayList2.contains(fcaVar.getBoost())) {
                    yva yvaVar = fcaVar.e;
                    og0 og0Var = fcaVar.d;
                    int i3 = fcaVar.K.cooldown_until_date;
                    if (i3 > 0) {
                        fcaVar.setSubtitle(ki6.a0(null, null, 2131753581, fca.f((i3 * 1000) - System.currentTimeMillis())));
                        og0Var.setAlpha(0.65f);
                        yvaVar.setAlpha(0.65f);
                        fcaVar.i(false, 0.3f);
                    } else {
                        fcaVar.setSubtitle(ki6.a0(null, null, 2131753648, ki6.D0().n0().format(new Date(fcaVar.K.expires * 1000))));
                        if (og0Var.getAlpha() < 1.0f) {
                            og0Var.animate().alpha(1.0f).start();
                            yvaVar.animate().alpha(1.0f).start();
                            fcaVar.i(true, 1.0f);
                        } else {
                            og0Var.setAlpha(1.0f);
                            yvaVar.setAlpha(1.0f);
                            fcaVar.i(false, 1.0f);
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
