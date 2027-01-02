// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p95 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ p95(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
                vb5 vb5Var = (vb5) obj7;
                gt7 gt7Var = (gt7) obj6;
                qa5 qa5Var = (qa5) obj5;
                ra5 ra5Var = (ra5) obj4;
                jlb jlbVar = (jlb) obj3;
                l5 l5Var = (l5) obj2;
                r2c r2cVar = (r2c) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                vb5Var.P2 = ofFloat;
                ofFloat.setDuration(600L);
                vb5Var.P2.addUpdateListener(new v94(vb5Var, (byte) 17));
                vb5Var.P2.addListener(new sa5(vb5Var, (byte) 0));
                vb5Var.P2.start();
                boolean W = lc2.W(vb5Var.R2);
                fa5 fa5Var = vb5Var.W2;
                if (W) {
                    fa5Var.b(md6.M0(2131742793, null), true);
                } else {
                    fa5Var.b(md6.M0(2131742652, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = sk.g(null, null, 0L, 604800L, 3, gt7Var, qa5Var, ra5Var);
                calendar.setTimeInMillis((gt7Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, qa5Var.getValue());
                calendar.set(12, ra5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                vb5Var.b4 = (int) (calendar.getTimeInMillis() / 1000);
                vb5Var.F1(false);
                uje ujeVar = new uje();
                ujeVar.peer = rd7.o1(jlbVar);
                ujeVar.random_id = Utilities.b.nextInt();
                ujeVar.schedule_date = vb5Var.b4;
                ujeVar.flags |= 2;
                ConnectionsManager.getInstance(l5Var.a).sendRequest(ujeVar, new to0((Object) vb5Var, (Object) jlbVar, (Object) r2cVar, (byte) 28), 2);
                break;
            case 1:
                ((VideoAds) obj7).lambda$show$17((w31) obj6, (zvc) obj5, (Context) obj4, (ave) obj3, (VideoAds.AdLayout) obj2, (qlf) obj, view);
                break;
            default:
                e61 e61Var = (e61) obj7;
                xyf xyfVar = (xyf) obj6;
                sjf sjfVar = (sjf) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                qm7[] qm7VarArr = (qm7[]) obj2;
                ave aveVar = (ave) obj;
                if (!e61Var.U) {
                    if (xyfVar != null && xyfVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        pm.G3(xyfVar);
                        break;
                    } else {
                        e61Var.setLoading(true);
                        sjfVar.a(strArr[0], Boolean.valueOf(zArr[0]), new rq6((Object) e61Var, (Object) qm7VarArr, (Object) aveVar, (byte) 22));
                        break;
                    }
                }
                break;
        }
    }
}
