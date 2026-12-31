// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lb5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ lb5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
        this.n = obj7;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        Object obj7 = this.b;
        switch (b) {
            case 0:
                rd5 rd5Var = (rd5) obj7;
                vv7 vv7Var = (vv7) obj6;
                mc5 mc5Var = (mc5) obj5;
                nc5 nc5Var = (nc5) obj4;
                iqb iqbVar = (iqb) obj3;
                l5 l5Var = (l5) obj2;
                h4c h4cVar = (h4c) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                rd5Var.P2 = ofFloat;
                ofFloat.setDuration(600L);
                rd5Var.P2.addUpdateListener(new nb4(rd5Var, (byte) 17));
                rd5Var.P2.addListener(new oc5(rd5Var, (byte) 0));
                rd5Var.P2.start();
                boolean W = gd2.W(rd5Var.R2);
                bc5 bc5Var = rd5Var.W2;
                if (W) {
                    bc5Var.b(rf6.M0(2131742855, null), true);
                } else {
                    bc5Var.b(rf6.M0(2131742714, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = sk.g(null, null, 0L, 604800L, 3, vv7Var, mc5Var, nc5Var);
                calendar.setTimeInMillis((vv7Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, mc5Var.getValue());
                calendar.set(12, nc5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                rd5Var.b4 = (int) (calendar.getTimeInMillis() / 1000);
                rd5Var.F1(false);
                mje mjeVar = new mje();
                mjeVar.peer = gg7.o1(iqbVar);
                mjeVar.random_id = Utilities.b.nextInt();
                mjeVar.schedule_date = rd5Var.b4;
                mjeVar.flags |= 2;
                ConnectionsManager.getInstance(l5Var.a).sendRequest(mjeVar, new wo0((Object) rd5Var, (Object) iqbVar, (Object) h4cVar, (byte) 28), 2);
                break;
            case 1:
                ((VideoAds) obj7).lambda$show$17((c41) obj6, (cwc) obj5, (Context) obj4, (wue) obj3, (VideoAds.AdLayout) obj2, (qlf) obj, view);
                break;
            default:
                k61 k61Var = (k61) obj7;
                bzf bzfVar = (bzf) obj6;
                tjf tjfVar = (tjf) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                ep7[] ep7VarArr = (ep7[]) obj2;
                wue wueVar = (wue) obj;
                if (!k61Var.U) {
                    if (bzfVar != null && bzfVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        pm.G3(bzfVar);
                        break;
                    } else {
                        k61Var.setLoading(true);
                        tjfVar.a(strArr[0], Boolean.valueOf(zArr[0]), new av6((Object) k61Var, (Object) ep7VarArr, (Object) wueVar, (byte) 22));
                        break;
                    }
                }
                break;
        }
    }
}
