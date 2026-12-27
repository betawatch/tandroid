// default package

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sl9 extends CountDownTimer {
    public final /* synthetic */ xl9 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl9(xl9 xl9Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = xl9Var;
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        xl9 xl9Var = this.a;
        pn9 pn9Var = xl9Var.m1;
        ArrayList arrayList = xl9Var.S1;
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
        for (int i2 = 0; i2 < pn9Var.getChildCount(); i2++) {
            View childAt = pn9Var.getChildAt(i2);
            if (childAt instanceof jka) {
                jka jkaVar = (jka) childAt;
                if (arrayList2.contains(jkaVar.getBoost())) {
                    j4b j4bVar = jkaVar.e;
                    xh0 xh0Var = jkaVar.d;
                    int i3 = jkaVar.N.cooldown_until_date;
                    if (i3 > 0) {
                        jkaVar.setSubtitle(oo6.a0(null, null, 2131753549, jka.f((i3 * 1000) - System.currentTimeMillis())));
                        xh0Var.setAlpha(0.65f);
                        j4bVar.setAlpha(0.65f);
                        jkaVar.i(false, 0.3f);
                    } else {
                        jkaVar.setSubtitle(oo6.a0(null, null, 2131753616, oo6.D0().n0().format(new Date(jkaVar.N.expires * 1000))));
                        if (xh0Var.getAlpha() < 1.0f) {
                            xh0Var.animate().alpha(1.0f).start();
                            j4bVar.animate().alpha(1.0f).start();
                            jkaVar.i(true, 1.0f);
                        } else {
                            xh0Var.setAlpha(1.0f);
                            j4bVar.setAlpha(1.0f);
                            jkaVar.i(false, 1.0f);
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
