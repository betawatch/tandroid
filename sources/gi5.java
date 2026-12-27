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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ gi5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
                pl5 pl5Var = (pl5) obj7;
                c68 c68Var = (c68) obj6;
                zj5 zj5Var = (zj5) obj5;
                ak5 ak5Var = (ak5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k5 k5Var = (k5) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                pl5Var.P2 = ofFloat;
                ofFloat.setDuration(600L);
                pl5Var.P2.addUpdateListener(new gh4(pl5Var, (byte) 17));
                pl5Var.P2.addListener(new ck5(pl5Var));
                pl5Var.P2.start();
                boolean W = yg2.W(pl5Var.R2);
                bj5 bj5Var = pl5Var.W2;
                if (W) {
                    bj5Var.b(qo6.M0(2131742892, null), true);
                } else {
                    bj5Var.b(qo6.M0(2131742751, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = dl.g(null, null, 0L, 604800L, 3, c68Var, zj5Var, ak5Var);
                calendar.setTimeInMillis((c68Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, zj5Var.getValue());
                calendar.set(12, ak5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                pl5Var.b4 = (int) (calendar.getTimeInMillis() / 1000);
                pl5Var.F1(false);
                qfd qfdVar = new qfd();
                qfdVar.peer = kq7.p1(chat);
                qfdVar.random_id = Utilities.b.nextInt();
                qfdVar.schedule_date = pl5Var.b4;
                qfdVar.flags |= 2;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(qfdVar, new aq0((Object) pl5Var, (Object) chat, (Object) inputPeer, (byte) 28), 2);
                break;
            case 1:
                ((VideoAds) obj7).lambda$show$17((q51) obj6, (TLRPC.TL_sponsoredMessage) obj5, (Context) obj4, (krd) obj3, (VideoAds.AdLayout) obj2, (ije) obj, view);
                break;
            default:
                z71 z71Var = (z71) obj7;
                swe sweVar = (swe) obj6;
                lhe lheVar = (lhe) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                lz7[] lz7VarArr = (lz7[]) obj2;
                krd krdVar = (krd) obj;
                if (!z71Var.U) {
                    if (sweVar != null && sweVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        an.G3(sweVar);
                        break;
                    } else {
                        z71Var.setLoading(true);
                        lheVar.a(strArr[0], Boolean.valueOf(zArr[0]), new mn7((Object) z71Var, (Object) lz7VarArr, (Object) krdVar, (byte) 19));
                        break;
                    }
                }
                break;
        }
    }
}
