// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ei5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
                nl5 nl5Var = (nl5) obj7;
                o58 o58Var = (o58) obj6;
                xj5 xj5Var = (xj5) obj5;
                yj5 yj5Var = (yj5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k5 k5Var = (k5) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                nl5Var.P2 = ofFloat;
                ofFloat.setDuration(600L);
                nl5Var.P2.addUpdateListener(new fh4(nl5Var, (byte) 17));
                nl5Var.P2.addListener(new ak5(nl5Var));
                nl5Var.P2.start();
                boolean W = xg2.W(nl5Var.R2);
                zi5 zi5Var = nl5Var.W2;
                if (W) {
                    zi5Var.b(oo6.M0(2131742892, null), true);
                } else {
                    zi5Var.b(oo6.M0(2131742751, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = dl.g(null, null, 0L, 604800L, 3, o58Var, xj5Var, yj5Var);
                calendar.setTimeInMillis((o58Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, xj5Var.getValue());
                calendar.set(12, yj5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                nl5Var.b4 = (int) (calendar.getTimeInMillis() / 1000);
                nl5Var.F1(false);
                ged gedVar = new ged();
                gedVar.peer = wp7.p1(chat);
                gedVar.random_id = Utilities.b.nextInt();
                gedVar.schedule_date = nl5Var.b4;
                gedVar.flags |= 2;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(gedVar, new aq0((Object) nl5Var, (Object) chat, (Object) inputPeer, (byte) 28), 2);
                break;
            case 1:
                ((VideoAds) obj7).lambda$show$17((p51) obj6, (TLRPC.TL_sponsoredMessage) obj5, (Context) obj4, (bqd) obj3, (VideoAds.AdLayout) obj2, (the) obj, view);
                break;
            default:
                y71 y71Var = (y71) obj7;
                eve eveVar = (eve) obj6;
                zfe zfeVar = (zfe) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                xy7[] xy7VarArr = (xy7[]) obj2;
                bqd bqdVar = (bqd) obj;
                if (!y71Var.U) {
                    if (eveVar != null && eveVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        an.G3(eveVar);
                        break;
                    } else {
                        y71Var.setLoading(true);
                        zfeVar.a(strArr[0], Boolean.valueOf(zArr[0]), new xm7((Object) y71Var, (Object) xy7VarArr, (Object) bqdVar, (byte) 19));
                        break;
                    }
                }
                break;
        }
    }
}
