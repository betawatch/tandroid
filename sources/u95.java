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
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u95 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ u95(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
                fd5 fd5Var = (fd5) obj7;
                fv7 fv7Var = (fv7) obj6;
                pb5 pb5Var = (pb5) obj5;
                qb5 qb5Var = (qb5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k5 k5Var = (k5) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                fd5Var.M2 = ofFloat;
                ofFloat.setDuration(600L);
                fd5Var.M2.addUpdateListener(new yh4(fd5Var, (byte) 8));
                fd5Var.M2.addListener(new sb5(fd5Var));
                fd5Var.M2.start();
                boolean W = oe2.W(fd5Var.O2);
                ra5 ra5Var = fd5Var.T2;
                if (W) {
                    ra5Var.b(qf6.M0(2131743083, null), true);
                } else {
                    ra5Var.b(qf6.M0(2131742942, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = rj.g(null, null, 0L, 604800L, 3, fv7Var, pb5Var, qb5Var);
                calendar.setTimeInMillis((fv7Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, pb5Var.getValue());
                calendar.set(12, qb5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                fd5Var.Y3 = (int) (calendar.getTimeInMillis() / 1000);
                fd5Var.E1(false);
                TL_phone.createGroupCall creategroupcall = new TL_phone.createGroupCall();
                creategroupcall.peer = ah7.l1(chat);
                creategroupcall.random_id = Utilities.b.nextInt();
                creategroupcall.schedule_date = fd5Var.Y3;
                creategroupcall.flags |= 2;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(creategroupcall, new do0((Object) fd5Var, (Object) chat, (Object) inputPeer, (byte) 28), 2);
                break;
            case 1:
                ((VideoAds) obj7).lambda$show$17((u31) obj6, (TLRPC.TL_sponsoredMessage) obj5, (Context) obj4, (stb) obj3, (VideoAds.AdLayout) obj2, (fkc) obj, view);
                break;
            default:
                b61 b61Var = (b61) obj7;
                cwc cwcVar = (cwc) obj6;
                lic licVar = (lic) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                mp7[] mp7VarArr = (mp7[]) obj2;
                stb stbVar = (stb) obj;
                if (!b61Var.R) {
                    if (cwcVar != null && cwcVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        pl.D3(cwcVar);
                        break;
                    } else {
                        b61Var.setLoading(true);
                        licVar.a(strArr[0], Boolean.valueOf(zArr[0]), new cr7((Object) b61Var, (Object) mp7VarArr, (Object) stbVar, (byte) 15));
                        break;
                    }
                }
                break;
        }
    }
}
