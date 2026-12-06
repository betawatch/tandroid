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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ia5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ia5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
                td5 td5Var = (td5) obj7;
                ww7 ww7Var = (ww7) obj6;
                dc5 dc5Var = (dc5) obj5;
                ec5 ec5Var = (ec5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k5 k5Var = (k5) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                td5Var.M2 = ofFloat;
                ofFloat.setDuration(600L);
                td5Var.M2.addUpdateListener(new dc4(td5Var, (byte) 12));
                td5Var.M2.addListener(new gc5(td5Var));
                td5Var.M2.start();
                boolean W = se2.W(td5Var.O2);
                fb5 fb5Var = td5Var.T2;
                if (W) {
                    fb5Var.b(fg6.M0(2131743041, null), true);
                } else {
                    fb5Var.b(fg6.M0(2131742900, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = xj.g(null, null, 0L, 604800L, 3, ww7Var, dc5Var, ec5Var);
                calendar.setTimeInMillis((ww7Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, dc5Var.getValue());
                calendar.set(12, ec5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                td5Var.Y3 = (int) (calendar.getTimeInMillis() / 1000);
                td5Var.E1(false);
                TL_phone.createGroupCall creategroupcall = new TL_phone.createGroupCall();
                creategroupcall.peer = qh7.l1(chat);
                creategroupcall.random_id = Utilities.b.nextInt();
                creategroupcall.schedule_date = td5Var.Y3;
                creategroupcall.flags |= 2;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(creategroupcall, new io0((Object) td5Var, (Object) chat, (Object) inputPeer, (byte) 28), 2);
                break;
            case 1:
                ((VideoAds) obj7).lambda$show$17((z31) obj6, (TLRPC.TL_sponsoredMessage) obj5, (Context) obj4, (nvb) obj3, (VideoAds.AdLayout) obj2, (bmc) obj, view);
                break;
            default:
                g61 g61Var = (g61) obj7;
                ayc aycVar = (ayc) obj6;
                hkc hkcVar = (hkc) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                dq7[] dq7VarArr = (dq7[]) obj2;
                nvb nvbVar = (nvb) obj;
                if (!g61Var.R) {
                    if (aycVar != null && aycVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        ul.D3(aycVar);
                        break;
                    } else {
                        g61Var.setLoading(true);
                        hkcVar.a(strArr[0], Boolean.valueOf(zArr[0]), new ds7((Object) g61Var, (Object) dq7VarArr, (Object) nvbVar, (byte) 15));
                        break;
                    }
                }
                break;
        }
    }
}
