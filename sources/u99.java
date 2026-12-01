// default package

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u99 extends CountDownTimer {
    public final /* synthetic */ z99 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u99(z99 z99Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = z99Var;
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        z99 z99Var = this.a;
        tb9 tb9Var = z99Var.j1;
        ArrayList arrayList = z99Var.P1;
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
        for (int i2 = 0; i2 < tb9Var.getChildCount(); i2++) {
            View childAt = tb9Var.getChildAt(i2);
            if (childAt instanceof z7a) {
                z7a z7aVar = (z7a) childAt;
                if (arrayList2.contains(z7aVar.getBoost())) {
                    dra draVar = z7aVar.e;
                    pf0 pf0Var = z7aVar.d;
                    int i3 = z7aVar.K.cooldown_until_date;
                    if (i3 > 0) {
                        z7aVar.setSubtitle(ve6.a0(null, null, 2131753579, z7a.f((i3 * 1000) - System.currentTimeMillis())));
                        pf0Var.setAlpha(0.65f);
                        draVar.setAlpha(0.65f);
                        z7aVar.i(false, 0.3f);
                    } else {
                        z7aVar.setSubtitle(ve6.a0(null, null, 2131753646, ve6.D0().n0().format(new Date(z7aVar.K.expires * 1000))));
                        if (pf0Var.getAlpha() < 1.0f) {
                            pf0Var.animate().alpha(1.0f).start();
                            draVar.animate().alpha(1.0f).start();
                            z7aVar.i(true, 1.0f);
                        } else {
                            pf0Var.setAlpha(1.0f);
                            draVar.setAlpha(1.0f);
                            z7aVar.i(false, 1.0f);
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
