// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ fe5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
                og5 og5Var = (og5) obj7;
                c08 c08Var = (c08) obj6;
                hf5 hf5Var = (hf5) obj5;
                if5 if5Var = (if5) obj4;
                bxb bxbVar = (bxb) obj3;
                j5 j5Var = (j5) obj2;
                g8c g8cVar = (g8c) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                og5Var.P2 = ofFloat;
                ofFloat.setDuration(600L);
                og5Var.P2.addUpdateListener(new od4(og5Var, (byte) 17));
                og5Var.P2.addListener(new jf5(og5Var, (byte) 0));
                og5Var.P2.start();
                boolean W = qe2.W(og5Var.R2);
                we5 we5Var = og5Var.W2;
                if (W) {
                    we5Var.b(fj6.M0(2131742857, null), true);
                } else {
                    we5Var.b(fj6.M0(2131742716, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = qk.g(null, null, 0L, 604800L, 3, c08Var, hf5Var, if5Var);
                calendar.setTimeInMillis((c08Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, hf5Var.getValue());
                calendar.set(12, if5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                og5Var.b4 = (int) (calendar.getTimeInMillis() / 1000);
                og5Var.F1(false);
                lae laeVar = new lae();
                laeVar.peer = mk7.o1(bxbVar);
                laeVar.random_id = Utilities.b.nextInt();
                laeVar.schedule_date = og5Var.b4;
                laeVar.flags |= 2;
                ConnectionsManager.getInstance(j5Var.a).sendRequest(laeVar, new dp0((Object) og5Var, (Object) bxbVar, (Object) g8cVar, (byte) 28), 2);
                break;
            case 1:
                ((VideoAds) obj7).lambda$show$17((o41) obj6, (trc) obj5, (Context) obj4, (ule) obj3, (VideoAds.AdLayout) obj2, (ndf) obj, view);
                break;
            default:
                w61 w61Var = (w61) obj7;
                zqf zqfVar = (zqf) obj6;
                pbf pbfVar = (pbf) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                kt7[] kt7VarArr = (kt7[]) obj2;
                ule uleVar = (ule) obj;
                if (!w61Var.U) {
                    if (zqfVar != null && zqfVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        nm.G3(zqfVar);
                        break;
                    } else {
                        w61Var.setLoading(true);
                        pbfVar.a(strArr[0], Boolean.valueOf(zArr[0]), new wy6((Object) w61Var, (Object) kt7VarArr, (Object) uleVar, (byte) 22));
                        break;
                    }
                }
                break;
        }
    }
}
