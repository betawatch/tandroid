// default package

import android.os.CountDownTimer;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g69 extends CountDownTimer {
    public final /* synthetic */ j69 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g69(j69 j69Var) {
        super(Long.MAX_VALUE, 1000L);
        this.a = j69Var;
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        j69 j69Var = this.a;
        a89 a89Var = j69Var.m1;
        ArrayList arrayList = j69Var.S1;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vhc vhcVar = (vhc) obj;
            if (vhcVar.cooldown_until_date > 0) {
                arrayList2.add(vhcVar);
            }
            if (vhcVar.cooldown_until_date * 1000 < System.currentTimeMillis()) {
                vhcVar.cooldown_until_date = 0;
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < a89Var.getChildCount(); i2++) {
            View childAt = a89Var.getChildAt(i2);
            if (childAt instanceof p2a) {
                p2a p2aVar = (p2a) childAt;
                if (arrayList2.contains(p2aVar.getBoost())) {
                    nka nkaVar = p2aVar.e;
                    xg0 xg0Var = p2aVar.d;
                    int i3 = p2aVar.N.cooldown_until_date;
                    if (i3 > 0) {
                        p2aVar.setSubtitle(md6.a0(null, null, 2131753549, p2a.f((i3 * 1000) - System.currentTimeMillis())));
                        xg0Var.setAlpha(0.65f);
                        nkaVar.setAlpha(0.65f);
                        p2aVar.i(false, 0.3f);
                    } else {
                        p2aVar.setSubtitle(md6.a0(null, null, 2131753616, md6.D0().n0().format(new Date(p2aVar.N.expires * 1000))));
                        if (xg0Var.getAlpha() < 1.0f) {
                            xg0Var.animate().alpha(1.0f).start();
                            nkaVar.animate().alpha(1.0f).start();
                            p2aVar.i(true, 1.0f);
                        } else {
                            xg0Var.setAlpha(1.0f);
                            nkaVar.setAlpha(1.0f);
                            p2aVar.i(false, 1.0f);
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
